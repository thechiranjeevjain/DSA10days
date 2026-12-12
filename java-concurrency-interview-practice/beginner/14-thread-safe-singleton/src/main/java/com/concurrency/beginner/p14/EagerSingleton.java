package com.concurrency.beginner.p14;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Problem 14 – Thread-Safe Singleton: EagerSingleton
 * Approach: eager initialisation
 *
 * TODO: Implement getInstance() using the eager initialisation approach.
 * The constructor must increment creationCount exactly once.
 */
public class EagerSingleton {

    private static final AtomicInteger creationCount = new AtomicInteger(0);
    private final int id;

    private static final EagerSingleton INSTANCE = new EagerSingleton();

    private EagerSingleton() {
        id = creationCount.incrementAndGet();
    }

    /**
     * Returns the single instance of EagerSingleton.
     * Must be thread-safe.
     */
    public static EagerSingleton getInstance() {
        return INSTANCE;
    }

    /** Returns the unique ID assigned to this instance at construction. */
    public int getId() { return id; }

    /** Returns how many times the constructor has been called (must be 1). */
    public static int getCreationCount() { return creationCount.get(); }

    /** Resets state for testing purposes — DO NOT use in production code. */
    static void resetForTesting() {
        // An eagerly initialized singleton cannot be safely reset.
    }
}
