package com.analytics.consumer_service.service;

import com.analytics.consumer_service.dto.UserInteractionEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TestProducerService implements CommandLineRunner {

    // KafkaTemplate is Spring's helper class for sending messages to Kafka
    @Autowired
    private KafkaTemplate<String, UserInteractionEvent> kafkaTemplate;

    // This run method is executed automatically when the Spring Boot application starts
    @Override
    public void run(String... args) throws Exception {
        // We'll send a simple test message on startup
        sendTestMessage();
    }

    private void sendTestMessage() {
        // Create a sample user interaction event
        UserInteractionEvent event = new UserInteractionEvent(
                "user-123",
                "page_view",
                "/products/spring-boot-guide",
                LocalDateTime.now()
        );

        // The topic name where we'll send the message
        String topicName = "user-interactions";

        // Send the event to the Kafka topic
        kafkaTemplate.send(topicName, event);

        System.out.println("✅ Sent test message to Kafka topic: " + topicName);
    }
}