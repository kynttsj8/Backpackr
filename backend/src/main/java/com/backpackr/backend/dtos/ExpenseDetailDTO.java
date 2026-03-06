package com.backpackr.backend.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ExpenseDetailDTO {
    private UUID id;
    private BigDecimal amount;
    private String currency;
    private String note;
    private LocalDateTime createdAt;
    private List<PayerDetail> payers;

    @Data
    @Builder
    public static class PayerDetail {
        private String username;
        private BigDecimal amountPaid;
        private BigDecimal amountOwned;
    }
}
