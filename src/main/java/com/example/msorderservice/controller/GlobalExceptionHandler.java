package com.example.msorderservice.controller;

import com.example.msorderservice.exceptions.CourierNotFoundException;
import com.example.msorderservice.exceptions.InvalidOrderStatusException;
import com.example.msorderservice.exceptions.OrderNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ResponseStatus(NOT_FOUND)
    @ExceptionHandler(CourierNotFoundException.class)
    public ErrorResponse handleException(CourierNotFoundException ex) {
        return new ErrorResponse("courier.not.found" , ex.getMessage());
    }

    @ResponseStatus(NOT_FOUND)
    @ExceptionHandler(OrderNotFoundException.class)
    public ErrorResponse handleException(OrderNotFoundException ex) {
        return new ErrorResponse("order.not.found" , ex.getMessage());
    }

    @ResponseStatus(NOT_FOUND)
    @ExceptionHandler(InvalidOrderStatusException.class)
    public ErrorResponse handleException(InvalidOrderStatusException ex) {
        return new ErrorResponse("order.invalid.status" , ex.getMessage());
    }
}
