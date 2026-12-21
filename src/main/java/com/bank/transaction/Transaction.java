package com.bank.transaction;

/**
 * Parent of every transaction type (FundTransfer, BillPayment, CashWithdrawal).
 *
 * CONCEPT: Abstraction (abstract class)
 *  - It keeps the data that ALL transactions share (id and amount) in one place.
 *  - It says WHAT every transaction must do (isValid, process),
 *    but each child class decides HOW.
 *  - Other modules (validator, processor) only use this type,
 *    so they never need to know the child classes.
 */
public abstract class Transaction {

    // CONCEPT: Encapsulation -> fields are private and final (cannot be changed from outside)
    private final String transactionId;
    private final double amount;

    // protected: only child classes can call this constructor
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

    // ABSTRACT METHOD 1: each type writes its own rule, e.g. "cannot transfer to the same account"
    public abstract boolean isValid();

    // ABSTRACT METHOD 2: each type does its own work and returns a short message
    public abstract String process();
}
