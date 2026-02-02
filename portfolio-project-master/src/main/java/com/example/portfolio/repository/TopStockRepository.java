package com.example.portfolio.repository;

import com.example.portfolio.model.TopStock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopStockRepository extends JpaRepository<TopStock,Long> {
}
