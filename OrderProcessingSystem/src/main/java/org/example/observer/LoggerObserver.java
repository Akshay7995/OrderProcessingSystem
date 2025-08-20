package org.example.observer;

import org.example.observer.Observer;
import org.example.event.Event;

public class LoggerObserver implements Observer {
    @Override
    public void onEvent(Event event) {
        System.out.println("Logger received: " + event.getEventType());
    }
}