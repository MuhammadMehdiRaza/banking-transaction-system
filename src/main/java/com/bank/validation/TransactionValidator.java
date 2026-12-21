package com.bank.validation;

import com.bank.transaction.Transaction;

/**
 * VALIDATION MODULE: common rules for every transaction,
 * then the transaction's own rules (isValid).
 */
public class TransactionValidator {

    public boolean validate(Transaction transaction) {
        if (transaction == null) {
            return false;
        }
        if (transaction.getAmount() <= 0) {
            return false;
        }
        return transaction.isValid();
    }
}
