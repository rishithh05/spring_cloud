package com.stockmarket.usstockservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StockV2 {

    private String market;
    private String company;
    private String symbol;
    private BigDecimal price;
    private String currency;
    private String exchange;
    private String sector;
    private String port;

}