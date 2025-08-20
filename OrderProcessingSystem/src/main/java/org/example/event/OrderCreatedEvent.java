package org.example.event;
import org.example.model.Item;

import java.util.List;
import java.time.Instant;
public class OrderCreatedEvent extends Event {
    public String orderId;
    public String customerId;
    public List<Item> items;
    public double totalAmount;

    public OrderCreatedEvent(String eventId, Instant timestamp, String orderId, String customerId, List<Item> items, double totalAmount) {
        super(eventId, timestamp, "OrderCreated");
        this.orderId = orderId;
        this.customerId = customerId;
        this.items = items;
        this.totalAmount = totalAmount;
    }
}
