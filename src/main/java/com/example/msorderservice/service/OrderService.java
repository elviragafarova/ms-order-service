package com.example.msorderservice.service;

import com.example.msorderservice.client.CourierClient;
import com.example.msorderservice.dto.OrderRequestDto;
import com.example.msorderservice.dto.OrderResponseDto;
import com.example.msorderservice.dao.entity.Order;
import com.example.msorderservice.exceptions.CourierNotFoundException;
import com.example.msorderservice.exceptions.InvalidOrderStatusException;
import com.example.msorderservice.mapper.OrderMapper;
import com.example.msorderservice.dao.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.util.List;

import static com.example.msorderservice.config.RabbitMQConfig.ORDER_ASSIGNED_QUEUE;
import static com.example.msorderservice.config.RabbitMQConfig.ORDER_CREATED_QUEUE;
import static com.example.msorderservice.enums.OrderStatus.ASSIGNED;
import static com.example.msorderservice.enums.OrderStatus.DELIVERED;
import static com.example.msorderservice.mapper.OrderMapper.mapToDto;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final CourierClient courierClient;
    private final OrderRepository orderRepository;
    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public List<OrderResponseDto> getAllOrders(){
        List<OrderResponseDto> responseList= orderRepository.findAll()
                .stream()
                .map(m-> mapToDto(m))
                .toList();
        return responseList;
    }

    public OrderResponseDto getOrderById(Long id) {
        var order = fetchOrderIfExists(id);
        var courier = courierClient.getCourierById(order.getCourierId());
        var dto = OrderMapper.mapToDto(order);
        dto.setCourierName(courier.getName());
        return dto;
    }

    public void updateStatusToDelivered(Long id){
        var order = fetchOrderIfExists(id);
        if (order.getOrderStatus() == ASSIGNED){
            order.setOrderStatus(DELIVERED);
            orderRepository.save(order);
            return;
        }
        throw new InvalidOrderStatusException("Order cannot be delivered");
    }

    public void createOrder(OrderRequestDto orderRequestDto) {
        var calculatedPrice = calculatePrice(orderRequestDto);

        var availableCouriers = courierClient.getAvailableCourier();
        if (availableCouriers.isEmpty()) {
            throw new CourierNotFoundException("Courier not found");
        }
        var selectedCourier = availableCouriers.stream()
                .findFirst()
                .orElseThrow(() -> new CourierNotFoundException("Courier selection failed"));
        var order = OrderMapper.mapToEntity(orderRequestDto, selectedCourier.getId(), calculatedPrice, ASSIGNED);
        orderRepository.save(order);
        sendOrderCreatedEvent(order);
        sendOrderAssignedEvent(order, selectedCourier.getId());
    }

    private BigDecimal calculatePrice(OrderRequestDto orderRequestDto) {
        return BigDecimal.valueOf(5.00);
    }

    private Order fetchOrderIfExists(Long id) {
        return orderRepository.findById(id)
                .orElseThrow();
    }

    private void sendOrderCreatedEvent(Order order) {
        try {
            rabbitTemplate.convertAndSend(ORDER_CREATED_QUEUE, objectMapper.writeValueAsString(order)
            );
        } catch (Exception e) {
            throw new RuntimeException("Failed to send order created event");
        }
    }

    private void sendOrderAssignedEvent(Order order, Long courierId) {
        try {
            rabbitTemplate.convertAndSend(ORDER_ASSIGNED_QUEUE, objectMapper.writeValueAsString(courierId)
            );
        } catch (Exception e) {
            throw new RuntimeException("Failed to send courier assigned event");
        }
    }
}

