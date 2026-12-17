package com.example.banking;

import java.math.BigDecimal;
import java.util.Objects;

public class BankAccount {
    private final String accountHolder;
    private BigDecimal balance = BigDecimal.ZERO;

    public BankAccount(String accountHolder) {
        this.accountHolder = Objects.requireNonNull(accountHolder, "Account holder is required");
        if (accountHolder.isBlank()) {
            throw new IllegalArgumentException("Account holder cannot be blank");
        }
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void deposit(BigDecimal amount) {
        validateAmount(amount);
        balance = balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        validateAmount(amount);
        if (amount.compareTo(balance) > 0) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        balance = balance.subtract(amount);
    }

    private void validateAmount(BigDecimal amount) {
        Objects.requireNonNull(amount, "Amount is required");
        if (amount.signum() < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }
    }
}
