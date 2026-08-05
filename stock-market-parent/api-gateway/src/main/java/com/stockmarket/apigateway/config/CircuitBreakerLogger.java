package com.stockmarket.apigateway.config;


import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CircuitBreakerLogger {

    private final CircuitBreakerRegistry registry;

    public CircuitBreakerLogger(CircuitBreakerRegistry registry) {
        this.registry = registry;
    }

    @PostConstruct
    public void registerEvents() {

        CircuitBreaker cb = registry.circuitBreaker("us-stock");

        cb.getEventPublisher().onStateTransition(event -> {

            System.out.println();
            System.out.println("======================================");
            System.out.println("Circuit Breaker State Changed");
            System.out.println("Old State : " + event.getStateTransition().getFromState());
            System.out.println("New State : " + event.getStateTransition().getToState());
            System.out.println("======================================");
            System.out.println();

        });

    }
}