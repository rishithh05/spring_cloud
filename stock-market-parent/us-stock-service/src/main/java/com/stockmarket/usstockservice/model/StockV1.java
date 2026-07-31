package com.stockmarket.usstockservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockV1 {

    private String market;
    private String company;
    private String symbol;
    private BigDecimal price;
    private String port;

}