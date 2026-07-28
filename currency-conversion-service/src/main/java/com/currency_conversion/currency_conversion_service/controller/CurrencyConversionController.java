package com.currency_conversion.currency_conversion_service.controller;


import com.currency_conversion.currency_conversion_service.entity.CurrencyConversion;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@RestController
public class CurrencyConversionController {

    @GetMapping("/currency-conversion/from/{from}/to/{to}/quantity/{quantity}")
    public CurrencyConversion calculateCurrencyConversion(
            @PathVariable String from,
            @PathVariable String to,
            @PathVariable BigDecimal quantity) {


        Map<String, String> uriVariables = new HashMap<>();
        uriVariables.put("from", from);
        uriVariables.put("to", to);

        ResponseEntity<CurrencyConversion> responseEntity =
                new RestTemplate().exchange(
                        "http://localhost:8000/currency-exchange/from/{from}/to/{to}",
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<CurrencyConversion>() {},
                        uriVariables);

        CurrencyConversion response = responseEntity.getBody();

        return new CurrencyConversion(
                response.getId(),
                response.getFrom(),
                response.getTo(),
                response.getConversionMultiple(),
                quantity,
                quantity.multiply(response.getConversionMultiple()),
                response.getEnvironment()
        );
    }
}
