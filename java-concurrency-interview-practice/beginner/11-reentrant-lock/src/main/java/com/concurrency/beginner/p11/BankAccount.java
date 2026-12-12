package com.concurrency.beginner.p11;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Problem 11 – ReentrantLock: Thread-Safe Bank Account
 *
 * Use ReentrantLock (NOT synchronized) for all mutual exclusion.
 * The transfer() method must be deadlock-free under concurrent use.
 */
public class BankAccount {

    private static final AtomicLong ID_SEQ = new AtomicLong(0);

    public final long id;
    private double balance;
    private final ReentrantLock lock = new ReentrantLock();

    public BankAccount(double initialBalance) {
        this.id = ID_SEQ.incrementAndGet();
        this.balance = initialBalance;
    }

    /**
     * Deposits the given amount into this account.
     * @throws IllegalArgumentException if amount <= 0
     */
    public void deposit(double amount) {
        validateAmount(amount);
        lock.lock();
        try {
            balance += amount;
        } finally {
            lock.unlock();
        }
    }

    /**
     * Withdraws the given amount from this account.
     * @throws IllegalArgumentException if amount <= 0
     * @throws IllegalStateException    if balance < amount
     */
    public void withdraw(double amount) {
        validateAmount(amount);
        lock.lock();
        try {
            if (balance < amount) {
                throw new IllegalStateException("Insufficient funds");
            }
            balance -= amount;
        } finally {
            lock.unlock();
        }
    }

    /** Returns the current balance. */
    public double getBalance() {
        lock.lock();
        try {
            return balance;
        } finally {
            lock.unlock();
        }
    }

    /**
     * Transfers amount from this account to target atomically.
     * Must acquire both locks in a consistent order to prevent deadlock.
     * Strategy: always lock the account with the LOWER id first.
     *
     * @throws IllegalStateException if this account has insufficient funds
     */
    public void transfer(BankAccount target, double amount) {
        if (target == null) {
            throw new NullPointerException("target");
        }
        validateAmount(amount);
        if (target == this) {
            return;
        }

        BankAccount first = id < target.id ? this : target;
        BankAccount second = id < target.id ? target : this;
        first.lock.lock();
        second.lock.lock();
        try {
            if (balance < amount) {
                throw new IllegalStateException("Insufficient funds");
            }
            balance -= amount;
            target.balance += amount;
        } finally {
            second.lock.unlock();
            first.lock.unlock();
        }
    }

    private static void validateAmount(double amount) {
        if (!(amount > 0.0) || !Double.isFinite(amount)) {
            throw new IllegalArgumentException("amount must be finite and positive");
        }
    }

    // Package-private for testing lock-ordering
    ReentrantLock getLock() { return lock; }
}
