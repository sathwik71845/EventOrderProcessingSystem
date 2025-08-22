package com.precize;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.util.*;

public class EventProcessor{

    private static final Logger logger = LoggerFactory.getLogger(EventProcessor.class);

    public static void main(String[] args) {
        EventProcessor main = new EventProcessor();
        Map<String, Order> orders = new HashMap<>();
        main.processEvents(orders);
    }

    public void processEvents(Map<String, Order> orders) {
        AlertObserver alertObserver = new AlertObserver();
        LogObserver logObserver = new LogObserver();
        try (BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\sgang\\OneDrive - hyderabad.bits-pilani.ac.in\\Desktop\\projects\\EventProcessingApp\\EventsProcessor\\src\\main\\resources\\events.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                ObjectMapper mapper = new ObjectMapper();
                String event = mapper.readTree(line).get("eventType").asText();
                if (event.equalsIgnoreCase(EventType.OrderCreated.toString())) {
                    OrderCreatedEvent orderCreatedEvent = mapper.readValue(line, OrderCreatedEvent.class);
                    if (orders.containsKey(orderCreatedEvent.getOrderId())) {
                        logger.info("OrderID already exists");
                    }else {
                        Order order = new Order();
                        order.setStatus(OrderStatus.PENDING);
                        order.setOrderId(orderCreatedEvent.getOrderId());
                        order.setCustomerId(orderCreatedEvent.getCustomerId());
                        order.setItems(orderCreatedEvent.getItems());
                        order.setTotalAmount(orderCreatedEvent.getTotalAmount());
                        orders.put(order.getOrderId(), order);
                        alertObservers(alertObserver, logObserver, order);
                    }
                }
                else if (event.equalsIgnoreCase(EventType.PaymentReceived.toString())) {
                    PaymentReceivedEvent paymentReceivedEvent  = mapper.readValue(line, PaymentReceivedEvent.class);
                    if (orders.containsKey(paymentReceivedEvent.getOrderId())) {
                        Order order = orders.get(paymentReceivedEvent.getOrderId());
                        if (order.getTotalAmount() == paymentReceivedEvent.getTotalAmount()) {
                            order.setStatus(OrderStatus.PAID);
                        }else{
                            order.setStatus(OrderStatus.PARTIALLY_PAID);
                        }
                        setEventHistory(order, paymentReceivedEvent);
                        orders.put(order.getOrderId(), order);
                        alertObservers(alertObserver, logObserver, order);
                    }else {
                        logger.info("OrderID not found " +
                                "for the payment event");
                    }
                }
                else if (event.equalsIgnoreCase(EventType.ShippingScheduled.toString())) {
                    ShippingScheduleEvent shippingScheduledEvent  = mapper.readValue(line, ShippingScheduleEvent.class);
                    if (orders.containsKey(shippingScheduledEvent.getOrderId())) {
                        Order order = orders.get(shippingScheduledEvent.getOrderId());
                        order.setStatus(OrderStatus.SHIPPED);
                        setEventHistory(order, shippingScheduledEvent);
                        orders.put(order.getOrderId(), order);
                        alertObservers(alertObserver, logObserver, order);
                    }else {
                        logger.info("OrderID not found for the shipping event");
                    }
                }else if(event.equalsIgnoreCase(EventType.OrderCancelled.toString())){
                    OrderCancelledEvent shippingScheduledEvent  = mapper.readValue(line, OrderCancelledEvent.class);
                    if (orders.containsKey(shippingScheduledEvent.getOrderId())) {
                        Order order = orders.get(shippingScheduledEvent.getOrderId());
                        order.setStatus(OrderStatus.CANCELLED);
                        setEventHistory(order, shippingScheduledEvent);
                        orders.put(order.getOrderId(), order);
                        alertObservers(alertObserver, logObserver, order);
                    }else {
                        logger.info("OrderID not found for the order cancelled event");
                    }
                } else {
                    logger.info("Unknown event type received");
                }

            }
        } catch (FileNotFoundException e) {
            logger.info("file not found");
        } catch (IOException e) {
            logger.info("Error while reading the file");
        }
    }

    private void alertObservers(AlertObserver alertObserver, LogObserver logObserver, Order order) {
        alertObserver.logAlerts(order);
        logObserver.logAlerts(order);
    }

    private void setEventHistory(Order order, Event event) {
        List<Event> events;
        if (order.getEventHistory() != null) {
            events = order.getEventHistory();
            events.add(event);
        }else {
            events = new ArrayList<>();
            events.add(event);
        }
        order.setEventHistory(events);
    }

}