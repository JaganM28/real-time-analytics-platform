package com.analytics.consumer_service.repository;

import com.analytics.consumer_service.model.AnalyticsResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Marks this as a Spring component for database operations
public interface AnalyticsResultRepository extends JpaRepository<AnalyticsResult, Long> {
    // That's it!
    // Spring Data JPA will automatically create all the necessary methods
    // like save(), findById(), findAll(), delete(), etc. at runtime.
    // We can add custom query methods here later if we need them.
}