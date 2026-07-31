package com.stockmarket.apigateway.config;

import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

@Configuration
public class CustomPostFilter {

    @Bean
    public GlobalFilter postFilter() {

        return (exchange, chain) ->

                chain.filter(exchange)
                        .then(Mono.fromRunnable(() -> {

                            System.out.println("Post Filter Executed");

                            exchange.getResponse()
                                    .getHeaders()
                                    .add("X-Gateway-Response", "100%-Success");

                        }));
    }
}
