package com.customer.accounts.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Schema(description = "Request payload for creating a new transaction")
public record TransactionRequest(
        @JsonProperty("account_id") @NotNull(message = "Account ID is required")
        Long accountId,

        @JsonProperty("operation_type_id") @NotNull(message = "Operation Type ID is required")
        Long operationTypeId,

        @JsonProperty("amount")
        @NotNull(message = "Amount is required")
        @DecimalMin(value = "0.01", message = "Amount must be greater than zero")
        @Digits(integer = 12, fraction = 2, message = "Amount must be a valid monetary value with up to 12 digits and 2 decimal places")
        BigDecimal amount) {
}
