package com.stockmarket.usstockservice.controller;

import com.stockmarket.usstockservice.model.Stock;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
public class UsStockController {
    @Value("${server.port}")
    private String port;

    @GetMapping("/stocks/us")
    public Stock getStock(
            @RequestHeader("X-Gateway-Name") String gatewayName,
            @RequestHeader("X-Forwarded-For") String clientIp,
            @RequestHeader("X-Application") String application,
            @RequestHeader("X-Environment") String environment) {

        System.out.println("Gateway : " + gatewayName);
        System.out.println("Client IP : " + clientIp);
        System.out.println("Application : " + application);
        System.out.println("Environment : " + environment);


        return new Stock(
                "US",
                "Apple",
                "AAPL",
                new BigDecimal("210.55"),
                port
        );
    }
}