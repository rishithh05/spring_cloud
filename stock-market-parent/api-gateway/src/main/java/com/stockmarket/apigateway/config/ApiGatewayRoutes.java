package com.stockmarket.apigateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApiGatewayRoutes {

    @Bean
    public RouteLocator timeLimiterRoutes(RouteLocatorBuilder builder) {

        return builder.routes()

                .route("us-stock-time-limiter", r -> r

                        .path("/stocks/us")

                        .filters(f -> f

                                .circuitBreaker(config -> config

                                        // TimeLimiter uses the CircuitBreaker filter
                                        .setName("us-stock")

                                        .setFallbackUri("forward:/fallback/us-stock")

                                )
                        )

                        .uri("lb://US-STOCK-SERVICE"))

                .build();

    }

}