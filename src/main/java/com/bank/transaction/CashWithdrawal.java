package com.bank.transaction;

import com.bank.model.Account;

public class CashWithdrawal extends Transaction {

    private static final double MAX_CASH_LIMIT = 50000;

    private final Account account;

    public CashWithdrawal(String transactionId, Account account, double amount) {
        super(transactionId, amount);
        this.account = account;
    }

    @Override
    public boolean isValid() {
        return account != null && getAmount() <= MAX_CASH_LIMIT;
    }

    @Override
    public String process() {
        if (!account.withdraw(getAmount())) {
            return "FAILED - insufficient balance in " + account.getAccountId();
        }
        return "Withdrew cash " + getAmount() + " from " + account.getAccountId();
    }
}
