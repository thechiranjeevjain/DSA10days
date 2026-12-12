package com.concurrency.advanced.p32;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Problem 32 – Work-Stealing Deque: Scheduler
 *
 * Each worker thread owns one WorkStealingDeque.
 * Workers first pop from their own deque (locality); if empty they steal
 * from a random other worker's deque.
 *
 * submit() distributes tasks to the least-loaded worker's deque.
 */
public class WorkStealingScheduler {

    private final int numWorkers;
    private final WorkStealingDeque<Runnable>[] deques;
    private final Thread[] workers;

    private volatile boolean running = false;

    private final AtomicLong completedCount = new AtomicLong(0);
    private final AtomicLong stolenCount    = new AtomicLong(0);

    @SuppressWarnings("unchecked")
    public WorkStealingScheduler(int numWorkers) {
        if (numWorkers <= 0) throw new IllegalArgumentException("numWorkers must be positive");
        this.numWorkers = numWorkers;
        this.deques  = new WorkStealingDeque[numWorkers];
        this.workers = new Thread[numWorkers];
        for (int i = 0; i < numWorkers; i++) {
            deques[i] = new WorkStealingDeque<>();
        }
    }

    /**
     * Starts all worker threads.
     *
     * Each worker thread (index i) loops:
     *   1. task = deques[i].pop()        → own deque (LIFO)
     *   2. if task == null:
     *        pick a random victim j ≠ i
     *        task = deques[j].steal()    → steal from victim (FIFO)
     *        if task != null: stolenCount++
     *   3. if task != null: task.run(); completedCount++
     *   4. else: Thread.yield()
     *   5. loop while running || any deque is non-empty
     */
    public synchronized void start() {
        if (running) return;
        running = true;
        for (int i = 0; i < numWorkers; i++) {
            final int workerIndex = i;
            workers[i] = new Thread(() -> {
                while (running || hasQueuedTasks()) {
                    Runnable task = deques[workerIndex].pop();
                    if (task == null && numWorkers > 1) {
                        int offset = ThreadLocalRandom.current().nextInt(1, numWorkers);
                        int victim = (workerIndex + offset) % numWorkers;
                        task = deques[victim].steal();
                        if (task != null) stolenCount.incrementAndGet();
                    }
                    if (task != null) {
                        try { task.run(); }
                        finally { completedCount.incrementAndGet(); }
                    } else {
                        Thread.yield();
                    }
                }
            }, "work-stealing-" + i);
            workers[i].start();
        }
    }

    /**
     * Submits a task to the deque of the worker with the fewest tasks.
     * Thread-safe: may be called by any thread (including non-worker threads).
     */
    public void submit(Runnable task) {
        int selected = 0;
        int smallest = deques[0].size();
        for (int i = 1; i < numWorkers; i++) {
            int size = deques[i].size();
            if (size < smallest) { selected = i; smallest = size; }
        }
        deques[selected].push(task);
    }

    /**
     * Signals workers to finish, waits until all deques are drained and all
     * worker threads terminate.
     */
    public void shutdown() throws InterruptedException {
        running = false;
        for (Thread worker : workers) if (worker != null) worker.join();
    }

    /** Total tasks completed across all worker threads (own + stolen). */
    public long getCompletedCount() {
        return completedCount.get();
    }

    /**
     * Tasks that were completed via stealing (not by the deque's own worker).
     */
    public long getStolenCount() {
        return stolenCount.get();
    }

    private boolean hasQueuedTasks() {
        for (WorkStealingDeque<Runnable> deque : deques) if (!deque.isEmpty()) return true;
        return false;
    }
}
