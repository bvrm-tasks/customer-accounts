package com.customer.accounts.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

@Schema(description = "Request payload for creating a new account")
public record AccountRequest(
        @JsonProperty("document_number")
        @NotBlank(message = "Document number must not be blank or whitespace")
        @Size(min = 11, max = 11, message = "Document number must be exactly 11 digits")
        @Schema(description = "Unique document number of the account owner", example = "12345678900")
        String documentNumber) {

}
