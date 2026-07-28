package com.currencyexchange.currency_exchange_service.service;

import com.currencyexchange.currency_exchange_service.entity.CurrencyExchange;
import com.currencyexchange.currency_exchange_service.repository.CurrencyExchangeRepository;
import com.currencyexchange.currency_exchange_service.exception.CurrencyNotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class CurrencyExchangeService {

    private final CurrencyExchangeRepository repository;

    @Value("${server.port}")
    private String environment;

    public CurrencyExchangeService(CurrencyExchangeRepository repository) {
        this.repository = repository;
    }

    public CurrencyExchange getExchangeValue(String from, String to) {

        CurrencyExchange exchange = repository.findByFromAndTo(from, to)
                .orElseThrow(() ->
                        new CurrencyNotFoundException(
                                "Exchange rate not found for " + from + " to " + to));

        exchange.setEnvironment(environment);

        return exchange;
    }

}