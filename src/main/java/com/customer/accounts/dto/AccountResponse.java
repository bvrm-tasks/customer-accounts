package com.customer.accounts.dto;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(description = "Request payload for creating a new account")
public record AccountResponse(@JsonProperty("account_id") Long accountId,
                              @JsonProperty("document_number") String documentNumber,
                              @JsonProperty ("account_balance") BigDecimal balance,
                              @JsonProperty ("credit_limit") BigDecimal limit) {
    public AccountResponse(Long accountId, String documentNumber,BigDecimal balance,BigDecimal limit) {
        this.accountId = accountId;
        this.documentNumber = documentNumber;
        this.balance = balance;
        this.limit = limit;
    }
}
