package com.concurrency.intermediate.p17;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

/**
 * Problem 17 – CyclicBarrier: Parallel Matrix Multiplier
 *
 * Multiplies two n×n integer matrices using n*n worker threads.
 * Each thread computes exactly one cell of the result matrix.
 * A CyclicBarrier synchronises all workers: the caller blocks until
 * every cell has been computed.
 */
public class ParallelMatrixMultiplier {

    /**
     * Multiplies matrix a by matrix b and returns the result.
     * Both matrices must be square and the same size.
     *
     * Uses one thread per result cell. A CyclicBarrier ensures all
     * cells are computed before the result is returned.
     *
     * @param a n×n matrix
     * @param b n×n matrix
     * @return  n×n result matrix (a × b)
     */
    public int[][] multiply(int[][] a, int[][] b) throws InterruptedException, BrokenBarrierException {
        // TODO:
        //  1. Validate that a and b are square and same size
        //  2. Create result[n][n]
        //  3. Create a CyclicBarrier(n*n) — barrier action can be a no-op
        //  4. Launch n*n threads; thread (i,j) computes result[i][j]
        //  5. await() the barrier (or join all threads) and return result
        validate(a, b);
        int n = a.length;
        if (n == 0) return new int[0][0];
        int[][] result = new int[n][n];
        CyclicBarrier barrier = new CyclicBarrier(n * n);
        Thread[] workers = new Thread[n * n];
        int worker = 0;
        for (int row = 0; row < n; row++) {
            for (int column = 0; column < n; column++) {
                int r = row, c = column;
                workers[worker] = new Thread(() -> {
                    int value = 0;
                    for (int k = 0; k < n; k++) value += a[r][k] * b[k][c];
                    result[r][c] = value;
                    try {
                        barrier.await();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    } catch (BrokenBarrierException ignored) {
                    }
                });
                workers[worker++].start();
            }
        }
        for (Thread thread : workers) thread.join();
        if (barrier.isBroken()) throw new BrokenBarrierException();
        return result;
    }

    private static void validate(int[][] a, int[][] b) {
        if (a == null || b == null || a.length != b.length) throw new IllegalArgumentException();
        int n = a.length;
        for (int[] row : a) if (row == null || row.length != n) throw new IllegalArgumentException();
        for (int[] row : b) if (row == null || row.length != n) throw new IllegalArgumentException();
    }
}
