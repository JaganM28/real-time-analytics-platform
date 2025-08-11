package com.analytics.consumer_service.controller;

import com.analytics.consumer_service.model.AnalyticsResult;
import com.analytics.consumer_service.repository.AnalyticsResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController // Tells Spring this class handles web requests and returns data directly
@RequestMapping("/api/analytics") // Sets the base URL for all methods in this class
public class AnalyticsController {

    private final AnalyticsResultRepository repository;

    @Autowired
    public AnalyticsController(AnalyticsResultRepository repository){
        this.repository = repository;
    }
    // This method will handle HTTP GET requests to /api/analytics
    @GetMapping
    public List<AnalyticsResult> getAllAnalytics(){
        return repository.findAll();
    }
}