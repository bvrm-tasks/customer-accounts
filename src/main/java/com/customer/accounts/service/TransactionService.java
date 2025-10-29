package com.customer.accounts.service;

import com.customer.accounts.dto.TransactionRequest;
import com.customer.accounts.dto.TransactionResponse;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

public interface TransactionService {
    @Transactional
    TransactionResponse createTransaction(TransactionRequest request);

    default BigDecimal normalizeAmountByOperationType(Long oprType, BigDecimal amount) {
        return oprType != 4 ? amount.abs().negate() : amount.abs();
    }
}
