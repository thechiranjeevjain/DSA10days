package org.chijai.concurrency;

import java.util.concurrent.Semaphore;

/** Prints {@code ABC} repeatedly in strict order using a semaphore ring. */
public final class ABCSemaphorePrinter {

    private final int repetitions;
    private final Semaphore aTurn = new Semaphore(1);
    private final Semaphore bTurn = new Semaphore(0);
    private final Semaphore cTurn = new Semaphore(0);

    public ABCSemaphorePrinter(int repetitions) {
        if (repetitions < 0) {
            throw new IllegalArgumentException("repetitions must not be negative");
        }
        this.repetitions = repetitions;
    }

    public void printA(Runnable printA) throws InterruptedException {
        printRepeatedly(aTurn, bTurn, printA);
    }

    public void printB(Runnable printB) throws InterruptedException {
        printRepeatedly(bTurn, cTurn, printB);
    }

    public void printC(Runnable printC) throws InterruptedException {
        printRepeatedly(cTurn, aTurn, printC);
    }

    private void printRepeatedly(Semaphore ownTurn, Semaphore nextTurn, Runnable print)
            throws InterruptedException {
        for (int repetition = 0; repetition < repetitions; repetition++) {
            ownTurn.acquire();
            print.run();
            nextTurn.release();
        }
    }
}
