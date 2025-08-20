package org.example.processor;

import org.example.event.*;
import org.example.model.Order;
import org.example.model.OrderStatus;

import java.util.*;

public class EventProcessor {
    private Map<String, Order> orders = new HashMap<>();
    private List<Observer> observers = new ArrayList<>();

    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    public void process(Event event) {
        for (Observer observer : observers) {
            observer.onEvent(event);
        }
    }
}
