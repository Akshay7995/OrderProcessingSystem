package org.example.observer;

import org.example.event.Event;
import org.example.model.Order;

public class AlertObserver implements Observer {
    public void notify(Order order, Event event) {
        System.out.println("ALERT: Order " + order.getOrderId() + " status changed to " + order.getStatus());
    }
    public void onEvent(Event event) {
        System.out.println("ALERT: Important event received → " + event.getEventType());
    }

}

