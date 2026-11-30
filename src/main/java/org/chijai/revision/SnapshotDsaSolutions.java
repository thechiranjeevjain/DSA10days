package org.chijai.revision;

import java.math.BigInteger;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/** Interview solutions for snapshot problems without an existing local implementation. */
public final class SnapshotDsaSolutions {
    private SnapshotDsaSolutions() {}

    /** LC 217. */
    public static boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int value : nums) {
            if (!seen.add(value)) {
                return true;
            }
        }
        return false;
    }

    /** LC 128. Use long for neighbor arithmetic so the two integer endpoints stay separate. */
    public static int longestConsecutive(int[] nums) {
        Set<Long> values = new HashSet<>();
        for (int value : nums) {
            values.add((long) value);
        }
        int longest = 0;
        for (long value : values) {
            if (values.contains(value - 1)) {
                continue;
            }
            int length = 1;
            while (values.contains(value + length)) {
                length++;
            }
            longest = Math.max(longest, length);
        }
        return longest;
    }

    /** LC 1431. */
    public static List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max = Arrays.stream(candies).max().orElseThrow();
        List<Boolean> result = new ArrayList<>(candies.length);
        for (int count : candies) {
            result.add(count + extraCandies >= max);
        }
        return result;
    }

    /** LC 1338. */
    public static int minSetSize(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : nums) {
            counts.merge(value, 1, Integer::sum);
        }
        List<Integer> frequencies = new ArrayList<>(counts.values());
        frequencies.sort(Comparator.reverseOrder());
        int remaining = nums.length;
        int chosen = 0;
        while (remaining > nums.length / 2) {
            remaining -= frequencies.get(chosen++);
        }
        return chosen;
    }

    /** LC 1636. */
    public static int[] frequencySort(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : nums) {
            counts.merge(value, 1, Integer::sum);
        }
        Comparator<Integer> order = Comparator.<Integer>comparingInt(counts::get)
                .thenComparing(Comparator.reverseOrder());
        return Arrays.stream(nums).boxed().sorted(order).mapToInt(Integer::intValue).toArray();
    }

    /** LC 371. */
    public static int getSum(int a, int b) {
        while (b != 0) {
            int carry = (a & b) << 1;
            a ^= b;
            b = carry;
        }
        return a;
    }

    /** LC 191. */
    public static int hammingWeight(int bits) {
        int count = 0;
        while (bits != 0) {
            bits &= bits - 1;
            count++;
        }
        return count;
    }

    /** LC 338. */
    public static int[] countBits(int n) {
        int[] counts = new int[n + 1];
        for (int value = 1; value <= n; value++) {
            counts[value] = counts[value >>> 1] + (value & 1);
        }
        return counts;
    }

    /** LC 190. */
    public static int reverseBits(int bits) {
        int reversed = 0;
        for (int i = 0; i < Integer.SIZE; i++) {
            reversed = (reversed << 1) | (bits & 1);
            bits >>>= 1;
        }
        return reversed;
    }

    /** LC 168. */
    public static String convertToTitle(int columnNumber) {
        StringBuilder reversed = new StringBuilder();
        while (columnNumber > 0) {
            columnNumber--;
            reversed.append((char) ('A' + columnNumber % 26));
            columnNumber /= 26;
        }
        return reversed.reverse().toString();
    }

    /** LC 153. Input is nonempty and values are distinct. */
    public static int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int middle = left + (right - left) / 2;
            if (nums[middle] > nums[right]) {
                left = middle + 1;
            } else {
                right = middle;
            }
        }
        return nums[left];
    }

    /** LC 647. */
    public static int countSubstrings(String text) {
        int count = 0;
        for (int center = 0; center < text.length(); center++) {
            count += countFromCenter(text, center, center);
            count += countFromCenter(text, center, center + 1);
        }
        return count;
    }

    private static int countFromCenter(String text, int left, int right) {
        int count = 0;
        while (left >= 0 && right < text.length() && text.charAt(left) == text.charAt(right)) {
            count++;
            left--;
            right++;
        }
        return count;
    }

    /** LC 271. Length prefixes preserve empty strings and embedded delimiters. */
    public static final class StringListCodec {
        public String encode(List<String> values) {
            StringBuilder encoded = new StringBuilder();
            for (String value : values) {
                encoded.append(value.length()).append(':').append(value);
            }
            return encoded.toString();
        }

        public List<String> decode(String encoded) {
            List<String> values = new ArrayList<>();
            int position = 0;
            while (position < encoded.length()) {
                int separator = encoded.indexOf(':', position);
                int length = Integer.parseInt(encoded, position, separator, 10);
                int start = separator + 1;
                int end = start + length;
                values.add(encoded.substring(start, end));
                position = end;
            }
            return values;
        }
    }

    /** LC 686. */
    public static int repeatedStringMatch(String source, String target) {
        StringBuilder repeated = new StringBuilder();
        int copies = 0;
        while (repeated.length() < target.length()) {
            repeated.append(source);
            copies++;
        }
        if (repeated.indexOf(target) >= 0) {
            return copies;
        }
        repeated.append(source);
        return repeated.indexOf(target) >= 0 ? copies + 1 : -1;
    }

    public static final class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    /** LC 143. Mutates the list by rewiring the original nodes. */
    public static void reorderList(ListNode head) {
        if (head == null || head.next == null) {
            return;
        }
        ListNode middle = head;
        ListNode fast = head;
        while (fast.next != null && fast.next.next != null) {
            middle = middle.next;
            fast = fast.next.next;
        }
        ListNode remaining = middle.next;
        middle.next = null;
        ListNode reversed = null;
        while (remaining != null) {
            ListNode next = remaining.next;
            remaining.next = reversed;
            reversed = remaining;
            remaining = next;
        }
        ListNode front = head;
        while (reversed != null) {
            ListNode nextFront = front.next;
            ListNode nextBack = reversed.next;
            front.next = reversed;
            reversed.next = nextFront;
            front = nextFront;
            reversed = nextBack;
        }
    }

    /** LC 2. Each input is least-significant digit first. */
    public static ListNode addTwoNumbers(ListNode left, ListNode right) {
        ListNode dummy = new ListNode(0, null);
        ListNode tail = dummy;
        int carry = 0;
        while (left != null || right != null || carry != 0) {
            int sum = carry;
            if (left != null) {
                sum += left.val;
                left = left.next;
            }
            if (right != null) {
                sum += right.val;
                right = right.next;
            }
            tail.next = new ListNode(sum % 10, null);
            tail = tail.next;
            carry = sum / 10;
        }
        return dummy.next;
    }

    /** LC 706. Separate chaining with fixed buckets for the exercise's operation limit. */
    public static final class MyHashMap {
        private final Entry[] buckets = new Entry[1_009];

        public void put(int key, int value) {
            int bucket = Math.floorMod(key, buckets.length);
            for (Entry entry = buckets[bucket]; entry != null; entry = entry.next) {
                if (entry.key == key) {
                    entry.value = value;
                    return;
                }
            }
            buckets[bucket] = new Entry(key, value, buckets[bucket]);
        }

        public int get(int key) {
            int bucket = Math.floorMod(key, buckets.length);
            for (Entry entry = buckets[bucket]; entry != null; entry = entry.next) {
                if (entry.key == key) {
                    return entry.value;
                }
            }
            return -1;
        }

        public void remove(int key) {
            int bucket = Math.floorMod(key, buckets.length);
            Entry previous = null;
            for (Entry entry = buckets[bucket]; entry != null; entry = entry.next) {
                if (entry.key == key) {
                    if (previous == null) {
                        buckets[bucket] = entry.next;
                    } else {
                        previous.next = entry.next;
                    }
                    return;
                }
                previous = entry;
            }
        }

        private static final class Entry {
            private final int key;
            private int value;
            private Entry next;

            private Entry(int key, int value, Entry next) {
                this.key = key;
                this.value = value;
                this.next = next;
            }
        }
    }

    public record TreeNode(int val, TreeNode left, TreeNode right) {}

    /** LC 572. */
    public static boolean isSubtree(TreeNode root, TreeNode target) {
        if (root == null) {
            return target == null;
        }
        return sameTree(root, target)
                || isSubtree(root.left(), target)
                || isSubtree(root.right(), target);
    }

    private static boolean sameTree(TreeNode left, TreeNode right) {
        if (left == null || right == null) {
            return left == right;
        }
        return left.val() == right.val()
                && sameTree(left.left(), right.left())
                && sameTree(left.right(), right.right());
    }

    /** LC 108. */
    public static TreeNode sortedArrayToBST(int[] sorted) {
        return buildTree(sorted, 0, sorted.length);
    }

    private static TreeNode buildTree(int[] sorted, int start, int end) {
        if (start == end) {
            return null;
        }
        int middle = start + (end - start) / 2;
        return new TreeNode(sorted[middle],
                buildTree(sorted, start, middle), buildTree(sorted, middle + 1, end));
    }

    /** LC 101. */
    public static boolean isSymmetric(TreeNode root) {
        return root == null || areMirrors(root.left(), root.right());
    }

    private static boolean areMirrors(TreeNode left, TreeNode right) {
        if (left == null || right == null) {
            return left == right;
        }
        return left.val() == right.val()
                && areMirrors(left.left(), right.right())
                && areMirrors(left.right(), right.left());
    }

    /** LC 1387. Use long for intermediate Collatz values. */
    public static int getKth(int low, int high, int k) {
        Map<Long, Integer> powers = new HashMap<>();
        powers.put(1L, 0);
        List<Integer> values = new ArrayList<>(high - low + 1);
        for (int value = low; value <= high; value++) {
            collatzPower(value, powers);
            values.add(value);
        }
        values.sort(Comparator.<Integer>comparingInt(value -> powers.get(value.longValue()))
                .thenComparingInt(Integer::intValue));
        return values.get(k - 1);
    }

    private static int collatzPower(long value, Map<Long, Integer> powers) {
        Integer cached = powers.get(value);
        if (cached != null) {
            return cached;
        }
        long next = value % 2 == 0 ? value / 2 : 3 * value + 1;
        int power = 1 + collatzPower(next, powers);
        powers.put(value, power);
        return power;
    }

    /** LC 73. The matrix is nonempty. */
    public static void setZeroes(int[][] matrix) {
        int rows = matrix.length;
        int columns = matrix[0].length;
        boolean clearFirstRow = false;
        boolean clearFirstColumn = false;
        for (int column = 0; column < columns; column++) {
            clearFirstRow |= matrix[0][column] == 0;
        }
        for (int row = 0; row < rows; row++) {
            clearFirstColumn |= matrix[row][0] == 0;
        }
        for (int row = 1; row < rows; row++) {
            for (int column = 1; column < columns; column++) {
                if (matrix[row][column] == 0) {
                    matrix[row][0] = 0;
                    matrix[0][column] = 0;
                }
            }
        }
        for (int row = 1; row < rows; row++) {
            for (int column = 1; column < columns; column++) {
                if (matrix[row][0] == 0 || matrix[0][column] == 0) {
                    matrix[row][column] = 0;
                }
            }
        }
        if (clearFirstRow) {
            Arrays.fill(matrix[0], 0);
        }
        if (clearFirstColumn) {
            for (int[] row : matrix) {
                row[0] = 0;
            }
        }
    }

    /** LC 48. */
    public static void rotate(int[][] matrix) {
        for (int row = 0; row < matrix.length; row++) {
            for (int column = row + 1; column < matrix.length; column++) {
                int cell = matrix[row][column];
                matrix[row][column] = matrix[column][row];
                matrix[column][row] = cell;
            }
        }
        for (int[] row : matrix) {
            for (int left = 0, right = row.length - 1; left < right; left++, right--) {
                int cell = row[left];
                row[left] = row[right];
                row[right] = cell;
            }
        }
    }

    /** LC 1615. Graph is undirected with no duplicate roads. */
    public static int maximalNetworkRank(int cities, int[][] roads) {
        int[] degrees = new int[cities];
        boolean[][] connected = new boolean[cities][cities];
        for (int[] road : roads) {
            int a = road[0];
            int b = road[1];
            degrees[a]++;
            degrees[b]++;
            connected[a][b] = connected[b][a] = true;
        }
        int largestRank = 0;
        for (int a = 0; a < cities; a++) {
            for (int b = a + 1; b < cities; b++) {
                int rank = degrees[a] + degrees[b] - (connected[a][b] ? 1 : 0);
                largestRank = Math.max(largestRank, rank);
            }
        }
        return largestRank;
    }

    @FunctionalInterface
    public interface HtmlParser {
        List<String> getUrls(String url);
    }

    /** LC 1236. The exercise supplies the parser and URLs; traversal uses only that interface. */
    public static List<String> crawl(String startUrl, HtmlParser parser) {
        String hostname = URI.create(startUrl).getHost();
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new ArrayDeque<>();
        List<String> result = new ArrayList<>();
        visited.add(startUrl);
        queue.add(startUrl);
        while (!queue.isEmpty()) {
            String url = queue.remove();
            result.add(url);
            for (String next : parser.getUrls(url)) {
                if (hostname.equals(URI.create(next).getHost()) && visited.add(next)) {
                    queue.add(next);
                }
            }
        }
        return result;
    }

    /** LC 63. */
    public static int uniquePathsWithObstacles(int[][] grid) {
        int[] paths = new int[grid[0].length];
        paths[0] = 1;
        for (int[] row : grid) {
            for (int column = 0; column < row.length; column++) {
                if (row[column] == 1) {
                    paths[column] = 0;
                } else if (column > 0) {
                    paths[column] += paths[column - 1];
                }
            }
        }
        return paths[paths.length - 1];
    }

    /** PDF extension of LC 70. Counts exact results for strides of 1, 2 or 3 steps. */
    public static BigInteger countWays123(int steps) {
        BigInteger threeBack = BigInteger.ZERO;
        BigInteger twoBack = BigInteger.ZERO;
        BigInteger oneBack = BigInteger.ONE;
        for (int step = 1; step <= steps; step++) {
            BigInteger ways = oneBack.add(twoBack).add(threeBack);
            threeBack = twoBack;
            twoBack = oneBack;
            oneBack = ways;
        }
        return oneBack;
    }
}
