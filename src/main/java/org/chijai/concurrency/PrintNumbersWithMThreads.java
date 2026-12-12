package org.chijai.concurrency;

import java.util.concurrent.Semaphore;
import java.util.function.IntConsumer;

/**
 * Prints 1..n with {@code threadCount} workers in deterministic round-robin
 * order. Worker zero prints 1, worker one prints 2, and so on, wrapping after
 * the last worker.
 *
 * <p>Start exactly one thread for every worker id in the range
 * {@code 0..threadCount-1}. A ring of semaphores passes the turn between them;
 * no thread spins or depends on timing.</p>
 */
public final class PrintNumbersWithMThreads {

    private final int n;
    private final int threadCount;
    private final Semaphore[] turns;
    private int nextNumber = 1;

    public PrintNumbersWithMThreads(int n, int threadCount) {
        if (n < 0) {
            throw new IllegalArgumentException("n must not be negative");
        }
        if (threadCount <= 0) {
            throw new IllegalArgumentException("threadCount must be positive");
        }

        this.n = n;
        this.threadCount = threadCount;
        this.turns = new Semaphore[threadCount];
        for (int workerId = 0; workerId < threadCount; workerId++) {
            turns[workerId] = new Semaphore(workerId == 0 ? 1 : 0);
        }
    }

    /**
     * Runs one worker. The callback executes while this worker owns the turn.
     *
     * @param workerId worker position in {@code 0..threadCount-1}
     * @param printNumber callback receiving the next number
     */
    public void print(int workerId, IntConsumer printNumber) throws InterruptedException {
        if (workerId < 0 || workerId >= threadCount) {
            throw new IllegalArgumentException("workerId must be between 0 and "
                    + (threadCount - 1));
        }

        int followingWorker = (workerId + 1) % threadCount;
        while (true) {
            turns[workerId].acquire();

            if (nextNumber > n) {
                // Pass the termination token so every waiting worker can exit.
                turns[followingWorker].release();
                return;
            }

            printNumber.accept(nextNumber++);
            turns[followingWorker].release();
        }
    }
}
