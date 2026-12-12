package org.chijai.concurrency;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.IntConsumer;

/**
 * Coordinates two threads so the integers 1..n are emitted in strict order.
 * One thread calls {@link #odd(IntConsumer)} and the other calls
 * {@link #even(IntConsumer)}.
 */
public final class OddEvenPrinter {

    private final int n;
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition turnChanged = lock.newCondition();
    private int next = 1;

    public OddEvenPrinter(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must not be negative");
        }
        this.n = n;
    }

    public void odd(IntConsumer printNumber) throws InterruptedException {
        printWhenParityMatches(1, printNumber);
    }

    public void even(IntConsumer printNumber) throws InterruptedException {
        printWhenParityMatches(0, printNumber);
    }

    private void printWhenParityMatches(int parity, IntConsumer printNumber)
            throws InterruptedException {
        lock.lockInterruptibly();
        try {
            while (next <= n) {
                while (next <= n && next % 2 != parity) {
                    turnChanged.await();
                }
                if (next > n) {
                    turnChanged.signalAll();
                    return;
                }
                printNumber.accept(next++);
                turnChanged.signalAll();
            }
            turnChanged.signalAll();
        } finally {
            lock.unlock();
        }
    }
}
