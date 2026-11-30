package org.chijai.day1.Arrays.session4.Intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.TreeMap;
import java.util.stream.IntStream;

import static org.chijai.patterns.binarysearch.BinarySearchPatternLab.lowerBound;

/** Find the closed-interval center with the largest overlap neighborhood. */
public final class TeamFormation {
    private TeamFormation() {}

    public static int getMaximumTeamSize(List<Integer> startTime, List<Integer> endTime) {
        return Arrays.stream(teamSizes(startTime, endTime)).max().orElse(0);
    }

    public static int[] teamSizes(List<Integer> startTime, List<Integer> endTime) {
        int[] starts = toArray(startTime);
        int[] ends = toArray(endTime);
        int[] sortedStarts = starts.clone();
        int[] sortedEnds = ends.clone();
        Arrays.sort(sortedStarts);
        Arrays.sort(sortedEnds);
        int[] sizes = new int[starts.length];
        for (int i = 0; i < sizes.length; i++) {
            int startedByMyEnd = upperBound(sortedStarts, ends[i]);
            int finishedBeforeMe = lowerBound(sortedEnds, starts[i]);
            sizes[i] = startedByMyEnd - finishedBeforeMe;
        }
        return sizes;
    }

    public static int bruteForce(List<Integer> startTime, List<Integer> endTime) {
        int[] starts = toArray(startTime);
        int[] ends = toArray(endTime);
        int best = 0;
        for (int i = 0; i < starts.length; i++) {
            int count = 0;
            for (int j = 0; j < starts.length; j++) {
                if (starts[i] <= ends[j] && starts[j] <= ends[i]) {
                    count++;
                }
            }
            best = Math.max(best, count);
        }
        return best;
    }

    static int upperBound(int[] sorted, int target) {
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

    public static int viaSweeps(List<Integer> startTime, List<Integer> endTime) {
        int[] starts = toArray(startTime);
        int[] ends = toArray(endTime);
        int[] sortedStarts = starts.clone();
        int[] sortedEnds = ends.clone();
        Arrays.sort(sortedStarts);
        Arrays.sort(sortedEnds);
        Integer[] ids = IntStream.range(0, starts.length).boxed().toArray(Integer[]::new);
        int[] team = new int[starts.length];
        Arrays.sort(ids, Comparator.comparingInt(i -> ends[i]));
        int started = 0;
        for (int id : ids) {
            while (started < sortedStarts.length && sortedStarts[started] <= ends[id]) {
                started++;
            }
            team[id] = started;
        }
        Arrays.sort(ids, Comparator.comparingInt(i -> starts[i]));
        int finished = 0;
        int best = 0;
        for (int id : ids) {
            while (finished < sortedEnds.length && sortedEnds[finished] < starts[id]) {
                finished++;
            }
            best = Math.max(best, team[id] - finished);
        }
        return best;
    }

    public static int viaCompressedCounts(List<Integer> startTime, List<Integer> endTime) {
        TreeMap<Integer, int[]> counts = new TreeMap<>();
        for (int start : startTime) {
            counts.computeIfAbsent(start, key -> new int[2])[0]++;
        }
        for (int end : endTime) {
            counts.computeIfAbsent(end, key -> new int[2])[1]++;
        }
        int started = 0;
        int finished = 0;
        for (int[] at : counts.values()) {
            started += at[0];
            int endedHere = at[1];
            at[0] = started;
            at[1] = finished;
            finished += endedHere;
        }
        var starts = startTime.iterator();
        var ends = endTime.iterator();
        int best = 0;
        while (starts.hasNext()) {
            int beforeStart = counts.get(starts.next())[1];
            int throughEnd = counts.get(ends.next())[0];
            best = Math.max(best, throughEnd - beforeStart);
        }
        return best;
    }

    public static int simultaneous(List<Integer> startTime, List<Integer> endTime) {
        int[] starts = toArray(startTime);
        int[] ends = toArray(endTime);
        Arrays.sort(starts);
        Arrays.sort(ends);
        int finished = 0;
        int best = 0;
        for (int i = 0; i < starts.length; i++) {
            while (finished < ends.length && ends[finished] < starts[i]) {
                finished++;
            }
            best = Math.max(best, i + 1 - finished);
        }
        return best;
    }

    /** Largest component when indirect overlap is sufficient. */
    public static int connected(List<Integer> startTime, List<Integer> endTime) {
        int[] starts = toArray(startTime);
        int[] ends = toArray(endTime);
        Integer[] ids = IntStream.range(0, starts.length).boxed().toArray(Integer[]::new);
        Arrays.sort(ids, Comparator.comparingInt(i -> starts[i]));
        int componentEnd = Integer.MIN_VALUE;
        int size = 0;
        int best = 0;
        for (int id : ids) {
            if (starts[id] > componentEnd) {
                size = 0;
            }
            componentEnd = Math.max(componentEnd, ends[id]);
            best = Math.max(best, ++size);
        }
        return best;
    }

    /** Return original indices of all leaders, in input order. */
    public static List<Integer> leaders(List<Integer> starts, List<Integer> ends) {
        int[] sizes = teamSizes(starts, ends);
        int max = Arrays.stream(sizes).max().orElse(0);
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < sizes.length; i++) {
            if (sizes[i] == max) {
                result.add(i);
            }
        }
        return result;
    }

    /** Return one winning team, leader included, preserving original index order. */
    public static List<Integer> members(List<Integer> starts, List<Integer> ends) {
        List<Integer> leaders = leaders(starts, ends);
        if (leaders.isEmpty()) {
            return List.of();
        }
        int leader = leaders.get(0);
        int left = starts.get(leader);
        int right = ends.get(leader);
        List<Integer> members = new ArrayList<>();
        var finish = ends.iterator();
        int i = 0;
        for (int start : starts) {
            int end = finish.next();
            if (start <= right && left <= end) {
                members.add(i);
            }
            i++;
        }
        return members;
    }

    /** Empty half-open intervals have no interaction time and cannot lead or join. */
    public static int halfOpenTeam(List<Integer> startTime, List<Integer> endTime) {
        int[] starts = toArray(startTime);
        int[] ends = toArray(endTime);
        int[] sortedStarts = new int[starts.length];
        int[] sortedEnds = new int[ends.length];
        int size = 0;
        for (int i = 0; i < starts.length; i++) {
            if (starts[i] < ends[i]) {
                sortedStarts[size] = starts[i];
                sortedEnds[size] = ends[i];
                size++;
            }
        }
        sortedStarts = Arrays.copyOf(sortedStarts, size);
        sortedEnds = Arrays.copyOf(sortedEnds, size);
        Arrays.sort(sortedStarts);
        Arrays.sort(sortedEnds);
        int best = 0;
        for (int i = 0; i < starts.length; i++) {
            if (starts[i] < ends[i]) {
                int count = lowerBound(sortedStarts, ends[i]) - upperBound(sortedEnds, starts[i]);
                best = Math.max(best, count);
            }
        }
        return best;
    }

    private static int[] toArray(List<Integer> values) {
        return values.stream().mapToInt(Integer::intValue).toArray();
    }
}
