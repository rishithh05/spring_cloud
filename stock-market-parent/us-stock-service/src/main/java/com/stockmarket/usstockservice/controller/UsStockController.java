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

    @GetMapping("/stocks/us")
    public Stock getStock() {

        System.out.println("=================================");
        System.out.println("US Stock Service Request Received");
        System.out.println("Returning Stock Details");
        System.out.println("=================================");

        return new Stock(
                "US",
                "Apple",
                "AAPL",
                new BigDecimal("210.55"),
                port
        );
    }
}