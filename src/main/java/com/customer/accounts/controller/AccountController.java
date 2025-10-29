package com.customer.accounts.controller;

import com.customer.accounts.dto.AccountRequest;
import com.customer.accounts.dto.AccountResponse;
import com.customer.accounts.service.AccountService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Accounts", description = "Operations for Accounts")
@RestController
@RequestMapping("/accounts")
public class AccountController {

private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<AccountResponse> saveAccount(final @Valid @RequestBody AccountRequest account){
        return ResponseEntity.ok(accountService.createAccount(account.documentNumber()));
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<AccountResponse> getAccount(final @PathVariable Long accountId){
        return ResponseEntity.ok(accountService.getAccountById(accountId));
    }
}
