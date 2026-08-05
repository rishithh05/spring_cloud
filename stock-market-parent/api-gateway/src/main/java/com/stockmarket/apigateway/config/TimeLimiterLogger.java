package com.stockmarket.apigateway.config;
import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TimeLimiterLogger {

    private final CircuitBreakerRegistry registry;

    public TimeLimiterLogger(CircuitBreakerRegistry registry) {
        this.registry = registry;
    }

    @PostConstruct
    public void init() {

        CircuitBreaker cb = registry.circuitBreaker("us-stock");

        cb.getEventPublisher().onError(event -> {

            System.out.println();
            System.out.println("=========== TIME LIMIT EXCEEDED ==========");
            System.out.println("Fallback Triggered");
            System.out.println("==========================================");
            System.out.println();

        });

    }

}