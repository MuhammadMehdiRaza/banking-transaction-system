package com.bank;

import com.bank.initiation.TransactionInitiator;
import com.bank.model.Account;
import com.bank.processing.TransactionProcessor;
import com.bank.transaction.BillPayment;
import com.bank.transaction.CashWithdrawal;
import com.bank.transaction.FundTransfer;
import com.bank.validation.TransactionValidator;

/** Demo: connects the three modules and processes 3 transaction types concurrently. */
public class BankingApp {

    public static void main(String[] args) throws InterruptedException {
        Account ali = new Account("ACC-1", 50000);
        Account sara = new Account("ACC-2", 20000);

        // 1. Initiation
        TransactionInitiator initiator = new TransactionInitiator();
        initiator.initiate(new FundTransfer("T1", ali, sara, 5000));
        initiator.initiate(new BillPayment("T2", ali, "Electricity", 3000));
        initiator.initiate(new CashWithdrawal("T3", sara, 2000));
        initiator.initiate(new FundTransfer("T4", sara, ali, 1000));
        initiator.initiate(new BillPayment("T5", sara, "Internet", 2500));
        initiator.initiate(new CashWithdrawal("T6", ali, 60000));   // invalid: above cash limit
        initiator.initiate(new FundTransfer("T7", ali, ali, 500));  // invalid: same account

        // 2. Validation + 3. Processing (concurrent)
        TransactionProcessor processor = new TransactionProcessor(new TransactionValidator());
        processor.processAll(initiator.getPendingTransactions());

        System.out.println("Final balance ACC-1: " + ali.getBalance());
        System.out.println("Final balance ACC-2: " + sara.getBalance());
    }
}
