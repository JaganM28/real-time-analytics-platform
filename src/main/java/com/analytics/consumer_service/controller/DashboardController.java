package com.analytics.consumer_service.controller;

import com.analytics.consumer_service.model.AnalyticsResult;
import com.analytics.consumer_service.repository.AnalyticsResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class DashboardController {

    private final AnalyticsResultRepository repository;

    @Autowired
    public DashboardController(AnalyticsResultRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/dashboard")
    public String getDashboard(Model model) {
        // Fetch all the analytics results from the database
        List<AnalyticsResult> results = repository.findAll();

        // Add the list of results to the "Model".
        // The model is a special object that carries data to the HTML template.
        // We're giving our list the name "results" so we can access it in the HTML.
        model.addAttribute("results", results);

        return "dashboard"; // Render the dashboard.html template
    }
}