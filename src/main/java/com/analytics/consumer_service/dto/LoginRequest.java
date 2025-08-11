package com.analytics.consumer_service.dto;

// A record is a modern, compact way to create a class that just holds data.
// It automatically creates a constructor, getters, equals(), hashCode(), and toString().
public record LoginRequest(String username, String password) {
}