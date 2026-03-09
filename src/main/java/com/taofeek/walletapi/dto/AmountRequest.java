package com.taofeek.walletapi.dto;

import jakarta.validation.constraints.DecimalMin;
import java.math.BigDecimal;

public class AmountRequest {

    @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
    private BigDecimal amount;

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}