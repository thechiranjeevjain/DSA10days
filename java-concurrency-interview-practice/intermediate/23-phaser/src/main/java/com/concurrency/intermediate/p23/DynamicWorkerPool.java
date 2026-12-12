package com.concurrency.intermediate.p23;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Phaser;

/**
 * Problem 23 – Phaser: Dynamic Worker Pool
 *
 * Workers can join and leave between phases. The Phaser terminates automatically
 * after `phases` rounds by overriding onAdvance().
 */
public class DynamicWorkerPool {

    private final int phases;
    private final List<Thread> workers = new ArrayList<>();

    /**
     * Phaser that auto-terminates after `phases` rounds.
     * Override onAdvance() to return true when phase >= phases - 1.
     */
    private final Phaser phaser;

    public DynamicWorkerPool(int initialWorkers, int phases) {
        this.phases = phases;
        // TODO: create Phaser(initialWorkers) with onAdvance override
        //       that returns true when phase >= phases - 1 || registeredParties == 0
        this.phaser = new Phaser(initialWorkers) {
            @Override
            protected boolean onAdvance(int phase, int registeredParties) {
                return phase >= phases - 1 || registeredParties == 0;
            }
        };
    }

    /**
     * Starts initialWorkers threads. Each runs phaseWork then calls
     * arriveAndAwaitAdvance() for `phases` rounds, then exits.
     */
    public synchronized void start(Runnable phaseWork) {
        if (!workers.isEmpty()) return;
        int initialWorkers = phaser.getRegisteredParties();
        for (int i = 0; i < initialWorkers; i++) startRegisteredWorker(phaseWork, "phaser-worker-" + i);
    }

    /**
     * Registers a new worker dynamically and starts it.
     * The new thread calls phaser.register() before beginning.
     * It participates starting from the current phase.
     *
     * @param phaseWork work to do each phase
     */
    public synchronized void addWorker(Runnable phaseWork) {
        if (phaser.isTerminated()) return;
        phaser.register();
        startRegisteredWorker(phaseWork, "phaser-worker-dynamic-" + workers.size());
    }

    /**
     * Blocks the calling thread until the phaser terminates.
     */
    public void awaitCompletion() throws InterruptedException {
        // TODO: phaser.awaitAdvance(phaser.getPhase()) until isTerminated()
        //       OR: join all worker threads
        for (Thread t : workers) t.join();
    }

    /** Returns the number of phases the phaser has advanced through. */
    public int getCompletedPhases() {
        // After termination, getPhase() returns a negative number whose absolute value
        // is the phase at which termination occurred. Use Math.abs.
        return phaser.getPhase() & Integer.MAX_VALUE;
    }

    public boolean isTerminated() {
        return phaser.isTerminated();
    }

    private void startRegisteredWorker(Runnable phaseWork, String name) {
        Thread worker = new Thread(() -> {
            while (!phaser.isTerminated()) {
                phaseWork.run();
                phaser.arriveAndAwaitAdvance();
            }
        }, name);
        workers.add(worker);
        worker.start();
    }
}
