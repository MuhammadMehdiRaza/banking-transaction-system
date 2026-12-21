package com.bank.transaction;

import com.bank.model.Account;

/**
 * TRANSACTION TYPE 3: take cash out of an account (ATM / counter).
 * CONCEPT: Inheritance -> it "extends Transaction" and only writes its own rule and work.
 */
public class CashWithdrawal extends Transaction {

    // Named constant instead of a "magic number" in the code
    private static final double MAX_CASH_LIMIT = 50000;

    private final Account account;

    public CashWithdrawal(String transactionId, Account account, double amount) {
        super(transactionId, amount);
        this.account = account;
    }

    // OWN RULE: account must exist and amount cannot be above the cash limit
    @Override
    public boolean isValid() {
        return account != null && getAmount() <= MAX_CASH_LIMIT;
    }

    // OWN WORK: take the cash from the account
    @Override
    public String process() {
        if (!account.withdraw(getAmount())) {
            return "FAILED - insufficient balance in " + account.getAccountId();
        }
        return "Withdrew cash " + getAmount() + " from " + account.getAccountId();
    }
}
