package com.customer.accounts.dto;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Request payload for creating a new account")
public record AccountResponse(@JsonProperty("account_id") Long accountId,
                              @JsonProperty("document_number") String documentNumber) {
    public AccountResponse(Long accountId, String documentNumber) {
        this.accountId = accountId;
        this.documentNumber = documentNumber;
    }
}
