package com.bank.transaction;

import com.bank.model.Account;

/**
 * TRANSACTION TYPE 2: pay a utility bill from an account.
 * CONCEPT: Inheritance -> it "extends Transaction" and only writes its own rule and work.
 */
public class BillPayment extends Transaction {

    private final Account account;
    private final String billName;

    public BillPayment(String transactionId, Account account, String billName, double amount) {
        super(transactionId, amount);
        this.account = account;
        this.billName = billName;
    }

    // OWN RULE: account must exist and the bill must have a name
    @Override
    public boolean isValid() {
        return account != null && billName != null && !billName.isEmpty();
    }

    // OWN WORK: take the bill amount from the account
    @Override
    public String process() {
        if (!account.withdraw(getAmount())) {
            return "FAILED - insufficient balance in " + account.getAccountId();
        }
        return "Paid " + billName + " bill of " + getAmount() + " from " + account.getAccountId();
    }
}
