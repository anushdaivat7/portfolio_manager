package com.example.portfolio.service;

import com.example.portfolio.config.FyersConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class FyersLivePriceService {

    private final FyersConfig fyersConfig;

    public BigDecimal getLivePrice(String symbol) {

        RestTemplate restTemplate = fyersConfig.restTemplate();

        String url = fyersConfig.baseUrl +
                "/quotes?symbols=NSE:" + symbol + "-EQ";

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + fyersConfig.accessToken);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<Map> response =
                restTemplate.exchange(url, HttpMethod.GET, entity, Map.class);

        List<Map<String, Object>> data =
                (List<Map<String, Object>>) response.getBody().get("d");

        Map<String, Object> quote = data.get(0);
        Map<String, Object> values = (Map<String, Object>) quote.get("v");

        return new BigDecimal(values.get("lp").toString()); // last price
    }
}
