package com.concurrency.beginner.p15;

import java.util.function.IntConsumer;
import java.util.function.IntPredicate;

/**
 * Problem 15 – FizzBuzz with Four Threads
 *
 * Four threads run fizz(), buzz(), fizzbuzz(), and number() concurrently.
 * They must collectively produce the correct FizzBuzz sequence for 1..n
 * by coordinating access to a shared counter.
 *
 * Use synchronized + wait()/notifyAll() (or Semaphores) to coordinate.
 */
public class FizzBuzzPrinter {

    private final int n;
    private int current = 1;  // shared counter — the number to process next

    public FizzBuzzPrinter(int n) {
        this.n = n;
    }

    /**
     * Runs on the "fizz" thread.
     * Calls printFizz.run() for every multiple of 3 (but NOT 15) in 1..n.
     */
    public void fizz(Runnable printFizz) throws InterruptedException {
        runWhen(value -> value % 3 == 0 && value % 5 != 0,
                ignored -> printFizz.run());
    }

    /**
     * Runs on the "buzz" thread.
     * Calls printBuzz.run() for every multiple of 5 (but NOT 15) in 1..n.
     */
    public void buzz(Runnable printBuzz) throws InterruptedException {
        runWhen(value -> value % 5 == 0 && value % 3 != 0,
                ignored -> printBuzz.run());
    }

    /**
     * Runs on the "fizzbuzz" thread.
     * Calls printFizzBuzz.run() for every multiple of 15 in 1..n.
     */
    public void fizzbuzz(Runnable printFizzBuzz) throws InterruptedException {
        runWhen(value -> value % 15 == 0,
                ignored -> printFizzBuzz.run());
    }

    /**
     * Runs on the "number" thread.
     * Calls printNumber.accept(i) for every number in 1..n NOT divisible by 3 or 5.
     */
    public void number(IntConsumer printNumber) throws InterruptedException {
        runWhen(value -> value % 3 != 0 && value % 5 != 0, printNumber);
    }

    private synchronized void runWhen(IntPredicate ownsValue, IntConsumer output)
            throws InterruptedException {
        while (current <= n) {
            while (current <= n && !ownsValue.test(current)) {
                wait();
            }
            if (current > n) {
                notifyAll();
                return;
            }
            output.accept(current);
            current++;
            notifyAll();
        }
        notifyAll();
    }
}
