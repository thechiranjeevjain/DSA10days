package org.chijai.day1.Arrays.session4.Intervals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.stream.IntStream;

import static org.chijai.patterns.binarysearch.BinarySearchPatternLab.lowerBound;
import static org.junit.jupiter.api.Assertions.*;

class TeamFormationTest {
    @Test
    void originalsAndBoundaryRegressions() {
        assertEquals(3, TeamFormation.getMaximumTeamSize(List.of(1, 6, 4, 3, 1), List.of(2, 7, 5, 8, 2)));
        assertEquals(3, TeamFormation.getMaximumTeamSize(List.of(2, 5, 6, 8), List.of(5, 6, 10, 9)));
        assertArrayEquals(new int[]{2, 4, 4, 3, 2},
                TeamFormation.teamSizes(List.of(1, 2, 8, 8, 10), List.of(4, 8, 12, 9, 11)));
        assertEquals(3, TeamFormation.getMaximumTeamSize(List.of(1, 3, 7), List.of(10, 5, 8)));
        assertEquals(2, TeamFormation.getMaximumTeamSize(List.of(1, 2), List.of(2, 3)));
        assertEquals(1, TeamFormation.getMaximumTeamSize(List.of(1, 3, 5), List.of(2, 4, 6)));
        assertEquals(3, TeamFormation.getMaximumTeamSize(List.of(2, 2, 2), List.of(2, 2, 2)));
        assertEquals(1, TeamFormation.getMaximumTeamSize(List.of(7), List.of(7)));
        assertEquals(2, TeamFormation.getMaximumTeamSize(List.of(0, Integer.MAX_VALUE),
                List.of(Integer.MAX_VALUE, Integer.MAX_VALUE)));
    }

    @Test
    void objectivesAreDifferent() {
        List<Integer> starts = List.of(1, 2, 3, 4);
        List<Integer> ends = List.of(2, 3, 4, 5);
        assertEquals(3, TeamFormation.getMaximumTeamSize(starts, ends));
        assertEquals(2, TeamFormation.simultaneous(starts, ends));
        assertEquals(4, TeamFormation.connected(starts, ends));
        assertEquals(List.of(1, 2), TeamFormation.leaders(starts, ends));
    }

    @Test
    void differentialAndPairedPermutation() {
        long seed = 6114;
        Random random = new Random(seed);
        for (int trial = 0; trial < 650; trial++) {
            List<Integer> starts = new LinkedList<>();
            List<Integer> ends = new LinkedList<>();
            for (int n = random.nextInt(1, 35); n > 0; n--) {
                int start = random.nextInt(-15, 16);
                starts.add(start);
                ends.add(start + random.nextInt(0, 10));
            }
            List<Integer> before = List.copyOf(starts);
            List<Integer> beforeEnds = List.copyOf(ends);
            int expected = TeamFormation.bruteForce(starts, ends);
            String context = "seed=" + seed + " trial=" + trial + " " + starts + " " + ends;
            assertEquals(expected, TeamFormation.getMaximumTeamSize(starts, ends), context);
            assertEquals(expected, TeamFormation.viaSweeps(starts, ends), context);
            assertEquals(expected, TeamFormation.viaCompressedCounts(starts, ends), context);
            assertTrue(expected >= 1 && expected <= starts.size(), context);

            List<Integer> permutation = new ArrayList<>(IntStream.range(0, starts.size()).boxed().toList());
            Collections.shuffle(permutation, random);
            assertEquals(expected, TeamFormation.getMaximumTeamSize(
                    permutation.stream().map(starts::get).toList(),
                    permutation.stream().map(ends::get).toList()), context);
            assertEquals(before, starts, context);
            assertEquals(beforeEnds, ends, context);
        }
    }

    @Test
    void compareBoundsWithLinearCounts() {
        long seed = 814;
        Random random = new Random(seed);
        for (int trial = 0; trial < 300; trial++) {
            int[] sorted = random.ints(random.nextInt(0, 41), -9, 10).sorted().toArray();
            for (int target : IntStream.concat(IntStream.rangeClosed(-10, 10),
                    IntStream.of(Integer.MIN_VALUE, Integer.MAX_VALUE)).toArray()) {
                String context = "seed=" + seed + " trial=" + trial + " " + Arrays.toString(sorted)
                        + " target=" + target;
                assertEquals(Arrays.stream(sorted).filter(x -> x < target).count(), lowerBound(sorted, target), context);
                assertEquals(Arrays.stream(sorted).filter(x -> x <= target).count(),
                        TeamFormation.upperBound(sorted, target), context);
            }
        }
    }

    @Test
    @EnabledIfSystemProperty(named = "mastery.perf", matches = "true")
    void fullSizeIntervals() {
        int n = 200_000;
        List<Integer> starts = IntStream.rangeClosed(1, n).boxed().toList();
        List<Integer> ends = starts.stream().map(x -> n + x).toList();
        long start = System.nanoTime();
        assertEquals(n, TeamFormation.getMaximumTeamSize(starts, ends));
        System.out.printf("200,000 intervals: %.1f ms%n", (System.nanoTime() - start) / 1e6);
    }
}
