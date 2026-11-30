package org.chijai.day9.dp.session2;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Positive weights, each usable once. Both assessment wrappers share this solver. */
public final class SubsetCapacity {
    private SubsetCapacity() {}

    public static int weightCapacity(List<Integer> weights, int maxCapacity) {
        return maxSubsetSum(weights, maxCapacity);
    }

    public static int maximizeCPU(List<Integer> requirements, int processingCapacity) {
        return maxSubsetSum(requirements, processingCapacity);
    }

    public static int maxSubsetSum(List<Integer> weights, int capacity) {
        int[] values = toArray(weights);
        long[] left = sums(values, 0, values.length / 2);
        long[] right = sums(values, values.length / 2, values.length);
        Arrays.sort(left);
        Arrays.sort(right);
        int j = right.length - 1;
        long best = 0;
        for (long leftSum : left) {
            while (j >= 0 && leftSum + right[j] > capacity) {
                j--;
            }
            if (j < 0) {
                break;
            }
            best = Math.max(best, leftSum + right[j]);
            if (best == capacity) {
                break;
            }
        }
        return (int) best;
    }

    public static int viaBinarySearch(List<Integer> weights, int capacity) {
        int[] values = toArray(weights);
        long[] left = sums(values, 0, values.length / 2);
        long[] right = sums(values, values.length / 2, values.length);
        Arrays.sort(right);
        long best = 0;
        for (long sum : left) {
            int end = upperBound(right, (long) capacity - sum);
            if (end > 0) {
                best = Math.max(best, sum + right[end - 1]);
            }
        }
        return (int) best;
    }

    public static int bruteForce(List<Integer> weights, int capacity) {
        return pickOrSkip(toArray(weights), 0, capacity);
    }

    private static int pickOrSkip(int[] values, int i, int remaining) {
        if (i == values.length) {
            return 0;
        }
        int skip = pickOrSkip(values, i + 1, remaining);
        int value = values[i];
        if (value > remaining) {
            return skip;
        }
        int pick = value + pickOrSkip(values, i + 1, remaining - value);
        return Math.max(skip, pick);
    }

    /** Use only when capacity is small enough to allocate and iterate. */
    public static int denseDp(List<Integer> weights, int capacity) {
        int[] best = new int[capacity + 1];
        for (int weight : weights) {
            for (int c = capacity; c >= weight; c--) {
                best[c] = Math.max(best[c], weight + best[c - weight]);
            }
        }
        return best[capacity];
    }

    private record State(int index, int remaining) {}

    /** Teaching implementation for inputs with few reachable (index, remaining) states. */
    public static int memoized(List<Integer> weights, int capacity) {
        return memo(toArray(weights), 0, capacity, new HashMap<>());
    }

    private static int memo(int[] values, int i, int remaining, Map<State, Integer> known) {
        if (i == values.length || remaining == 0) {
            return 0;
        }
        State state = new State(i, remaining);
        Integer cached = known.get(state);
        if (cached != null) {
            return cached;
        }
        int best = memo(values, i + 1, remaining, known);
        int weight = values[i];
        if (weight <= remaining) {
            best = Math.max(best, weight + memo(values, i + 1, remaining - weight, known));
        }
        known.put(state, best);
        return best;
    }

    /** Use when reachable sums are sparse enough to retain. */
    public static int sparseDp(List<Integer> weights, int capacity) {
        Set<Integer> reachable = new HashSet<>();
        reachable.add(0);
        int best = 0;
        for (int weight : weights) {
            Set<Integer> additions = new HashSet<>();
            for (int old : reachable) {
                if (weight <= capacity - old) {
                    int sum = old + weight;
                    additions.add(sum);
                    best = Math.max(best, sum);
                }
            }
            if (best == capacity) {
                return best;
            }
            reachable.addAll(additions);
        }
        return best;
    }

    /** Use for small capacity only. Bit i means exact sum i is reachable. */
    public static int bitsetDp(List<Integer> weights, int capacity) {
        BigInteger mask = BigInteger.ONE.shiftLeft(capacity + 1).subtract(BigInteger.ONE);
        BigInteger reachable = BigInteger.ONE;
        for (int weight : weights) {
            if (weight <= capacity) {
                BigInteger withItem = reachable.shiftLeft(weight);
                reachable = reachable.or(withItem).and(mask);
            }
        }
        return reachable.bitLength() - 1;
    }

    static int[] toArray(List<Integer> values) {
        return values.stream().mapToInt(Integer::intValue).toArray();
    }

    static long[] sums(int[] values, int start, int end) {
        long[] result = new long[1 << (end - start)];
        int count = 1;
        for (int i = start; i < end; i++) {
            for (int j = 0; j < count; j++) {
                result[count + j] = result[j] + values[i];
            }
            count *= 2;
        }
        return result;
    }

    static int upperBound(long[] sorted, long target) {
        int left = 0;
        int right = sorted.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (sorted[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
