package com.bank.transaction;

/**
 * Abstraction: every transaction type extends this class.
 * Common data (id, amount) lives here once.
 * Each child class only writes its own rules (isValid) and its own work (process).
 */
public abstract class Transaction {

    private final String transactionId;
    private final double amount;

    protected Transaction(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public double getAmount() {
        return amount;
    }

    /** Type-specific rules, e.g. "cannot transfer to the same account". */
    public abstract boolean isValid();

    /** Does the actual work and returns a short message. */
    public abstract String process();
}
