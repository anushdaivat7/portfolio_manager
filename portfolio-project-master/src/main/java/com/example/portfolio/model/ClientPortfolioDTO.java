package com.example.portfolio.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientPortfolioDTO {

    private Long id;
    private String ticker;
    private Integer quantity;
    private BigDecimal buyPrice;
}
