package com.concurrency.intermediate.p16;

import java.util.concurrent.Semaphore;

/**
 * Problem 16 – Semaphore: Token-Bucket Rate Limiter
 *
 * Limits callers to maxRequestsPerWindow requests per windowMs milliseconds.
 * A background daemon thread refills the semaphore at the end of each window.
 *
 * Implementation guide:
 *  - Semaphore starts at maxRequestsPerWindow (all permits available)
 *  - acquire() / tryAcquire() consume permits
 *  - Refill thread: every windowMs ms, release enough permits to restore to max
 *    i.e. release(maxRequestsPerWindow - availablePermits())
 */
public class RateLimiter {

    private final int maxRequestsPerWindow;
    private final long windowMs;
    private final Semaphore semaphore;
    private volatile boolean running = false;
    private Thread refillThread;

    public RateLimiter(int maxRequestsPerWindow, long windowMs) {
        if (maxRequestsPerWindow <= 0 || windowMs <= 0) throw new IllegalArgumentException();
        this.maxRequestsPerWindow = maxRequestsPerWindow;
        this.windowMs = windowMs;
        this.semaphore = new Semaphore(maxRequestsPerWindow, true);
    }

    /**
     * Starts the background daemon refill thread.
     * The thread wakes every windowMs ms and restores permits to maxRequestsPerWindow.
     */
    public synchronized void start() {
        // TODO: create a daemon thread that loops:
        //   sleep(windowMs)
        //   int used = maxRequestsPerWindow - semaphore.availablePermits()
        //   if (used > 0) semaphore.release(used)
        if (refillThread != null && refillThread.isAlive()) return;
        running = true;
        refillThread = new Thread(() -> {
            while (running) {
                try {
                    Thread.sleep(windowMs);
                } catch (InterruptedException e) {
                    if (!running) return;
                    continue;
                }
                int missing = maxRequestsPerWindow - semaphore.availablePermits();
                if (missing > 0) semaphore.release(missing);
            }
        }, "rate-limiter-refill");
        refillThread.setDaemon(true);
        refillThread.start();
    }

    /** Stops the background refill thread. */
    public void stop() throws InterruptedException {
        // TODO: set running = false, interrupt and join the refill thread
        Thread thread;
        synchronized (this) {
            running = false;
            thread = refillThread;
        }
        if (thread != null) {
            thread.interrupt();
            thread.join();
        }
    }

    /**
     * Attempts to acquire a permit without blocking.
     * @return true if a request is permitted right now; false if rate limit exceeded
     */
    public boolean tryAcquire() {
        // TODO: return semaphore.tryAcquire()
        return semaphore.tryAcquire();
    }

    /**
     * Acquires a permit, blocking until one is available.
     */
    public void acquire() throws InterruptedException {
        // TODO: semaphore.acquire()
        semaphore.acquire();
    }

    /** Returns how many permits are currently available. */
    public int availablePermits() {
        return semaphore.availablePermits();
    }
}
