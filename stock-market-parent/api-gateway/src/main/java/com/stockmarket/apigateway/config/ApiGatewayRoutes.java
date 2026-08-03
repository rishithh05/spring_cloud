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

                 //URL

                .route("url-v1", r -> r
                        .path("/v1/us-stock")
                        .filters(f -> f.rewritePath("/v1/us-stock", "/stocks/us/v1"))
                        .uri("lb://US-STOCK-SERVICE"))

                .route("url-v2", r -> r
                        .path("/v2/us-stock")
                        .filters(f -> f.rewritePath("/v2/us-stock", "/stocks/us/v2"))
                        .uri("lb://US-STOCK-SERVICE"))

                // Header

                .route("header-v1", r -> r
                        .path("/stocks/us")
                        .and()
                        .header("API-Version", "1")
                        .filters(f -> f.rewritePath("/stocks/us", "/stocks/us/v1"))
                        .uri("lb://US-STOCK-SERVICE"))

                .route("header-v2", r -> r
                        .path("/stocks/us")
                        .and()
                        .header("API-Version", "2")
                        .filters(f -> f.rewritePath("/stocks/us", "/stocks/us/v2"))
                        .uri("lb://US-STOCK-SERVICE"))

                // Query

                .route("query-v1", r -> r
                        .path("/stocks/us")
                        .and()
                        .query("version", "1")
                        .filters(f -> f.rewritePath("/stocks/us", "/stocks/us/v1"))
                        .uri("lb://US-STOCK-SERVICE"))

                .route("query-v2", r -> r
                        .path("/stocks/us")
                        .and()
                        .query("version", "2")
                        .filters(f -> f.rewritePath("/stocks/us", "/stocks/us/v2"))
                        .uri("lb://US-STOCK-SERVICE"))

                //lb

//                .route("us-stock-lb", r -> r
//                        .path("/lb/stocks/us")
//                        .filters(f -> f.rewritePath("/lb/stocks/us", "/stocks/us/v1"))
//                        .uri("lb://US-STOCK-SERVICE"))
//
//                // http:
//                .route("us-stock-http", r -> r
//                        .path("/http/stocks/us")
//                        .filters(f -> f.rewritePath("/http/stocks/us", "/stocks/us/v1"))
//                        .uri("http://localhost:8081"))

                .build();

    }

}
