package com.currencyexchange.currency_exchange_service.controller;



import com.currencyexchange.currency_exchange_service.entity.CurrencyExchange;
import com.currencyexchange.currency_exchange_service.service.CurrencyExchangeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/currency-exchange")
public class CurrencyExchangeController {

    private final CurrencyExchangeService service;

    public CurrencyExchangeController(CurrencyExchangeService service) {
        this.service = service;
    }

    @GetMapping("/from/{from}/to/{to}")
    public CurrencyExchange retrieveExchangeValue(
            @PathVariable String from,
            @PathVariable String to) {

        return service.getExchangeValue(from, to);
    }

}
