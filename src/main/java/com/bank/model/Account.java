package com.bank.model;

/**
 * Bank account.
 * Encapsulation: balance is private and can only change through deposit() and withdraw().
 * The methods are synchronized so two threads cannot change the balance at the same time.
 */
public class Account {

    private final String accountId;
    private double balance;

    public Account(String accountId, double balance) {
        this.accountId = accountId;
        this.balance = balance;
    }

    public synchronized void deposit(double amount) {
        balance = balance + amount;
    }

    /** Returns false if there is not enough money. */
    public synchronized boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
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
