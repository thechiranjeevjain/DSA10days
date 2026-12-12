package org.chijai.concurrency;

import java.util.concurrent.CountDownLatch;

/**
 * LeetCode 1114 - Print in Order.
 *
 * <p>Each latch represents a one-way phase transition. A latch also gives the
 * required happens-before relationship, so no polling or volatile flag is needed.</p>
 */
public class Foo {

    private final CountDownLatch firstFinished = new CountDownLatch(1);
    private final CountDownLatch secondFinished = new CountDownLatch(1);

    public Foo() {
    }

    public void first(Runnable printFirst) {
        printFirst.run();
        firstFinished.countDown();
    }

    public void second(Runnable printSecond) throws InterruptedException {
        firstFinished.await();
        printSecond.run();
        secondFinished.countDown();
    }

    public void third(Runnable printThird) throws InterruptedException {
        secondFinished.await();
        printThird.run();
    }
}
