package com.bank.transaction;

import com.bank.model.Account;

public class FundTransfer extends Transaction {

    private final Account fromAccount;
    private final Account toAccount;

    public FundTransfer(String transactionId, Account fromAccount, Account toAccount, double amount) {
        super(transactionId, amount);
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
    }

    @Override
    public boolean isValid() {
        return fromAccount != null && toAccount != null && fromAccount != toAccount;
    }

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
