package org.example.event;
import java.time.Instant;
public class PaymentReceivedEvent extends Event {
    public String orderId;
    public double amountPaid;

    public PaymentReceivedEvent(String eventId, Instant timestamp, String orderId, double amountPaid) {
        super(eventId, timestamp, "PaymentReceived");
        this.orderId = orderId;
        this.amountPaid = amountPaid;
    }
}

