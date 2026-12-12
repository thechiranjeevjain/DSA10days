package com.concurrency.beginner.p08;

import java.util.concurrent.atomic.AtomicLong;

/**
 * Problem 08 – Thread Interruption: Interruptible Worker
 *
 * A counting worker that can be cancelled cooperatively via interruption.
 */
public class InterruptibleWorker {

    private final AtomicLong count = new AtomicLong(0);
    private volatile boolean interrupted = false;
    private Thread workerThread;

    /**
     * Starts a thread that counts in a tight loop for up to durationMs milliseconds.
     * The loop must check the interrupt flag on every iteration.
     *
     * @param durationMs natural deadline; the thread stops on its own after this time
     */
    public synchronized void startCounting(long durationMs) {
        if (workerThread != null && workerThread.isAlive()) {
            throw new IllegalStateException("Worker is already running");
        }
        interrupted = false;
        workerThread = new Thread(() -> {
            long deadline = System.nanoTime()
                    + java.util.concurrent.TimeUnit.MILLISECONDS.toNanos(durationMs);
            while (System.nanoTime() < deadline) {
                if (Thread.currentThread().isInterrupted()) {
                    interrupted = true;
                    return;
                }
                count.incrementAndGet();
            }
        }, "interruptible-counter");
        workerThread.start();
    }

    /**
     * Interrupts the worker thread immediately.
     * After calling this, the worker should exit its loop promptly.
     */
    public void cancel() throws InterruptedException {
        Thread current = workerThread;
        if (current != null) {
            current.interrupt();
            current.join();
        }
    }

    /** Returns the number of loop iterations completed before stopping. */
    public long getCount() {
        return count.get();
    }

    /**
     * Returns true if the thread was stopped due to interruption
     * (either via isInterrupted() flag check or caught InterruptedException).
     */
    public boolean wasInterrupted() {
        return interrupted;
    }
}
