

package com.stockmarket.stockportfolioservice.proxy;

import com.stockmarket.stockportfolioservice.model.Stock;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "INDIA-STOCK-SERVICE")
public interface IndiaStockProxy {

    @GetMapping("/stocks/india")
    Stock getIndiaStock();

}