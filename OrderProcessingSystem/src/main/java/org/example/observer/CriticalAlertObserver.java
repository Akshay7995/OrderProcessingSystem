package org.example.observer;

import org.example.event.Event;
import org.example.observer.AlertObserver;

public class CriticalAlertObserver extends AlertObserver {
    @Override
    public void onEvent(Event event) {
        // Custom alert logic
    }
}