package com.example.banking;

import java.math.BigDecimal;

public class BankingApp {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Alex");
        account.deposit(new BigDecimal("100.00"));
        account.withdraw(new BigDecimal("25.50"));

        System.out.println("Account holder: " + account.getAccountHolder());
        System.out.println("Balance: " + account.getBalance());

        try {
            account.withdraw(new BigDecimal("100.00"));
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }
}
