package org.example.parser;

import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.example.event.*;
import org.example.model.Item;

import java.io.*;
import java.time.Instant;
import java.util.*;

// hatchling: generated with AI assistance
public class EventParser {
    private ObjectMapper mapper = new ObjectMapper();

    public List<Event> parseEvents(String filePath) throws IOException {
        List<Event> events = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                ObjectNode node = (ObjectNode) mapper.readTree(line);
                String type = node.get("eventType").asText();
                String eventId = node.get("eventId").asText();
                Instant timestamp = Instant.parse(node.get("timestamp").asText());

                switch (type) {
                    case "OrderCreated":
                        // Parse items
                        List<Item> items = new ArrayList<>();
                        for (JsonNode itemNode : node.get("items")) {
                            items.add(new Item(itemNode.get("itemId").asText(), itemNode.get("qty").asInt()));
                        }
                        events.add(new OrderCreatedEvent(eventId, timestamp,
                                node.get("orderId").asText(),
                                node.get("customerId").asText(),
                                items,
                                node.get("totalAmount").asDouble()));
                        break;
                    case "PaymentReceived":
                        events.add(new PaymentReceivedEvent(eventId, timestamp,
                                node.get("orderId").asText(),
                                node.get("amountPaid").asDouble()));
                        break;
                    case "ShippingScheduled":
                        events.add(new ShippingScheduledEvent(eventId, timestamp,
                                node.get("orderId").asText(),
                                Instant.parse(node.get("shippingDate").asText())));
                        break;
                    case "OrderCancelled":
                        events.add(new OrderCancelledEvent(eventId, timestamp,
                                node.get("orderId").asText(),
                                node.get("reason").asText()));
                        break;
                    default:
                        System.out.println("Unknown event type: " + type);
                }
            }
        }
        return events;
    }
}
