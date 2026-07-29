package com.stockmarket.stockportfolioservice.controller;

import com.stockmarket.stockportfolioservice.model.Stock;
import com.stockmarket.stockportfolioservice.proxy.IndiaStockProxy;
import com.stockmarket.stockportfolioservice.proxy.UsStockProxy;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/portfolio")
public class PortfolioController {

    private final UsStockProxy usStockProxy;
    private final IndiaStockProxy indiaStockProxy;

    public PortfolioController(UsStockProxy usStockProxy,
                               IndiaStockProxy indiaStockProxy) {
        this.usStockProxy = usStockProxy;
        this.indiaStockProxy = indiaStockProxy;
    }

    @GetMapping("/{market}")
    public Stock getStock(@PathVariable("market") String market) {

        if ("us".equalsIgnoreCase(market)) {
            return usStockProxy.getUsStock();
        } else if ("india".equalsIgnoreCase(market)) {
            return indiaStockProxy.getIndiaStock();
        }

        throw new RuntimeException("Invalid Market");
    }
}