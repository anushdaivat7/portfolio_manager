package com.example.portfolio.service;

import com.example.portfolio.model.Price;

import java.math.BigDecimal;
import java.util.List;

public interface PriceService {
    BigDecimal getCurrentPrice(String ticker);
    List<Price> getHistoricalPrices(String ticker, String startDate, String endDate);
    List<Price> getTop50Stocks();
    //BigDecimal getCurrentPrice(String name);
}
