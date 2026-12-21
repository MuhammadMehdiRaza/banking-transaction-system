package com.bank.initiation;

import com.bank.transaction.Transaction;

import java.util.ArrayList;
import java.util.List;

/**
 * INITIATION MODULE: collects the transactions that customers start.
 * It accepts any Transaction, so a new type needs no change here.
 */
public class TransactionInitiator {

    private final List<Transaction> pending = new ArrayList<>();

    public void initiate(Transaction transaction) {
        pending.add(transaction);
        System.out.println("Initiated " + transaction.getTransactionId());
    }

    public List<Transaction> getPendingTransactions() {
        return new ArrayList<>(pending);
    }
}
