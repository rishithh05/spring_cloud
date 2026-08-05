package com.stockmarket.apigateway.config;
import io.github.resilience4j.retry.Retry;
import io.github.resilience4j.retry.RetryRegistry;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RetryLogger {

    private final RetryRegistry registry;

    public RetryLogger(RetryRegistry registry) {
        this.registry = registry;
    }

    @PostConstruct
    public void init() {

        Retry retry = registry.retry("us-stock");

        retry.getEventPublisher()

                .onRetry(event -> {

                    System.out.println();
                    System.out.println("===============================");
                    System.out.println("Retry Attempt : "
                            + event.getNumberOfRetryAttempts());
                    System.out.println("===============================");
                    System.out.println();

                });

    }

}