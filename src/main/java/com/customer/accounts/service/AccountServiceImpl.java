package com.customer.accounts.service;

import com.customer.accounts.dto.AccountResponse;
import com.customer.accounts.model.Account;
import com.customer.accounts.repository.AccountRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }
    @Override
    public AccountResponse createAccount(String documentNumber) {
        try {
            var account = new Account(null,documentNumber, BigDecimal.ZERO,BigDecimal.valueOf(1000));
            return account.toAccountResponse(accountRepository.save(account));
        } catch (DataIntegrityViolationException ex) {
            throw new DataIntegrityViolationException("Account already exists with document_number:" + documentNumber);
        }
    }

    @Override
    public AccountResponse getAccountById(Long id) {
        return accountRepository.findById(id)
                .map(new Account()::toAccountResponse)
                .orElseThrow(() -> new EntityNotFoundException("Account not found with ID:" + id));
    }
}
