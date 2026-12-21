package com.bank.processing;

import com.bank.transaction.Transaction;
import com.bank.validation.TransactionValidator;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * PROCESSING MODULE: processes many transactions at the same time
 * using a thread pool (ExecutorService) of 3 worker threads.
 */
public class TransactionProcessor {

    private final TransactionValidator validator;

    public TransactionProcessor(TransactionValidator validator) {
        this.validator = validator;
    }

    public void processAll(List<Transaction> transactions) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (Transaction transaction : transactions) {
            executor.submit(() -> {
                String thread = Thread.currentThread().getName();
                if (!validator.validate(transaction)) {
                    System.out.println(thread + " | " + transaction.getTransactionId() + " | REJECTED - invalid details");
                    return;
                }
                String message = transaction.process();
                System.out.println(thread + " | " + transaction.getTransactionId() + " | " + message);
            });
        }

        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);
    }
}
