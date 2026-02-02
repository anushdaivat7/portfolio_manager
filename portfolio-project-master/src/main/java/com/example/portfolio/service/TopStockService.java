package com.example.portfolio.service;

import com.example.portfolio.model.Stock;
import com.example.portfolio.model.TopStock;
import com.example.portfolio.repository.TopStockRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class TopStockService {
    //In this service we are targeting top stocks according to bulk data
    private final TopStockRepository topStockRepository;
    private final Random random = new Random();
    @PostConstruct
    public void initializeTopStocks(){
        if(topStockRepository.count() == 0){
            //this repo can be expanded to automatic data ingestion ->future aspect
            String[][] stocksData = {
                    {"Reliance Industries Limited", "RELIANCE"},
                    {"Tata Consultancy Services", "TCS"},
                    {"HDFC Bank Limited", "HDFCBANK"},
                    {"Infosys Limited", "INFY"},
                    {"ICICI Bank Limited", "ICICIBANK"},
                    {"State Bank of India", "SBIN"},
                    {"Hindustan Unilever Limited", "HUL"},
                    {"Bharti Airtel Limited", "BHARTIARTL"},
                    {"Kotak Mahindra Bank", "KOTAKBANK"},
                    {"Larsen & Toubro Limited", "LT"},
                    {"Maruti Suzuki India Limited", "MARUTI"},
                    {"Wipro Limited", "WIPRO"},
                    {"Axis Bank Limited", "AXISBANK"},
                    {"Bajaj Finance Limited", "BAJFINANCE"},
                    {"Adani Green Energy Limited", "ADANIGREEN"}
            };
            for (String[] stockData : stocksData) {
                TopStock stock = new TopStock();
                stock.setName(stockData[0]);
                stock.setSymbol(stockData[1]);
                updateRandomPrice(stock);
                topStockRepository.save(stock);
            }
        }
    }
    public List<TopStock> getTop50Stocks() {
        List<TopStock> stocks = topStockRepository.findAll();
        stocks.forEach(this::updateRandomPrice);
        return stocks;
    }
    private void updateRandomPrice(TopStock stock) {
        double basePrice = 100.0;
        double randomFactor = 0.9 + random.nextDouble() * 0.2;
        stock.setCurrentPrice(BigDecimal.valueOf(basePrice * randomFactor));
        stock.setPriceChangePercent(BigDecimal.valueOf((randomFactor - 1) * 100));
        stock.setMarketCap(BigDecimal.valueOf(random.nextDouble() * 1000000000));
        stock.setVolume(random.nextLong(1000000));
    }
}
