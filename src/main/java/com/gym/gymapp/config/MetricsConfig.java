package com.gym.gymapp.config;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MetricsConfig {

    @Bean
    public Counter traineeRequestsCounter(MeterRegistry registry) {
        return Counter.builder("trainee.requests.total")
                .description("Total number of trainee requests")
                .register(registry);
    }

    @Bean
    public Counter trainerRequestsCounter(MeterRegistry registry) {
        return Counter.builder("trainer.requests.total")
                .description("Total number of trainer requests")
                .register(registry);
    }
}
