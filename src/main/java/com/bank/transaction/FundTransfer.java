package com.bank.transaction;

import com.bank.model.Account;

/**
 * TRANSACTION TYPE 1: move money from one account to another.
 * CONCEPT: Inheritance -> it "extends Transaction" and only writes its own rule and work.
 */
public class FundTransfer extends Transaction {

    private final Account fromAccount;
    private final Account toAccount;

    public FundTransfer(String transactionId, Account fromAccount, Account toAccount, double amount) {
        super(transactionId, amount);   // id and amount are stored by the parent class
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
    }

    // OWN RULE: both accounts must exist and must be different
    @Override
    public boolean isValid() {
        return fromAccount != null && toAccount != null && fromAccount != toAccount;
    }

    // OWN WORK: take money from one account, then add it to the other
    @Override
    public String process() {
        if (!fromAccount.withdraw(getAmount())) {
            return "FAILED - insufficient balance in " + fromAccount.getAccountId();
        }
        toAccount.deposit(getAmount());
        return "Transferred " + getAmount() + " from " + fromAccount.getAccountId()
                + " to " + toAccount.getAccountId();
    }
}
