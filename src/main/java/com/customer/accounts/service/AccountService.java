package com.customer.accounts.service;

import com.customer.accounts.dto.AccountResponse;

public interface AccountService {
    AccountResponse createAccount(String documentNumber);

    AccountResponse getAccountById(Long id);
}
