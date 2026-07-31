package com.stockmarket.usstockservice.controller;

import com.stockmarket.usstockservice.model.StockV1;
import com.stockmarket.usstockservice.model.StockV2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
public class UsStockController {
    @Value("${server.port}")
    private String port;

    @GetMapping("/stocks/us/v1")
    public StockV1 getStock() {

        return new StockV1(
                "US",
                "Apple",
                "AAPL",
                new BigDecimal("210.55"),
                port
        );

    }
    @GetMapping("/stocks/us/v2")
    public StockV2 getStockV2() {

        return new StockV2(
                "US",
                "Apple",
                "AAPL",
                new BigDecimal("210.55"),
                "USD",
                "NASDAQ",
                "Technology",
                port
        );
    }

}