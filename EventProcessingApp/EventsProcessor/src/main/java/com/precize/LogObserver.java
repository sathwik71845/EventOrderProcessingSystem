package com.precize;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LogObserver implements Observers{
    private static final Logger logger = LoggerFactory.getLogger(EventProcessor.class);
    @Override
    public void logAlerts(Order order) {
        StringBuilder stringBuilder = new StringBuilder("Sending alert for Order ")
                .append(order.getOrderId())
                .append(" Status changed to ")
                .append(order.getStatus());
        logger.info(stringBuilder.toString());
    }
}
