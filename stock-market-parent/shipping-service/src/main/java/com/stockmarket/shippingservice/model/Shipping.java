package com.stockmarket.shippingservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Shipping {

    private String country;
    private String company;
    private String trackingNumber;
    private String shipmentStatus;
    private String estimatedDelivery;
    private int port;

}