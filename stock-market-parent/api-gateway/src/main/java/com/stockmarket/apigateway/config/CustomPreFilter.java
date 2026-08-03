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

            String clientIp = exchange.getRequest()
                    .getRemoteAddress()
                    .getAddress()
                    .getHostAddress();

            var request = exchange.getRequest()
                    .mutate()
                    .header("X-Gateway-Name", "Stock-Gateway")
                    .header("X-Forwarded-For", clientIp)
                    .header("X-Application", "Stock-Market")
                    .header("X-Environment", "Development")
                    .build();
            System.out.println("Headers after Pre Filter:");
            request.getHeaders().forEach((key, value) ->
                    System.out.println(key + " : " + value));


            return chain.filter(
                    exchange.mutate()
                            .request(request)
                            .build()
            );
        };
    }
}