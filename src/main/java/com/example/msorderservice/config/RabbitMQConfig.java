package com.example.msorderservice.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    public static final String ORDER_CREATED_QUEUE = "order.created.queue";
    public static final String ORDER_ASSIGNED_QUEUE = "order.assigned.queue";
    public static final String ORDER_DELIVERED_QUEUE = "order.delivered.queue";
    public static final String ORDER_EXCHANGE = "order.exchange";

    @Bean
    public Queue orderCreatedQueue() {
        return new Queue(ORDER_CREATED_QUEUE, true);
    }

    @Bean
    public Queue orderAssignedQueue() {
        return new Queue(ORDER_ASSIGNED_QUEUE, true);
    }

    @Bean
    public Queue orderDeliveredQueue() {
        return new Queue(ORDER_DELIVERED_QUEUE, true);
    }

    @Bean
    public DirectExchange orderExchange(){
        return new DirectExchange(ORDER_EXCHANGE);
    }

    @Bean
    public Binding orderCreatedBinding() {
        return BindingBuilder
                .bind(orderCreatedQueue())
                .to(orderExchange())
                .with("order.created");
    }

     @Bean
    public Binding orderAssignedBinding() {
        return BindingBuilder
                .bind(orderAssignedQueue())
                .to(orderExchange())
                .with("order.assigned");
    }

    @Bean
    public Binding orderDeliveredBinding() {
        return BindingBuilder
                .bind(orderDeliveredQueue())
                .to(orderExchange())
                .with("order.delivered");
    }
}
