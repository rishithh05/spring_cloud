package com.stockmarket.apigateway.controller;

import java.util.Random;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;

@RestController
public class StockGatewayController {

    @Autowired
    private WebClient.Builder webClientBuilder;

    @GetMapping("/stock")

    // Retry 3 times before failing
    @Retry(name = "us-stock", fallbackMethod = "fallback")

    // Allow only configured requests
    @RateLimiter(name = "us-stock")

    // Limit concurrent requests
    @Bulkhead(name = "us-stock")

    public Mono<String> getStock() {

        return webClientBuilder
                .build()
                .get()
                .uri("http://US-STOCK-SERVICE/stocks/us")
                .retrieve()
                .bodyToMono(String.class);
    }

    public Mono<String> fallback(Exception ex) {

        return Mono.just("Fallback from Retry/RateLimiter/Bulkhead");
    }

}