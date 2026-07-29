package com.stockmarket.stockportfolioservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Stock {

    private String market;

    private String company;

    private String symbol;

    private BigDecimal price;

    private String port;

}