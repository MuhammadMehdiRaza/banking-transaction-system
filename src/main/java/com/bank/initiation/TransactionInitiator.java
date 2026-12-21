package com.bank.initiation;

import com.bank.transaction.Transaction;

import java.util.ArrayList;
import java.util.List;

/**
 * MODULE 1 - INITIATION: collects the transactions that customers start.
 *
 * CONCEPT: High cohesion -> this class does only one job (collect transactions).
 * CONCEPT: Low coupling  -> it accepts the parent type "Transaction",
 *                           so adding a new transaction type needs no change here.
 */
public class TransactionInitiator {

    private final List<Transaction> pending = new ArrayList<>();

    // Any type (FundTransfer, BillPayment, CashWithdrawal) can be added here
    public void initiate(Transaction transaction) {
        pending.add(transaction);
        System.out.println("Initiated " + transaction.getTransactionId());
    }

    // Returns a COPY, so outside code cannot change our private list (encapsulation)
    public List<Transaction> getPendingTransactions() {
        return new ArrayList<>(pending);
    }
}
