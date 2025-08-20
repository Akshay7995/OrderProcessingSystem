package org.example;

import org.example.event.Event;
import org.example.observer.AlertObserver;
import org.example.observer.CriticalAlertObserver;
import org.example.observer.LoggerObserver;
import org.example.parser.EventParser;
import org.example.processor.EventProcessor;

import java.util.List;
import java.util.Observer;

public class Main {
    public static void main(String[] args) throws Exception {
        EventParser parser = new EventParser();
        List<Event> events = parser.parseEvents("events.txt");

        EventProcessor processor = new EventProcessor();
        processor.registerObserver((Observer) new CriticalAlertObserver());
        processor.registerObserver((Observer) new CriticalAlertObserver());

        for (Event event : events) {
            processor.process(event);
        }
    }
}
