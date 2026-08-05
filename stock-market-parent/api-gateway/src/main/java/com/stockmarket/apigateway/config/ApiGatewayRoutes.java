package com.stockmarket.apigateway.config;

import org.springframework.http.HttpMethod;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApiGatewayRoutes {

    @Bean
    public RouteLocator retryRoutes(RouteLocatorBuilder builder) {

        return builder.routes()

                .route("us-stock-retry", r -> r

                        .path("/stocks/us")

                        .filters(f -> f.retry(config -> config

                                .setRetries(2)

                                .setMethods(HttpMethod.GET)

                        ))

                        .uri("lb://US-STOCK-SERVICE"))

                .build();

    }

}