package com.food.order_service.event;

public class OrderCreatedEvent {

    private Long orderId;
    private Double totalAmount;

    public OrderCreatedEvent(Long orderId, Double totalAmount) {
        this.orderId = orderId;
        this.totalAmount = totalAmount;
    }

    public Long getOrderId() {
        return orderId;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }
}