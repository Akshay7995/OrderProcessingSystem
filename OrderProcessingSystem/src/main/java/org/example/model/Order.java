package org.example.model;

import java.util.List;
import org.example.event.Event;

public class Order {
    private String orderId;
    private String customerId;
    private List<Item> items;
    private double totalAmount;
    private OrderStatus status;
    private List<Event> eventHistory;

    public Order(String orderId, String customerId, List<Item> items, double totalAmount, OrderStatus status, List<Event> eventHistory) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.items = items;
        this.totalAmount = totalAmount;
        this.status = status;
        this.eventHistory = eventHistory;
    }

    public void updateStatus(OrderStatus newStatus) {
        this.status = newStatus;
    }
    public void addEvent(Event event) {
        eventHistory.add(event);
    }
    public OrderStatus getStatus() {
        return status;
    }
    public String getOrderId() {
        return orderId;
    }
}
