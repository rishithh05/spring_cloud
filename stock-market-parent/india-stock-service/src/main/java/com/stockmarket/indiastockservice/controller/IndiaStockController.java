package com.stockmarket.indiastockservice.controller;

import com.stockmarket.indiastockservice.model.Stock;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
public class IndiaStockController {

    @Value("${server.port}")
    private String port;

    @GetMapping("/stocks/india")
    public Stock getStock() {

        return new Stock(
                "India",
                "Reliance Industries",
                "RELIANCE",
                new BigDecimal("1542.25"),
                port);

    }

}