package com.customer.accounts.controller;

import com.customer.accounts.dto.AccountRequest;
import com.customer.accounts.dto.AccountResponse;
import com.customer.accounts.service.AccountService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AccountController.class)
class AccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AccountService accountService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void saveAccount_shouldReturnAccountResponse_whenValidRequest() throws Exception {
        // Arrange
        AccountRequest request = new AccountRequest("12345678900");

        AccountResponse response = new AccountResponse(1L, "12345678900", BigDecimal.ZERO, BigDecimal.valueOf(1000.00));
        Mockito.when(accountService.createAccount(anyString()))
                .thenReturn(response);

        // Act & Assert
        mockMvc.perform(post("/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.account_id").value(1))
                .andExpect(jsonPath("$.document_number").value("12345678900"))
                .andExpect(jsonPath("$.credit_limit").value(1000.00))
                .andExpect(jsonPath("$.account_balance").value(0.00));

        Mockito.verify(accountService).createAccount("12345678900");
    }

    @Test
    void getAccount_shouldReturnAccountResponse_whenAccountExists() throws Exception {
        // Arrange
        AccountResponse response = new AccountResponse(1L, "98765", BigDecimal.ZERO, BigDecimal.valueOf(1000.00));

        Mockito.when(accountService.getAccountById(eq(1L)))
                .thenReturn(response);

        // Act & Assert
        mockMvc.perform(get("/accounts/{accountId}", 1L)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.account_id").value(1))
                .andExpect(jsonPath("$.document_number").value("98765"))
                .andExpect(jsonPath("$.credit_limit").value(1000.00))
                .andExpect(jsonPath("$.account_balance").value(0.00));

        Mockito.verify(accountService).getAccountById(1L);
    }

    @Test
    void getAccount_shouldReturnNotFound_whenAccountDoesNotExist() throws Exception {
        // given
        long invalidAccountId = 999L;

        // service throws an exception  for a non-existent account
        Mockito.when(accountService.getAccountById(eq(invalidAccountId)))
                .thenThrow(new EntityNotFoundException("Account not found with id: " + invalidAccountId));

        // when & then
        mockMvc.perform(get("/accounts/{accountId}", invalidAccountId)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.error").value("Account not found with id: " + invalidAccountId));

        Mockito.verify(accountService).getAccountById(invalidAccountId);
    }

}
