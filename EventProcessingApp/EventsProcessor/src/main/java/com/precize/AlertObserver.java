package com.precize;

public class AlertObserver implements Observers{
    @Override
    public void logAlerts(Order order) {
        StringBuilder stringBuilder = new StringBuilder("Sending alert for Order ")
                .append(order.getOrderId())
                .append(" Status changed to ")
                .append(order.getStatus());
        System.out.println(stringBuilder);
    }
}
