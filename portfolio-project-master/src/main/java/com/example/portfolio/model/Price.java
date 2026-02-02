package com.example.portfolio.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
@Entity
@Data
public class Price {
    @Id
    private Long id;
    private OffsetDateTime date;
    private BigDecimal adjClose;
    private BigDecimal adjOpen;
    private BigDecimal adjHigh;
    private BigDecimal adjLow;
    private long adjVolume;
    private BigDecimal close;


    private BigDecimal divCash;
    private BigDecimal high;
    private BigDecimal low;
    private BigDecimal open;
    private BigDecimal splitFactor;
    private long volume;


}
