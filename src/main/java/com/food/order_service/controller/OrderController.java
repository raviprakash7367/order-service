package com.food.order_service.controller;

import com.food.order_service.dto.OrderRequest;
import com.food.order_service.entity.Order;
import com.food.order_service.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/hello")
    public String hello() {
        return orderService.getWelcomeMessage();
    }

    @PostMapping
    public Order createOrder(@Valid @RequestBody OrderRequest orderRequest) {
        return orderService.saveOrder(orderRequest);
    }
}