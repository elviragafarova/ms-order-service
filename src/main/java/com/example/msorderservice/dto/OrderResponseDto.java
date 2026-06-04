package com.example.msorderservice.dto;

import com.example.msorderservice.enums.OrderStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static jakarta.persistence.EnumType.STRING;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class OrderResponseDto {
    @Enumerated(STRING)
    private OrderStatus orderStatus;
    private Long id;
    private Long courierId;
    private String courierName;
    private String pickupAddress;
    private String deliveryAddress;
    private BigDecimal price;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
