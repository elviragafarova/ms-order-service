package com.example.msorderservice.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class OrderRequestDto {
    private String deliveryAddress;
    private String pickupAddress;
}
