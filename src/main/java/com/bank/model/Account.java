package com.bank.model;

/**
 * A bank account that many threads may use at the same time.
 *
 * CONCEPT: Encapsulation
 *  - balance is private, so no other class can write "account.balance = -500".
 *  - The ONLY way to change it is deposit() or withdraw(), which check the rules.
 *
 * CONCEPT: Thread safety (synchronized)
 *  - Two worker threads may use the same account at once (e.g. T1 and T3 both use ACC-2).
 *  - "synchronized" lets only ONE thread run these methods on an account at a time,
 *    so no update is lost (no race condition).
 */
public class Account {

    private final String accountId;
    private double balance;            // ENCAPSULATED: private, no setter

    public Account(String accountId, double balance) {
        this.accountId = accountId;
        this.balance = balance;
    }

    // synchronized: one thread at a time adds money
    public synchronized void deposit(double amount) {
        balance = balance + amount;
    }

    // synchronized: check + subtract happen together, so balance never goes below zero
    public synchronized boolean withdraw(double amount) {
        if (amount > balance) {
            return false;              // not enough money -> refuse
        }
        balance = balance - amount;
        return true;
    }

    public synchronized double getBalance() {
        return balance;
    }

    public String getAccountId() {
        return accountId;
    }
}
