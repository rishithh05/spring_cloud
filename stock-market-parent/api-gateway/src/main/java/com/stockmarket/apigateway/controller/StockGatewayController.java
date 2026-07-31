package com.stockmarket.apigateway.controller;

import java.util.Random;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;

@RestController
public class StockGatewayController {

    private final WebClient.Builder webClientBuilder;

    public StockGatewayController(WebClient.Builder webClientBuilder) {
        this.webClientBuilder = webClientBuilder;
    }

    @GetMapping("/stock")
    public Mono<String> getStock() {

        Random random = new Random();

        boolean usStock = random.nextBoolean();

        String serviceName;
        String endpoint;

        if (usStock) {

            serviceName = "US-STOCK-SERVICE";
            endpoint = "/stocks/us";

            System.out.println("Routing to US Stock Service");

        } else {

            serviceName = "INDIA-STOCK-SERVICE";
            endpoint = "/stocks/india";

            System.out.println("Routing to India Stock Service");
        }

        return webClientBuilder
                .build()
                .get()
                .uri("http://" + serviceName + endpoint)
                .retrieve()
                .bodyToMono(String.class);

    }

}