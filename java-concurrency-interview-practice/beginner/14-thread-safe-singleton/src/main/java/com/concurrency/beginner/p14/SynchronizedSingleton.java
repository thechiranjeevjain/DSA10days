package com.concurrency.beginner.p14;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Problem 14 – Thread-Safe Singleton: SynchronizedSingleton
 * Approach: synchronized getInstance
 *
 * TODO: Implement getInstance() using the synchronized getInstance approach.
 * The constructor must increment creationCount exactly once.
 */
public class SynchronizedSingleton {

    private static final AtomicInteger creationCount = new AtomicInteger(0);
    private final int id;

    private static SynchronizedSingleton instance;

    private SynchronizedSingleton() {
        id = creationCount.incrementAndGet();
    }

    /**
     * Returns the single instance of SynchronizedSingleton.
     * Must be thread-safe.
     */
    public static synchronized SynchronizedSingleton getInstance() {
        if (instance == null) {
            instance = new SynchronizedSingleton();
        }
        return instance;
    }

    /** Returns the unique ID assigned to this instance at construction. */
    public int getId() { return id; }

    /** Returns how many times the constructor has been called (must be 1). */
    public static int getCreationCount() { return creationCount.get(); }

    /** Resets state for testing purposes — DO NOT use in production code. */
    static synchronized void resetForTesting() {
        instance = null;
        creationCount.set(0);
    }
}
