package com.example.portfolio.controller;

import com.example.portfolio.model.TopStock;
import com.example.portfolio.service.TopStockService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/top-stocks")
@RequiredArgsConstructor
public class TopStockController {
    private final TopStockService topStockService;

    @GetMapping
    public ResponseEntity<List<TopStock>> getTop50Stocks() {
        return ResponseEntity.ok(topStockService.getTop50Stocks());
    }
}