package com.customer.accounts.model;
import com.customer.accounts.dto.AccountResponse;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

@Entity
@Table(name = "accounts")
public class   Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accountId;

    @Column(name = "document_number", nullable = false, unique = true)
    @NotBlank(message = "Document number must not be blank or whitespace")
    @Size(min = 11, max = 11, message = "Document number must be exactly 11 digits")
    private String documentNumber;

    @Column(name = "balance", nullable = false)
    private BigDecimal balance;

    @Column (name = "credit_limit", nullable = false)
    private BigDecimal creditLimit;

    public Account() {
    }

    public Account(Long accountId, String documentNumber, BigDecimal balance, BigDecimal limit) {
        this.accountId = accountId;
        this.documentNumber = documentNumber;
        this.balance = balance;
        this.creditLimit = limit;
    }

    public Account(Long accountId, String documentNumber) {
        this.accountId = accountId;
        this.documentNumber = documentNumber;
    }

    public Account(String documentNumber) {
        this.documentNumber = documentNumber;
    }

    public Long getAccountId() {
        return accountId;
    }

    public String getDocumentNumber() {
        return documentNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public BigDecimal getCreditLimit() {
        return creditLimit;
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountId=" + accountId +
                ", documentNumber='" + documentNumber + '\'' +
                ", balance=" + balance +
                ", limit=" + creditLimit +
                '}';
    }

    public AccountResponse toAccountResponse(Account account) {
        return new AccountResponse(account.getAccountId(), account.getDocumentNumber(), account.getBalance(), account.getCreditLimit());
    }
}
