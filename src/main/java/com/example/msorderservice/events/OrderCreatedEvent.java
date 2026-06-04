package com.example.msorderservice.events;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class OrderCreatedEvent {
    private Long orderId;
    private Long courierId;
    private BigDecimal price;
}
