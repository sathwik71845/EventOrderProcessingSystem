package com.precize;

public class OrderCancelledEvent extends Event{
    String orderId;
    String reason;

    public String getOrderId() {
        return orderId;
    }

    public String getReason() {
        return reason;
    }
}
