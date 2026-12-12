package com.concurrency.beginner.p12;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * Problem 12 – ReadWriteLock: Thread-Safe Cache
 *
 * Use ReentrantReadWriteLock to allow concurrent reads but exclusive writes.
 * Do NOT use synchronized or ReentrantLock.
 */
public class ThreadSafeCache<K, V> {

    private final Map<K, V> store = new HashMap<>();
    private final ReentrantReadWriteLock rwLock = new ReentrantReadWriteLock();
    private final AtomicLong readCount  = new AtomicLong(0);
    private final AtomicLong writeCount = new AtomicLong(0);

    /**
     * Stores a key-value mapping.
     * Requires the write lock.
     */
    public void put(K key, V value) {
        rwLock.writeLock().lock();
        try {
            writeCount.incrementAndGet();
            store.put(key, value);
        } finally {
            rwLock.writeLock().unlock();
        }
    }

    /**
     * Returns the value for key, or null if absent.
     * Requires only the read lock.
     */
    public V get(K key) {
        rwLock.readLock().lock();
        try {
            readCount.incrementAndGet();
            return store.get(key);
        } finally {
            rwLock.readLock().unlock();
        }
    }

    /**
     * Removes the mapping for key.
     * Requires the write lock.
     */
    public void remove(K key) {
        rwLock.writeLock().lock();
        try {
            writeCount.incrementAndGet();
            store.remove(key);
        } finally {
            rwLock.writeLock().unlock();
        }
    }

    /**
     * Returns whether the cache contains the given key.
     * Requires only the read lock.
     */
    public boolean containsKey(K key) {
        rwLock.readLock().lock();
        try {
            readCount.incrementAndGet();
            return store.containsKey(key);
        } finally {
            rwLock.readLock().unlock();
        }
    }

    /**
     * Returns the number of entries in the cache.
     * Requires only the read lock.
     */
    public int size() {
        rwLock.readLock().lock();
        try {
            readCount.incrementAndGet();
            return store.size();
        } finally {
            rwLock.readLock().unlock();
        }
    }

    public long getReadCount()  { return readCount.get(); }
    public long getWriteCount() { return writeCount.get(); }
}
