package com.example.portfolio.controller;

import com.example.portfolio.service.FyersLivePriceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/live-price")
@RequiredArgsConstructor
@CrossOrigin // allow React access
public class LivePriceController {

    private final FyersLivePriceService livePriceService;

    @GetMapping("/{symbol}")
    public BigDecimal getLivePrice(@PathVariable String symbol) {
        return livePriceService.getLivePrice(symbol);
    }
}
