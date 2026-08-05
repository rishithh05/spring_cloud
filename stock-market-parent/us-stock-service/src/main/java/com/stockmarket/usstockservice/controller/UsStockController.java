package com.stockmarket.usstockservice.controller;

import com.stockmarket.usstockservice.model.Stock;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import java.math.BigDecimal;

@RestController
public class UsStockController {

    @Value("${server.port}")
    private String port;

    @Bulkhead(
            name = "us-stock",
            type = Bulkhead.Type.SEMAPHORE,
            fallbackMethod = "fallback"
    )
    @GetMapping("/stocks/us")
    public Stock getStock() throws Exception {

        System.out.println("Request Started");

        Thread.sleep(30000);

        System.out.println("Request Completed");

        return new Stock(
                "US",
                "Apple",
                "AAPL",
                new BigDecimal("210.55"),
                port
        );
    }

    public Stock fallback(Throwable t) {

        System.out.println("Bulkhead Full");

        return new Stock(
                "US",
                "Fallback",
                "N/A",
                BigDecimal.ZERO,
                port
        );
    }
}