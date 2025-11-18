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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final OperationTypesRepository operationTypesRepository;

    public TransactionServiceImpl(TransactionRepository transactionRepository,
                                  AccountRepository accountRepository,
                                  OperationTypesRepository operationTypesRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
        this.operationTypesRepository = operationTypesRepository;
    }

    @Transactional
    @Override
    public TransactionResponse createTransaction(TransactionRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("TransactionRequest should not be null");
        }
        Account account = accountRepository.findById(request.accountId())
                .orElseThrow(() -> new EntityNotFoundException("Account not found with ID: " + request.accountId()));

        OperationType operationType = operationTypesRepository.findById(request.operationTypeId())
                .orElseThrow(() -> new EntityNotFoundException("OperationType not found with ID: " + request.operationTypeId()));

        if (operationType.getOperationTypeId() != 4 && (
                account.getCreditLimit().add(account.getBalance()).doubleValue() < request.amount().doubleValue())) {
            throw new IllegalArgumentException("Insufficient funds for this transaction.");
        }

        var amount = normalizeAmountByOperationType(operationType.getOperationTypeId(), request.amount());

        var updatedAccount = new Account(account.getAccountId(),
                account.getDocumentNumber(),
                account.getBalance(),
                account.getCreditLimit().add(amount));
        accountRepository.save(updatedAccount);
        Transaction transaction = new Transaction(account, operationType, amount, LocalDateTime.now());

        return transaction.toTransactionResponse(transactionRepository.save(transaction));
    }
}
