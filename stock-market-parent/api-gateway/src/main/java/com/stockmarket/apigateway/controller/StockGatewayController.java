package com.stockmarket.apigateway.controller;

import java.util.Random;

import com.stockmarket.apigateway.Response.AggregateStockResponse;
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
    public Mono<AggregateStockResponse> getStock() {

        Mono<Object> usStock = webClientBuilder
                .build()
                .get()
                .uri("http://US-STOCK-SERVICE/stocks/us")
                .retrieve()
                .bodyToMono(Object.class);

        Mono<Object> indiaStock = webClientBuilder
                .build()
                .get()
                .uri("http://INDIA-STOCK-SERVICE/stocks/india")
                .retrieve()
                .bodyToMono(Object.class);

        return Mono.zip(usStock, indiaStock)
                .map(tuple -> new AggregateStockResponse(
                        tuple.getT1(),
                        tuple.getT2()
                ));
    }

}