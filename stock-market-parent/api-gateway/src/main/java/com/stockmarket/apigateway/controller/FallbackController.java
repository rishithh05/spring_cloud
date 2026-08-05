package com.stockmarket.apigateway.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FallbackController {

    @GetMapping("/fallback/us-stock")
    public String fallback() {

        System.out.println();
        System.out.println("******** FALLBACK EXECUTED ********");
        System.out.println("Returning fallback response");
        System.out.println("***********************************");
        System.out.println();

        return "US Stock Service is temporarily unavailable. Please try again later.";

    }

}