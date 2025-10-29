package com.customer.accounts.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(description = "Response payload for transaction details")
public record TransactionResponse(@JsonProperty("transaction_id") Long transactionId,
                                  @JsonProperty("account_id") Long accountId,
                                  @JsonProperty("operation_type_id") Long operationTypeId,
                                  @JsonProperty("amount") BigDecimal amount) {
    /*@JsonProperty("event_date")
    private LocalDateTime eventDate;*/


}
