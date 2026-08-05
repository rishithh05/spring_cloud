package com.stockmarket.usstockservice.controller;

import com.stockmarket.usstockservice.model.Stock;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
public class UsStockController {

    @Value("${server.port}")
    private String port;

    private int count = 0;

    @GetMapping("/stocks/us")
    public Stock getStock() throws Exception {

        System.out.println();
        System.out.println("==================================");
        System.out.println("US Stock Service Request Received");
        System.out.println("Sleeping for 5 seconds...");
        System.out.println("==================================");

        Thread.sleep(5000);

        System.out.println("Returning Response");

        return new Stock(
                "US",
                "Apple",
                "AAPL",
                new BigDecimal("210.55"),
                port
        );

    }

}