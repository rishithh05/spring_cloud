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
    public Stock getStock() {

        count++;

        System.out.println();
        System.out.println("Attempt : " + count);

        if (count <= 2) {

            System.out.println("Simulating Temporary Failure");

            throw new RuntimeException("Temporary Failure");

        }

        System.out.println("Returning Successful Response");

        count = 0;

        return new Stock(

                "US",
                "Apple",
                "AAPL",
                new BigDecimal("210.55"),
                port

        );

    }

}