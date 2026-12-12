package org.chijai.concurrency;

import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

/**
 * LeetCode 1226 - The Dining Philosophers.
 *
 * <p>At most four philosophers may compete for forks at once. With five forks,
 * that removes the circular-wait condition and therefore prevents deadlock.</p>
 */
public class DiningPhilosophers {

    private static final int PHILOSOPHER_COUNT = 5;

    private final Semaphore seats = new Semaphore(PHILOSOPHER_COUNT - 1, true);
    private final ReentrantLock[] forks = new ReentrantLock[PHILOSOPHER_COUNT];

    public DiningPhilosophers() {
        for (int fork = 0; fork < PHILOSOPHER_COUNT; fork++) {
            forks[fork] = new ReentrantLock(true);
        }
    }

    public void wantsToEat(
            int philosopher,
            Runnable pickLeftFork,
            Runnable pickRightFork,
            Runnable eat,
            Runnable putLeftFork,
            Runnable putRightFork) throws InterruptedException {

        int leftFork = philosopher;
        int rightFork = (philosopher + 1) % PHILOSOPHER_COUNT;

        seats.acquire();
        boolean leftLocked = false;
        boolean rightLocked = false;
        try {
            forks[leftFork].lockInterruptibly();
            leftLocked = true;
            forks[rightFork].lockInterruptibly();
            rightLocked = true;

            pickLeftFork.run();
            pickRightFork.run();
            eat.run();
            putLeftFork.run();
            putRightFork.run();
        } finally {
            if (rightLocked) {
                forks[rightFork].unlock();
            }
            if (leftLocked) {
                forks[leftFork].unlock();
            }
            seats.release();
        }
    }
}
