package org.chijai.concurrency;

import java.util.concurrent.Semaphore;

/** Prints {@code ping pong} in strict alternation using two semaphores. */
public final class PingPongSemaphore {

    private final int repetitions;
    private final Semaphore pingTurn = new Semaphore(1);
    private final Semaphore pongTurn = new Semaphore(0);

    public PingPongSemaphore(int repetitions) {
        if (repetitions < 0) {
            throw new IllegalArgumentException("repetitions must not be negative");
        }
        this.repetitions = repetitions;
    }

    public void ping(Runnable printPing) throws InterruptedException {
        for (int repetition = 0; repetition < repetitions; repetition++) {
            pingTurn.acquire();
            printPing.run();
            pongTurn.release();
        }
    }

    public void pong(Runnable printPong) throws InterruptedException {
        for (int repetition = 0; repetition < repetitions; repetition++) {
            pongTurn.acquire();
            printPong.run();
            pingTurn.release();
        }
    }
}
