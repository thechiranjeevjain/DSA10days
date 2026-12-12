package com.concurrency.intermediate.p20;

import java.util.Arrays;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;

/**
 * Problem 20 – ForkJoinPool: Parallel Merge Sort
 *
 * Sorts an int[] in-place using parallel divide-and-conquer.
 * Extend RecursiveAction (no return value) for the inner task.
 */
public class ParallelMergeSort {

    private static final int THRESHOLD = 2000;

    /**
     * Entry point: sorts the array in-place using a ForkJoinPool.
     */
    public void sort(int[] array) {
        // TODO: ForkJoinPool pool = new ForkJoinPool();
        //       pool.invoke(new SortTask(array, 0, array.length))
        ForkJoinPool.commonPool().invoke(new SortTask(array, 0, array.length));
    }

    // ── Inner RecursiveAction ────────────────────────────────────────────────

    static class SortTask extends RecursiveAction {

        private final int[] array;
        private final int from; // inclusive
        private final int to;   // exclusive

        SortTask(int[] array, int from, int to) {
            this.array = array;
            this.from  = from;
            this.to    = to;
        }

        @Override
        protected void compute() {
            // TODO:
            //  if (to - from <= THRESHOLD) → Arrays.sort(array, from, to)
            //  else:
            //    int mid = (from + to) / 2
            //    SortTask left  = new SortTask(array, from, mid)
            //    SortTask right = new SortTask(array, mid, to)
            //    left.fork()
            //    right.compute()
            //    left.join()
            //    merge(array, from, mid, to)
            if (to - from <= THRESHOLD) {
                Arrays.sort(array, from, to);
                return;
            }
            int mid = (from + to) >>> 1;
            invokeAll(new SortTask(array, from, mid), new SortTask(array, mid, to));
            merge(array, from, mid, to);
        }

        /**
         * Merges two sorted subarrays [from, mid) and [mid, to) in-place.
         * Uses a temporary array for the merge buffer.
         */
        static void merge(int[] array, int from, int mid, int to) {
            // TODO: standard merge algorithm using a temp[] buffer
            int[] temp = new int[to - from];
            int left = from, right = mid, out = 0;
            while (left < mid && right < to) {
                temp[out++] = array[left] <= array[right] ? array[left++] : array[right++];
            }
            while (left < mid) temp[out++] = array[left++];
            while (right < to) temp[out++] = array[right++];
            System.arraycopy(temp, 0, array, from, temp.length);
        }
    }
}
