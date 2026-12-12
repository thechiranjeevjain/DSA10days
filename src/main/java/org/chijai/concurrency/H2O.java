package org.chijai.concurrency;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Semaphore;

/**
 * LeetCode 1117 - Building H2O.
 *
 * <p>Two hydrogen permits and one oxygen permit admit exactly one molecule.
 * Threads retain their permits until all three atoms reach the barrier, which
 * prevents atoms from adjacent molecules from interleaving.</p>
 */
public class H2O {

    private final Semaphore hydrogenSlots = new Semaphore(2, true);
    private final Semaphore oxygenSlots = new Semaphore(1, true);
    private final CyclicBarrier moleculeComplete = new CyclicBarrier(3);

    public H2O() {
    }

    public void hydrogen(Runnable releaseHydrogen) throws InterruptedException {
        hydrogenSlots.acquire();
        try {
            releaseHydrogen.run();
            awaitMolecule();
        } finally {
            hydrogenSlots.release();
        }
    }

    public void oxygen(Runnable releaseOxygen) throws InterruptedException {
        oxygenSlots.acquire();
        try {
            releaseOxygen.run();
            awaitMolecule();
        } finally {
            oxygenSlots.release();
        }
    }

    private void awaitMolecule() throws InterruptedException {
        try {
            moleculeComplete.await();
        } catch (BrokenBarrierException exception) {
            throw new IllegalStateException("The molecule barrier was broken", exception);
        }
    }
}
