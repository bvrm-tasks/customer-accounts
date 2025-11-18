package com.customer.accounts.service;

import com.customer.accounts.dto.TransactionRequest;
import com.customer.accounts.dto.TransactionResponse;
import com.customer.accounts.model.Account;
import com.customer.accounts.model.OperationType;
import com.customer.accounts.model.Transaction;
import com.customer.accounts.repository.AccountRepository;
import com.customer.accounts.repository.OperationTypesRepository;
import com.customer.accounts.repository.TransactionRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionServiceImplTest {

    @Mock
    private TransactionRepository transactionRepository;

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private OperationTypesRepository operationTypesRepository;

    @InjectMocks
    private TransactionServiceImpl transactionService;

    private Account account;
    private OperationType operationType;
    private OperationType operationType1;
    private TransactionRequest transactionRequest;
    private TransactionRequest transactionRequest1;

    @BeforeEach
    void setUp() {
        account = new Account(1L, "12345678900",BigDecimal.ZERO,BigDecimal.valueOf(1000));
        operationType = new OperationType(4L, "PAYMENT");
        operationType1 = new OperationType(1L, "PURCHASE");

        transactionRequest = new TransactionRequest(1L, 4L, new BigDecimal("100.0"));
        transactionRequest1 = new TransactionRequest(1l, 1L, new BigDecimal("50.0"));

    }

    @Test
    void createTransaction_should_store_positive_amount_for_payment() {
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));
        when(operationTypesRepository.findById(4L)).thenReturn(Optional.of(operationType));

        Transaction transaction = new Transaction(account, operationType, BigDecimal.valueOf(100.0), LocalDateTime.now());
        when(transactionRepository.save(any(Transaction.class))).thenReturn(transaction);

        TransactionResponse response = transactionService.createTransaction(transactionRequest);

        assertNotNull(response);
        assertEquals(100.0, response.amount().doubleValue());
        verify(transactionRepository, times(1)).save(any(Transaction.class));
    }

    @Test
    void createTransaction_should_store_negative_amount_for_purchase() {
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));
        when(operationTypesRepository.findById(1L)).thenReturn(Optional.of(operationType1));

        Transaction transaction = new Transaction(account, operationType1, BigDecimal.valueOf(-50.0), LocalDateTime.now());
        when(transactionRepository.save(any(Transaction.class))).thenReturn(transaction);

        TransactionResponse response = transactionService.createTransaction(transactionRequest1);

        assertNotNull(response);
        assertEquals(-50.0, response.amount().doubleValue());
        verify(transactionRepository, times(1)).save(any(Transaction.class));
    }

    @Test
    void createTransaction_should_throw_exception_when_account_not_found() {
        when(accountRepository.findById(1L)).thenReturn(Optional.empty());

        EntityNotFoundException ex = assertThrows(
                EntityNotFoundException.class,
                () -> transactionService.createTransaction(transactionRequest)
        );

        assertEquals("Account not found with ID: 1", ex.getMessage());
        verify(transactionRepository, never()).save(any(Transaction.class));
    }

    @Test
    void createTransaction_should_throw_exception_when_operation_type_not_found() {
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));
        when(operationTypesRepository.findById(4L)).thenReturn(Optional.empty());

        EntityNotFoundException ex = assertThrows(
                EntityNotFoundException.class,
                () -> transactionService.createTransaction(transactionRequest)
        );

        assertEquals("OperationType not found with ID: 4", ex.getMessage());
        verify(transactionRepository, never()).save(any(Transaction.class));
    }
}
