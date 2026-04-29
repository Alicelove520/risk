package org.example.risk.model;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class TransactionRequest {
    private String userId;
    private BigDecimal amount;
    private LocalDateTime transactionTime;
    private String merchantType;
}