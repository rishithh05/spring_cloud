package com.stockmarket.apigateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApiGatewayRoutes {

    @Bean
    public RouteLocator customRoutes(RouteLocatorBuilder builder) {

        return builder.routes()

                .route("us-stock-service", r -> r
                        .path("/stocks/us")

                        .filters(f -> f

                                // Circuit Breaker
                                .circuitBreaker(config -> config

                                        // Circuit Breaker Name
                                        .setName("us-stock")

                                        // Fallback URL
                                        .setFallbackUri("forward:/fallback/us-stock")
                                )
                        )

                        .uri("lb://US-STOCK-SERVICE"))

                .build();
    }
}