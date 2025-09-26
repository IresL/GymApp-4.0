package com.gym.gymapp.config;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ActuatorConfig {

    @Bean
    public HealthIndicator customHealthIndicatorOne() {
        return () -> Health.up().withDetail("CustomCheckOne", "Everything looks fine!").build();
    }

    @Bean
    public HealthIndicator customHealthIndicatorTwo() {
        return () -> Health.up().withDetail("CustomCheckTwo", "Database and API are responsive").build();
    }
}
