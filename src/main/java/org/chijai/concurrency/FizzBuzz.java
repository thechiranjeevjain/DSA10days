package org.chijai.concurrency;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.IntConsumer;
import java.util.function.IntPredicate;

/** LeetCode 1195 - Fizz Buzz Multithreaded. */
public class FizzBuzz {

    private final int n;
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition valueChanged = lock.newCondition();
    private int current = 1;

    public FizzBuzz(int n) {
        this.n = n;
    }

    public void fizz(Runnable printFizz) throws InterruptedException {
        runWhen(value -> value % 3 == 0 && value % 5 != 0,
                ignored -> printFizz.run());
    }

    public void buzz(Runnable printBuzz) throws InterruptedException {
        runWhen(value -> value % 3 != 0 && value % 5 == 0,
                ignored -> printBuzz.run());
    }

    public void fizzbuzz(Runnable printFizzBuzz) throws InterruptedException {
        runWhen(value -> value % 15 == 0,
                ignored -> printFizzBuzz.run());
    }

    public void number(IntConsumer printNumber) throws InterruptedException {
        runWhen(value -> value % 3 != 0 && value % 5 != 0, printNumber);
    }

    private void runWhen(IntPredicate ownsValue, IntConsumer output)
            throws InterruptedException {

        while (true) {
            lock.lockInterruptibly();
            try {
                while (current <= n && !ownsValue.test(current)) {
                    valueChanged.await();
                }

                if (current > n) {
                    valueChanged.signalAll();
                    return;
                }

                output.accept(current);
                current++;
                valueChanged.signalAll();
            } finally {
                lock.unlock();
            }
        }
    }
}
