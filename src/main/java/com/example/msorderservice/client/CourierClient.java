package com.example.msorderservice.client;

import com.example.msorderservice.client.dto.CourierResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "ms-courier-service", url = "http://localhost:7771/couriers")
public interface CourierClient {
    @GetMapping("/available")
    List<CourierResponseDto> getAvailableCourier();

    @GetMapping("/{id}")
    CourierResponseDto getCourierById(@PathVariable Long id);
}

