package com.bank;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BankAccountTest {

    private BankAccount account;

    @BeforeEach
    void setUp() {
        account = new BankAccount("12345", "John Doe");
    }

    @Test
    void testDeposit() {
        account.deposit(500);
        assertEquals(500, account.getBalance());
    }

    @Test
    void testDepositNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> {
            account.deposit(-100);
        });
    }

    @Test
    void testWithdraw() {
        account.deposit(1000);
        account.withdraw(400);
        assertEquals(600, account.getBalance());
    }

    @Test
    void testWithdrawInsufficientBalance() {
        account.deposit(300);
        assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(500);
        });
    }

    @Test
    void testBalanceInquiry() {
        account.deposit(700);
        assertEquals(700, account.getBalance());
    }

    @Test
    void testTransactionHistory() {
        account.deposit(200);
        account.withdraw(100);

        assertEquals(3, account.getTransactionHistory().size());
        assertTrue(account.getTransactionHistory().get(1).contains("Deposited"));
        assertTrue(account.getTransactionHistory().get(2).contains("Withdrawn"));
    }
}
