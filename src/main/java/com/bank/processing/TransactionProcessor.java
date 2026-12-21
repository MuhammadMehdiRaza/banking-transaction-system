package com.bank.processing;

import com.bank.transaction.Transaction;
import com.bank.validation.TransactionValidator;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * MODULE 3 - PROCESSING: processes many transactions at the same time.
 *
 * CONCEPT: Multithreading with a thread pool (ExecutorService)
 *  - A fixed pool of 3 worker threads is reused for all transactions.
 *  - We do NOT create a new Thread per transaction (too many threads = slow / crash).
 *
 * CONCEPT: Low coupling -> the validator is given through the constructor
 *                          (dependency injection), not created inside.
 */
public class TransactionProcessor {

    private final TransactionValidator validator;

    public TransactionProcessor(TransactionValidator validator) {
        this.validator = validator;
    }

    public void processAll(List<Transaction> transactions) throws InterruptedException {
        // THREAD POOL: 3 reusable worker threads
        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (Transaction transaction : transactions) {
            // Each transaction is sent to the pool as a task (lambda); a free thread runs it
            executor.submit(() -> {
                String thread = Thread.currentThread().getName();   // shows which worker did it
                // Step 1: validation module
                if (!validator.validate(transaction)) {
                    System.out.println(thread + " | " + transaction.getTransactionId() + " | REJECTED - invalid details");
                    return;
                }
                // Step 2: the real type does its own work (polymorphism)
                String message = transaction.process();
                System.out.println(thread + " | " + transaction.getTransactionId() + " | " + message);
            });
        }

        // Stop taking new tasks, then wait until all running tasks finish
        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);
    }
}
