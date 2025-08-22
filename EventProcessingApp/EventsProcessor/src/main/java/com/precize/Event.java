package com.precize;

public abstract class Event {
    String eventId;
    String timestamp;
    EventType eventType;

    public String getEventId() {
        return eventId;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public EventType getEventType() {
        return eventType;
    }
}

