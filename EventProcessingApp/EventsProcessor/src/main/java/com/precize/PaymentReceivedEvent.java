package com.precize;

public class PaymentReceivedEvent extends Event{
    String orderId;
    double totalAmount;

    public String getOrderId() {
        return orderId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}
