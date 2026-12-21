package com.bank.validation;

import com.bank.transaction.Transaction;

/**
 * MODULE 2 - VALIDATION: decides if a transaction may be processed.
 *
 * CONCEPT: High cohesion -> only checking, no processing.
 * CONCEPT: Polymorphism  -> line "transaction.isValid()" runs the rule of the
 *                           real type (FundTransfer, BillPayment or CashWithdrawal).
 */
public class TransactionValidator {

    public boolean validate(Transaction transaction) {
        // Common rule 1: there must be a transaction
        if (transaction == null) {
            return false;
        }
        // Common rule 2: amount must be more than zero
        if (transaction.getAmount() <= 0) {
            return false;
        }
        // Type-specific rule (polymorphism)
        return transaction.isValid();
    }
}
