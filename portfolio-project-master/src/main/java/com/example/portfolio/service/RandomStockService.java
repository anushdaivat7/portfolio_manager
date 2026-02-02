package com.example.portfolio.service;

import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class RandomStockService {
    // List of popular stocks with their names and tickers
    private final List<String[]> AVAILABLE_STOCKS = Arrays.asList(
            new String[]{"Reliance Industries Limited", "RELIANCE"},
            new String[]{"Tata Consultancy Services", "TCS"},
            new String[]{"HDFC Bank Limited", "HDFCBANK"},
            new String[]{"Infosys Limited", "INFY"},
            new String[]{"ICICI Bank Limited", "ICICIBANK"},
            new String[]{"State Bank of India", "SBIN"},
            new String[]{"Hindustan Unilever Limited", "HUL"},
            new String[]{"Bharti Airtel Limited", "BHARTIARTL"},
            new String[]{"Kotak Mahindra Bank", "KOTAKBANK"},
            new String[]{"Larsen & Toubro Limited", "LT"},
            new String[]{"Maruti Suzuki India Limited", "MARUTI"},
            new String[]{"Wipro Limited", "WIPRO"},
            new String[]{"Axis Bank Limited", "AXISBANK"},
            new String[]{"Bajaj Finance Limited", "BAJFINANCE"},
            new String[]{"Adani Green Energy Limited", "ADANIGREEN"}

    );

    public List<String[]> getRandomStocks(int count) {
        if (count > AVAILABLE_STOCKS.size()) {
            throw new IllegalArgumentException("Requested count exceeds available stocks");
        }

        return new Random()
                .ints(0, AVAILABLE_STOCKS.size())
                .distinct()
                .limit(count)
                .mapToObj(AVAILABLE_STOCKS::get)
                .collect(Collectors.toList());
    }
}
