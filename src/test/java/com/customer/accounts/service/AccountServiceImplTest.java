package com.customer.accounts.service;

import com.customer.accounts.dto.AccountResponse;
import com.customer.accounts.model.Account;
import com.customer.accounts.repository.AccountRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountServiceImplTest {

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private AccountServiceImpl accountService;

   private Account account;

    @BeforeEach
    void setUp() {
       account=new Account(1L, "123456789");
    }
    @Test
    void createAccount_should_return_response_when_successful() {
        // Given
        when(accountRepository.save(any(Account.class))).thenReturn(account);

        // When
        AccountResponse response = accountService.createAccount("123456789");

        // Then
        assertNotNull(response);
        assertEquals(1L, response.accountId());
        assertEquals("123456789", response.documentNumber());
        verify(accountRepository, times(1)).save(any(Account.class));
    }

    @Test
    void createAccount_should_throw_exception_when_duplicate_documentNumber() {
        // Given
        when(accountRepository.save(any(Account.class))).thenThrow(DataIntegrityViolationException.class);

        // When / Then
        DataIntegrityViolationException ex = assertThrows(
                DataIntegrityViolationException.class,
                () -> accountService.createAccount("123456789")
        );

        assertEquals("Account already exists with document_number:123456789", ex.getMessage());
        verify(accountRepository, times(1)).save(any(Account.class));
    }

    @Test
    void getAccountById_should_return_response_when_account_exists() {
        // Given
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));

        // When
        AccountResponse response = accountService.getAccountById(1L);

        // Then
        assertNotNull(response);
        assertEquals(1L, response.accountId());
        assertEquals("123456789", response.documentNumber());
        verify(accountRepository, times(1)).findById(1L);
    }

    @Test
    void getAccountById_should_throw_exception_when_not_found() {
        // Given
        when(accountRepository.findById(2L)).thenReturn(Optional.empty());

        // When / Then
        EntityNotFoundException ex = assertThrows(
                EntityNotFoundException.class,
                () -> accountService.getAccountById(2L)
        );

        assertEquals("Account not found with ID:2", ex.getMessage());
        verify(accountRepository, times(1)).findById(2L);
    }
}
