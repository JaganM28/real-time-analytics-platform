package com.analytics.consumer_service.service;

import com.analytics.consumer_service.dto.UserInteractionEvent;
import com.analytics.consumer_service.model.AnalyticsResult;
import com.analytics.consumer_service.repository.AnalyticsResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class AnalyticsConsumerService {

    // Inject the repository to interact with the database
    @Autowired
    private AnalyticsResultRepository repository;

    // This method will be automatically called for each message in the topic
    @KafkaListener(topics = "user-interactions", groupId = "analytics-group")
    public void listen(UserInteractionEvent event) {
        System.out.println("✅ Received Message: " + event.getEventType() + " for user " + event.getUserId());

        AnalyticsResult result = new AnalyticsResult(
                event.getUserId(),
                event.getEventType(),
                event.getTimestamp()
        );
        repository.save(result);

        System.out.println("✅ Saved analytics result to the database.");
    }
}