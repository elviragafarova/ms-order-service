package com.example.msorderservice.mapper;

import com.example.msorderservice.dto.OrderRequestDto;
import com.example.msorderservice.dto.OrderResponseDto;
import com.example.msorderservice.dao.entity.Order;
import com.example.msorderservice.enums.OrderStatus;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class OrderMapper {
    public static Order mapToEntity(OrderRequestDto orderRequestDto, Long id, BigDecimal price, OrderStatus status) {
        return Order.builder()
                .deliveryAddress(orderRequestDto.getDeliveryAddress())
                .pickupAddress(orderRequestDto.getPickupAddress())
                .courierId(id)
                .price(price)
                .orderStatus(status)
                .build();
    }

    public static OrderResponseDto mapToDto(Order order) {
        return OrderResponseDto.builder()
                .id(order.getId())
                .courierId(order.getCourierId())
                .deliveryAddress(order.getDeliveryAddress())
                .pickupAddress(order.getPickupAddress())
                .orderStatus(order.getOrderStatus())
                .price(order.getPrice())
                .createdAt(order.getCreatedAt())
                .updatedAt(order.getUpdatedAt())
                .build();
    }
}
