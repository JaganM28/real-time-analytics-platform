package com.analytics.consumer_service.dto;

import java.time.LocalDateTime;

public class UserInteractionEvent {

    private String userId;
    private String eventType;
    private String eventDetails;
    private LocalDateTime timestamp;

    // Jackson needs this empty public constructor to work
    public UserInteractionEvent() {
    }

    // It's fine to also have your other constructor
    public UserInteractionEvent(String userId, String eventType, String eventDetails, LocalDateTime timestamp) {
        this.userId = userId;
        this.eventType = eventType;
        this.eventDetails = eventDetails;
        this.timestamp = timestamp;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getEventDetails() {
        return eventDetails;
    }

    public void setEventDetails(String eventDetails) {
        this.eventDetails = eventDetails;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
