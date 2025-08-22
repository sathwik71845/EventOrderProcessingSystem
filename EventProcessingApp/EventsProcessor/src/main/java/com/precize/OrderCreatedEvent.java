package com.precize;

import java.util.List;

public class OrderCreatedEvent extends Event{
    private String orderId;
    private String customerId;
    private List<Item> items;
    private double totalAmount;

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public List<Item> getItems() {
        return items;
    }

    public double getTotalAmount() {
        return totalAmount;
    }


}
