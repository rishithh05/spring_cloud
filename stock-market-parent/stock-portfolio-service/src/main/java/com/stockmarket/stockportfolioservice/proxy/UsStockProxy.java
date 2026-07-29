package com.stockmarket.stockportfolioservice.proxy;

import com.stockmarket.stockportfolioservice.model.Stock;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "US-STOCK-SERVICE")
public interface UsStockProxy {

    @GetMapping("/stocks/us")
    Stock getUsStock();

}