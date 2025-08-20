package org.example.observer;

import org.example.event.Event;

public interface Observer {
    void onEvent(Event event);
}