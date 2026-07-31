package com.stockmarket.shippingservice.controller;


import com.stockmarket.shippingservice.model.Shipping;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ShippingController {

    @Value("${server.port}")
    private int port;

    @GetMapping("/shipping")
    public Shipping getShipping() {

        return new Shipping(
                "India",
                "BlueDart",
                "BD123456789",
                "In Transit",
                "02-Aug-2026",
                port
        );

    }

}