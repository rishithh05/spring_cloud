package com.stockmarket.apigateway.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public class AggregateStockResponse {

        private Object usStock;
        private Object indiaStock;
}
