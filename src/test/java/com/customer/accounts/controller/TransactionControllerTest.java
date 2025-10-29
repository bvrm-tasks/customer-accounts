package com.customer.accounts.controller;

import com.customer.accounts.dto.TransactionRequest;
import com.customer.accounts.dto.TransactionResponse;
import com.customer.accounts.service.TransactionService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TransactionController.class)
class TransactionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TransactionService transactionService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createTransaction_shouldReturnTransactionResponse_whenValidRequest() throws Exception {
        // Arrange
        TransactionRequest transactionRequest = new TransactionRequest(1L, 2L, BigDecimal.valueOf(100.50));
        TransactionResponse response = new TransactionResponse(
                1L,
                1L,
                2L,
                new BigDecimal("100.50")
                //null
        );

        Mockito.when(transactionService.createTransaction(any(TransactionRequest.class)))
                .thenReturn(response);

        // Act & Assert
        mockMvc.perform(post("/transactions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(transactionRequest)))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.transaction_id").value(1))
                .andExpect(jsonPath("$.account_id").value(1))
                .andExpect(jsonPath("$.operation_type_id").value(2))
                .andExpect(jsonPath("$.amount").value(100.50)
                );

        Mockito.verify(transactionService).createTransaction(any(TransactionRequest.class));
    }

    @Test
    void createTransaction_shouldReturnBadRequest_whenInvalidRequest() throws Exception {
        // Arrange: missing required fields
        TransactionRequest invalidRequest = new TransactionRequest(null, null, BigDecimal.valueOf(-100.0));

        // Act & Assert
        mockMvc.perform(post("/transactions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest());
    }
}
