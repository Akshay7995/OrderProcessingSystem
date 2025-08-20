package org.example.event;
import java.time.Instant;
public class OrderCancelledEvent extends Event {
    public String orderId;
    public String reason;

    public OrderCancelledEvent(String eventId, Instant timestamp, String orderId, String reason) {
        super(eventId, timestamp, "OrderCancelled");
        this.orderId = orderId;
        this.reason = reason;
    }
}

