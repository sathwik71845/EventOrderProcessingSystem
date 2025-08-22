package com.precize;

public class ShippingScheduleEvent extends Event{
    private String orderId;
    private String shippingDate;

    public String getOrderId() {
        return orderId;
    }

    public String getShippingDate() {
        return shippingDate;
    }
}
