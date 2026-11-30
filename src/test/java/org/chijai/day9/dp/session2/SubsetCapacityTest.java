package org.chijai.day9.dp.session2;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.OptionalLong;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class SubsetCapacityTest {
    @Test
    void bothOriginalContracts() {
        assertEquals(7, SubsetCapacity.weightCapacity(List.of(7, 1, 5, 6, 2), 7));
        assertEquals(18, SubsetCapacity.weightCapacity(List.of(4, 8, 5, 9), 20));
        assertEquals(18, SubsetCapacity.maximizeCPU(List.of(15, 12, 3, 7, 8), 18));
        assertEquals(11, SubsetCapacity.maximizeCPU(List.of(2, 9, 7), 15));
        assertEquals(24, SubsetCapacity.maximizeCPU(List.of(7, 6, 9, 11), 25));
    }

    @Test
    void adversarialCapacity() {
        assertEquals(0, SubsetCapacity.maxSubsetSum(List.of(10), 5));
        assertEquals(8, SubsetCapacity.maxSubsetSum(List.of(4, 4, 4), 9));
        assertEquals(9, SubsetCapacity.maxSubsetSum(List.of(2, 3, 4), 100));
        assertEquals(10, SubsetCapacity.maxSubsetSum(List.of(8, 6, 4), 10));
        assertEquals(1_000_000_000,
                SubsetCapacity.maxSubsetSum(Collections.nCopies(7, 1_000_000_000), 1_000_000_000));
        assertEquals(4, SubsetCapacity.denseDp(List.of(4), 8), "Upward loop would reuse 4.");
    }

    @Test
    void differentialAndMetamorphic() {
        long seed = 1703;
        Random random = new Random(seed);
        for (int test = 0; test < 700; test++) {
            List<Integer> weights = new LinkedList<>();
            for (int n = random.nextInt(1, 14); n > 0; n--) {
                weights.add(random.nextInt(1, 31));
            }
            int capacity = random.nextInt(0, 101);
            String context = "seed=" + seed + " trial=" + test + " " + weights + " C=" + capacity;
            var original = List.copyOf(weights);
            int reference = SubsetCapacity.bruteForce(weights, capacity);
            int best = SubsetCapacity.maxSubsetSum(weights, capacity);
            assertEquals(reference, best, context);
            assertEquals(reference, SubsetCapacity.viaBinarySearch(weights, capacity), context);
            assertEquals(reference, SubsetCapacity.denseDp(weights, capacity), context);
            assertEquals(reference, SubsetCapacity.memoized(weights, capacity), context);
            assertEquals(reference, SubsetCapacity.sparseDp(weights, capacity), context);
            assertEquals(reference, SubsetCapacity.bitsetDp(weights, capacity), context);
            var selected = SubsetVariations.selectedIndices(weights, capacity);
            assertEquals(selected.size(), new HashSet<>(selected).size(), context);
            assertEquals(best, selected.stream().mapToInt(weights::get).sum(), context);
            assertEquals(original, weights, context);
            assertTrue(best <= capacity && best <= SubsetCapacity.maxSubsetSum(weights, capacity + 1), context);
            Collections.shuffle(weights, random);
            assertEquals(best, SubsetCapacity.maxSubsetSum(weights, capacity), context);
        }
    }

    @Test
    void variantContracts() {
        assertTrue(SubsetVariations.reachesExactly(List.of(8, 6, 4), 10));
        assertFalse(SubsetVariations.reachesExactly(List.of(4, 4, 4), 9));
        assertTrue(SubsetVariations.equalPartition(new int[]{1, 5, 11, 5}));
        assertEquals(1, SubsetVariations.minimumPartitionDifference(List.of(2, 7, 4, 1, 8, 1)));
        assertEquals(0, SubsetVariations.closestDistance(new int[]{7, -5, 8}, 3));
        assertEquals(1, SubsetVariations.closestDistance(new int[]{6, 10}, 5));
        assertEquals(OptionalLong.of(9), SubsetVariations.exactlyK(new int[]{2, 5, 7}, 10, 2));
        assertEquals(OptionalLong.empty(), SubsetVariations.exactlyK(new int[]{4, 5}, 8, 2));
        assertEquals(3, SubsetVariations.countSubsets(new int[]{2, 2, 2}, 4, true));
        assertEquals(7, SubsetVariations.countSubsets(new int[]{2, 2, 2}, 4, false));
        assertEquals(8, SubsetVariations.unlimitedMax(List.of(4), 9));
        assertEquals(10, SubsetVariations.maxProfit(new int[]{2, 3, 4}, new int[]{4, 6, 7}, 5));
    }

    @Test
    void signedVariantsMatchEnumeration() {
        long seed = 411;
        Random random = new Random(seed);
        for (int trial = 0; trial < 250; trial++) {
            int[] values = random.ints(random.nextInt(0, 11), -15, 16).toArray();
            int target = random.nextInt(-30, 31);
            int k = random.nextInt(values.length + 2);
            long bestDistance = Long.MAX_VALUE;
            long bestK = Long.MIN_VALUE;
            long countExact = 0;
            long countAtMost = 0;
            for (int bits = 0; bits < (1 << values.length); bits++) {
                long sum = 0;
                for (int i = 0; i < values.length; i++) {
                    if ((bits & (1 << i)) != 0) {
                        sum += values[i];
                    }
                }
                bestDistance = Math.min(bestDistance, Math.abs(target - sum));
                if (sum <= target) {
                    countAtMost++;
                    if (Integer.bitCount(bits) == k) {
                        bestK = Math.max(bestK, sum);
                    }
                }
                if (sum == target) {
                    countExact++;
                }
            }
            String context = "seed=" + seed + " trial=" + trial + " input="
                    + java.util.Arrays.toString(values) + " target=" + target + " k=" + k;
            assertEquals(bestDistance, SubsetVariations.closestDistance(values, target), context);
            assertEquals(countExact, SubsetVariations.countSubsets(values, target, true), context);
            assertEquals(countAtMost, SubsetVariations.countSubsets(values, target, false), context);
            var expected = bestK == Long.MIN_VALUE ? OptionalLong.empty() : OptionalLong.of(bestK);
            assertEquals(expected, SubsetVariations.exactlyK(values, target, k), context);
        }
    }

    @Test
    @EnabledIfSystemProperty(named = "mastery.perf", matches = "true")
    void fullSizeAndOverflow() {
        long start = System.nanoTime();
        assertEquals(0, SubsetCapacity.maxSubsetSum(Collections.nCopies(42, 1_000_000_000), 999_999_999));
        var weights = new ArrayList<>(Collections.nCopies(41, 2_000_000));
        weights.add(999_999_999);
        assertEquals(999_999_999, SubsetCapacity.maxSubsetSum(weights, 1_000_000_000));
        System.out.printf("Two 42-item capacity runs: %.1f ms%n", (System.nanoTime() - start) / 1e6);
    }
}
