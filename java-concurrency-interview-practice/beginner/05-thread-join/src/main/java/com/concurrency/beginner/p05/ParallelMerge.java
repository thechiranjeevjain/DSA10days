package com.concurrency.beginner.p05;

/**
 * Problem 05 - Thread Join
 *
 * Use Thread.join() to collect results from parallel computations.
 */
public class ParallelMerge {

    /**
     * Computes the sum of all elements in `array` by:
     *  - Splitting the array in half
     *  - Summing each half on a separate thread
     *  - Joining both threads
     *  - Returning the combined total
     *
     * For arrays of length 0 or 1, handle the edge case directly.
     *
     * @param array the input array (non-null)
     * @return the total sum of all elements
     */
    public long sumArray(int[] array) throws InterruptedException {
        if (array.length == 0) {
            return 0L;
        }
        if (array.length == 1) {
            return array[0];
        }

        int middle = array.length / 2;
        long[] partialSums = new long[2];
        Thread left = new Thread(() -> partialSums[0] = sumRange(array, 0, middle));
        Thread right = new Thread(() -> partialSums[1] = sumRange(array, middle, array.length));
        left.start();
        right.start();
        left.join();
        right.join();
        return partialSums[0] + partialSums[1];
    }

    /**
     * Finds the maximum element in `array` by:
     *  - Splitting the array in half
     *  - Finding the max of each half on a separate thread
     *  - Joining both threads
     *  - Returning the overall max
     *
     * @param array non-null, non-empty array
     * @return the maximum value in the array
     */
    public int findMax(int[] array) throws InterruptedException {
        if (array.length == 0) {
            throw new IllegalArgumentException("array must not be empty");
        }
        if (array.length == 1) {
            return array[0];
        }

        int middle = array.length / 2;
        int[] partialMaxima = new int[2];
        Thread left = new Thread(() -> partialMaxima[0] = maxRange(array, 0, middle));
        Thread right = new Thread(() -> partialMaxima[1] = maxRange(array, middle, array.length));
        left.start();
        right.start();
        left.join();
        right.join();
        return Math.max(partialMaxima[0], partialMaxima[1]);
    }

    /**
     * Runs `task` on a new thread and waits up to `timeoutMillis` for it to complete.
     *
     * @param task          the task to run
     * @param timeoutMillis maximum wait time in milliseconds
     * @return true if the task completed within the timeout; false if it timed out
     */
    public boolean runWithTimeout(Runnable task, long timeoutMillis) throws InterruptedException {
        Thread worker = new Thread(task);
        worker.start();
        worker.join(timeoutMillis);
        boolean completed = !worker.isAlive();
        if (!completed) {
            worker.interrupt();
        }
        return completed;
    }

    private static long sumRange(int[] array, int fromInclusive, int toExclusive) {
        long sum = 0L;
        for (int index = fromInclusive; index < toExclusive; index++) {
            sum += array[index];
        }
        return sum;
    }

    private static int maxRange(int[] array, int fromInclusive, int toExclusive) {
        int maximum = array[fromInclusive];
        for (int index = fromInclusive + 1; index < toExclusive; index++) {
            maximum = Math.max(maximum, array[index]);
        }
        return maximum;
    }
}
