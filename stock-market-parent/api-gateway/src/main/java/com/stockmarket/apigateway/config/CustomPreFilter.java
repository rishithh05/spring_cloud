package com.stockmarket.apigateway.config;

import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomPreFilter {

    @Bean
    public GlobalFilter addCustomHeader() {

        return (exchange, chain) -> {

            System.out.println("Pre Filter Executed");

            var request = exchange.getRequest()
                    .mutate()
                    .header("X-Gateway-Name", "Stock-Gateway")
                    .build();

            return chain.filter(
                    exchange.mutate()
                            .request(request)
                            .build()
            );
        };
    }
}