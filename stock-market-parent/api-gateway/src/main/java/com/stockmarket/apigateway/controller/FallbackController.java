package com.stockmarket.apigateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FallbackController {

    @GetMapping("/fallback/us-stock")
    public String fallback() {

        System.out.println();
        System.out.println("============== TIMEOUT ==============");
        System.out.println("Returning Fallback Response");
        System.out.println("=====================================");
        System.out.println();

        return "US Stock Service timed out. Please try again later.";

    }

}