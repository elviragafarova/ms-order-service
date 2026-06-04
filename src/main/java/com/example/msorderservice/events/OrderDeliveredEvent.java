package com.example.msorderservice.events;

import com.example.msorderservice.enums.OrderStatus;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class OrderDeliveredEvent {
    private Long orderId;
    private OrderStatus orderStatus;
}
