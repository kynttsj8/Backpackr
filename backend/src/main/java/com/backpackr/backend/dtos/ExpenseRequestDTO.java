package com.backpackr.backend.dtos;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import lombok.Data;

@Data
public class ExpenseRequestDTO {
    private UUID tripId;
    private BigDecimal amount;
    private String currency;
    private String note;
    private List<PayerInfo> payers; 
    
    @Data
    public static class PayerInfo {
        private UUID userId;
        private BigDecimal amountPaid;
    }
}
