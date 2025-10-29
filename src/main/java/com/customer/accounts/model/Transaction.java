package com.customer.accounts.model;

import com.customer.accounts.dto.TransactionResponse;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transaction_id")
    private Long transactionId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "operation_type_id", nullable = false)
    private OperationType operationType;

    @Column(name = "amount", nullable = false)
    @NotNull(message = "Amount is required")
    private BigDecimal amount;

    @Column(name = "event_date", nullable = false)
    private LocalDateTime eventDate;

    public Transaction() {
    }

    public Transaction(Account account, OperationType operationType, BigDecimal amount, LocalDateTime eventDate) {
        this.account = account;
        this.operationType = operationType;
        this.amount = amount;
        this.eventDate = eventDate;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public Account getAccount() {
        return account;
    }

    public OperationType getOperationType() {
        return operationType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getEventDate() {
        return eventDate;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId=" + transactionId +
                ", account=" + account +
                ", operationType=" + operationType +
                ", amount=" + amount +
                ", eventDate=" + eventDate +
                '}';
    }

    public TransactionResponse toTransactionResponse(Transaction transaction) {
        return new TransactionResponse(transaction.getTransactionId(),
                transaction.getAccount().getAccountId(), transaction.getOperationType().getOperationTypeId(),
                transaction.getAmount()
             //   , transaction.getEventDate()
        );
    }
}


