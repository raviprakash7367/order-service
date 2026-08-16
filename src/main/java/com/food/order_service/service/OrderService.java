package com.food.order_service.service;

import com.food.order_service.dto.OrderRequest;
import com.food.order_service.entity.Order;
import com.food.order_service.entity.OrderStatus;
import com.food.order_service.event.OrderCreatedEvent;
import com.food.order_service.producer.OrderEventProducer;
import com.food.order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class OrderService {

    private final OrderEventProducer orderEventProducer;
    private final OrderRepository orderRepository;



    public OrderService(
            OrderRepository orderRepository,
            OrderEventProducer orderEventProducer) {

        this.orderRepository = orderRepository;
        this.orderEventProducer = orderEventProducer;
    }

    public String getWelcomeMessage() {
        return "Welcome to Order Service!";
    }

    public Order saveOrder(OrderRequest request) {

        Order order = new Order();

        order.setCustomerName(request.getCustomerName());
        order.setFoodName(request.getFoodName());
        order.setQuantity(request.getQuantity());
        order.setPrice(request.getPrice());

        order.setStatus(OrderStatus.CREATED);
        order.setCreatedAt(LocalDateTime.now());
        double totalAmount = request.getQuantity() * request.getPrice();

        order.setTotalAmount(totalAmount);

        Order savedOrder = orderRepository.save(order);
        OrderCreatedEvent event = new OrderCreatedEvent(
                savedOrder.getId(),
                savedOrder.getTotalAmount()
        );

        orderEventProducer.publishOrderCreated(event);

        return savedOrder;
    }
}