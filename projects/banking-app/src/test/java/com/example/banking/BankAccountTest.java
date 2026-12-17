package com.example.banking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class BankAccountTest {
    @Test
    void createsAccountWithZeroBalance() {
        BankAccount account = new BankAccount("Alex");
        assertEquals("Alex", account.getAccountHolder());
        assertEquals(0, account.getBalance().compareTo(BigDecimal.ZERO));
    }

    @Test
    void depositsAndWithdrawsExactAmounts() {
        BankAccount account = new BankAccount("Alex");
        account.deposit(new BigDecimal("10.10"));
        account.deposit(new BigDecimal("0.20"));
        account.withdraw(new BigDecimal("0.30"));
        assertEquals(0, account.getBalance().compareTo(new BigDecimal("10.00")));
        account.withdraw(new BigDecimal("10.00"));
        assertEquals(0, account.getBalance().compareTo(BigDecimal.ZERO));
    }

    @Test
    void rejectsInsufficientFundsWithoutChangingBalance() {
        BankAccount account = new BankAccount("Alex");
        account.deposit(new BigDecimal("10.00"));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(new BigDecimal("10.01")));
        assertEquals(0, account.getBalance().compareTo(new BigDecimal("10.00")));
    }

    @Test
    void rejectsNegativeAmountsWithoutChangingBalance() {
        BankAccount account = new BankAccount("Alex");
        account.deposit(new BigDecimal("10.00"));
        assertThrows(IllegalArgumentException.class, () -> account.deposit(new BigDecimal("-1")));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(new BigDecimal("-1")));
        assertEquals(0, account.getBalance().compareTo(new BigDecimal("10.00")));
    }

    @Test
    void rejectsMissingAmountsAndInvalidAccountHolders() {
        BankAccount account = new BankAccount("Alex");
        assertThrows(NullPointerException.class, () -> account.deposit(null));
        assertThrows(NullPointerException.class, () -> account.withdraw(null));
        assertThrows(NullPointerException.class, () -> new BankAccount(null));
        assertThrows(IllegalArgumentException.class, () -> new BankAccount(" "));
    }
}
