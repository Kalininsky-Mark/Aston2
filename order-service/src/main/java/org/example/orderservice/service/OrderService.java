package org.example.orderservice.service;

import org.example.orderservice.client.UserServiceClient;
import org.example.orderservice.dto.CreateOrderRequest;
import org.example.orderservice.dto.OrderDto;
import org.example.orderservice.dto.UserDto;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    private final UserServiceClient userServiceClient;

    public OrderService(UserServiceClient userServiceClient) {
        this.userServiceClient = userServiceClient;
    }

    @CircuitBreaker(name = "userService", fallbackMethod = "createOrderFallback")
    public OrderDto createOrder(int userId, CreateOrderRequest request) {
        log.info("createOrder userId={}", userId);
        UserDto user = userServiceClient.getUser(userId);
        return OrderDto.builder()
                .userId(userId)
                .userName(user.getName())
                .status("PLACED")
                .build();
    }

    public OrderDto getOrder(int id) {
        // чтение из своей БД — user-service не вызывается, защищать нечего
        return OrderDto.builder().id(id).status("PLACED").build();
    }

    private OrderDto createOrderFallback(int userId, CreateOrderRequest request, Throwable t) {
        log.warn("createOrder fallback userId={}, reason={}", userId, t.toString());
        return OrderDto.builder()
                .userId(userId)
                .status("PENDING")
                .build();
    }
}