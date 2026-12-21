package com.bank.transaction;

import com.bank.model.Account;

public class BillPayment extends Transaction {

    private final Account account;
    private final String billName;

    public BillPayment(String transactionId, Account account, String billName, double amount) {
        super(transactionId, amount);
        this.account = account;
        this.billName = billName;
    }

    @Override
    public boolean isValid() {
        return account != null && billName != null && !billName.isEmpty();
    }

    @Override
    public String process() {
        if (!account.withdraw(getAmount())) {
            return "FAILED - insufficient balance in " + account.getAccountId();
        }
        return "Paid " + billName + " bill of " + getAmount() + " from " + account.getAccountId();
    }
}
