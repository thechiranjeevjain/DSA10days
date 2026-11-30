package org.chijai.day9.dp.session2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalLong;

public final class SubsetVariations {
    private SubsetVariations() {}

    public static boolean reachesExactly(List<Integer> weights, int target) {
        return SubsetCapacity.maxSubsetSum(weights, target) == target;
    }

    /** Existing small-capacity equal partition implementation. */
    public static boolean equalPartition(int[] values) {
        return PartitionEqualSubsetSum.canPartition(values);
    }

    public static int minimumPartitionDifference(List<Integer> weights) {
        // This exercise caps total at Integer.MAX_VALUE.
        int total = weights.stream().reduce(0, Math::addExact);
        int smaller = SubsetCapacity.maxSubsetSum(weights, total / 2);
        return total - 2 * smaller;
    }

    /** Up to 42 signed int items, including the empty subset. Return absolute distance. */
    public static long closestDistance(int[] values, int target) {
        int mid = values.length / 2;
        long[] right = SubsetCapacity.sums(values, mid, values.length);
        Arrays.sort(right);
        long best = Math.abs((long) target);
        for (long left : SubsetCapacity.sums(values, 0, mid)) {
            long remaining = (long) target - left;
            int after = SubsetCapacity.upperBound(right, remaining);
            if (after != right.length) {
                best = Math.min(best, right[after] - remaining);
            }
            if (after != 0) {
                best = Math.min(best, remaining - right[after - 1]);
            }
        }
        return best;
    }

    /** Positive inputs under the original bounds. Return one optimum, with a stable choice. */
    public static List<Integer> selectedIndices(List<Integer> weights, int capacity) {
        int[] values = SubsetCapacity.toArray(weights);
        int leftCount = values.length / 2;
        int rightCount = values.length - leftCount;
        long[] left = SubsetCapacity.sums(values, 0, leftCount);
        long[] right = SubsetCapacity.sums(values, leftCount, values.length);
        long mask = (1L << rightCount) - 1;
        for (int i = 0; i < right.length; i++) {
            right[i] = (right[i] << rightCount) | i;
        }
        Arrays.sort(right);
        long best = 0;
        int chosenLeft = 0;
        long chosenRight = 0;
        for (int i = 0; i < left.length; i++) {
            long remaining = (long) capacity - left[i];
            if (remaining < 0) {
                continue;
            }
            int end = SubsetCapacity.upperBound(right, (remaining << rightCount) | mask);
            long combined = left[i] + (right[end - 1] >>> rightCount);
            if (combined > best) {
                best = combined;
                chosenLeft = i;
                chosenRight = right[end - 1] & mask;
            }
        }
        List<Integer> selected = new ArrayList<>();
        for (int i = 0; i < leftCount; i++) {
            if ((chosenLeft & (1 << i)) != 0) {
                selected.add(i);
            }
        }
        for (int i = 0; i < rightCount; i++) {
            if ((chosenRight & (1L << i)) != 0) {
                selected.add(leftCount + i);
            }
        }
        return selected;
    }

    /** Empty Optional means there is no feasible choice of exactly k items. */
    public static OptionalLong exactlyK(int[] values, int capacity, int k) {
        if (k < 0 || k > values.length) {
            return OptionalLong.empty();
        }
        int mid = values.length / 2;
        long[] left = SubsetCapacity.sums(values, 0, mid);
        long[] right = SubsetCapacity.sums(values, mid, values.length);
        int[] sizes = new int[values.length - mid + 1];
        for (int mask = 0; mask < right.length; mask++) {
            sizes[Integer.bitCount(mask)]++;
        }
        long[][] groups = new long[sizes.length][];
        for (int i = 0; i < sizes.length; i++) {
            groups[i] = new long[sizes[i]];
        }
        Arrays.fill(sizes, 0);
        for (int mask = 0; mask < right.length; mask++) {
            int size = Integer.bitCount(mask);
            groups[size][sizes[size]++] = right[mask];
        }
        for (long[] group : groups) {
            Arrays.sort(group);
        }
        long best = Long.MIN_VALUE;
        for (int mask = 0; mask < left.length; mask++) {
            int need = k - Integer.bitCount(mask);
            if (need < 0 || need >= groups.length) {
                continue;
            }
            long[] group = groups[need];
            int end = SubsetCapacity.upperBound(group, (long) capacity - left[mask]);
            if (end != 0) {
                best = Math.max(best, left[mask] + group[end - 1]);
            }
        }
        return best == Long.MIN_VALUE ? OptionalLong.empty() : OptionalLong.of(best);
    }

    /** Count index subsets. Original n <= 42, so the answer fits a long. */
    public static long countSubsets(int[] values, int target, boolean exact) {
        int mid = values.length / 2;
        long[] right = SubsetCapacity.sums(values, mid, values.length);
        Arrays.sort(right);
        long count = 0;
        for (long left : SubsetCapacity.sums(values, 0, mid)) {
            long remaining = (long) target - left;
            int end = SubsetCapacity.upperBound(right, remaining);
            int start = exact ? SubsetCapacity.upperBound(right, remaining - 1) : 0;
            count += end - start;
        }
        return count;
    }

    public static int unlimitedMax(List<Integer> weights, int capacity) {
        int[] best = new int[capacity + 1];
        for (int weight : weights) {
            for (int c = weight; c <= capacity; c++) {
                best[c] = Math.max(best[c], weight + best[c - weight]);
            }
        }
        return best[capacity];
    }

    /** Distinct weight and profit. Moderate capacity, positive weights, empty selection allowed. */
    public static long maxProfit(int[] weights, int[] profits, int capacity) {
        long[] best = new long[capacity + 1];
        for (int i = 0; i < weights.length; i++) {
            for (int c = capacity; c >= weights[i]; c--) {
                best[c] = Math.max(best[c], (long) profits[i] + best[c - weights[i]]);
            }
        }
        return best[capacity];
    }
}
