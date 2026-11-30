# Wells Fargo — 19 LeetCode Problems with Java Solutions

> Reference archive. Use the [Wells Fargo L1 index](WellsFargo_L1_Index.md) for the current study order.

All 19 problems from the supplied screenshot, with the statement, example, derivation, trade-offs, Java solution or source link, complexity and checks together. The screenshot is a practice list. [Live LeetCode company page](https://leetcode.com/company/wells-fargo/?favoriteSlug=wells-fargo-all&from=discuss_company_card).

Start with the Core 10, then use the Stretch 9 for extra pattern coverage. For a cold attempt, read the problem and example before revealing the Java. The [eight-hour HackerRank guide](WellsFargo_HackerRank_8_Hour_Must_Cover.md) gives the overall schedule.

Where the repository already has a dedicated implementation, open the Java link beside the problem and search for the named entry point. The other solutions are inline. For judge submissions, use the supplied class, method name and node type, and add the needed `java.util` imports. The [runnable Java bank](../../src/main/java/org/chijai/revision/MixedDsaPracticeSolutions.java) includes a smoke runner for its examples.

## How to find a solution under interview pressure

1. **Notice.** Restate the result and the constraint that shapes it. Trace a small example and watch what changes at each step.
2. **Rule out.** State a correct baseline. Find its exact cost, repeated work, or counterexample. A valid baseline is a good place to start when you are stuck.
3. **Build.** Ask what one step needs from the past and what it can safely discard. Choose a data structure or recurrence that supports those operations.
4. **Verify.** Say what stays true after each step. Dry-run one awkward input, then code and give the complexity.

If recall stalls, reveal one derivation step at a time.

### When to stop exploring and start coding

- **Classify by the work the solution must do.** “Interval problem” is too broad. Merging needs the union, meeting rooms need peak overlap, and taxi rides need the best compatible total reward.
- **Compare the serious options.** Eliminate an approach when you have a counterexample, a cost that misses the target, or an operation the structure cannot do efficiently. If two approaches fit, choose the one you can implement and verify cleanly.
- **Start with the simplest solution that meets the constraints.** Commit when you can state the invariant and dry-run a discriminating case. Keep an optimization for the follow-up when it mainly saves memory and the simpler solution already meets the time and space limits.
- **Give the interviewer the decision, reason, invariant, and one test.** Keep the initial explanation short. Mention a rejected approach when the comparison shows something important. Use the sample answers below as rehearsal prompts, then explain the same decisions in your own words.

## Problem index

### Core 10

- [20. Valid Parentheses](#20-valid-parentheses) · Easy
- [121. Best Time to Buy and Sell Stock](#121-best-time-to-buy-and-sell-stock) · Easy
- [56. Merge Intervals](#56-merge-intervals) · Medium
- [703. Kth Largest in a Stream](#703-kth-largest-in-a-stream) · Easy
- [200. Number of Islands](#200-number-of-islands) · Medium
- [713. Subarray Product Less Than K](#713-subarray-product-less-than-k) · Medium
- [1768. Merge Strings Alternately](#1768-merge-strings-alternately) · Easy
- [796. Rotate String](#796-rotate-string) · Easy
- [2696. Minimum Length After Removing Substrings](#2696-minimum-length-after-removing-substrings) · Easy
- [844. Backspace String Compare](#844-backspace-string-compare) · Easy

### Stretch 9

- [160. Intersection of Two Linked Lists](#160-intersection-of-two-linked-lists) · Easy
- [253. Meeting Rooms II](#253-meeting-rooms-ii) · Medium
- [146. LRU Cache](#146-lru-cache) · Medium
- [696. Count Binary Substrings](#696-count-binary-substrings) · Easy
- [2062. Count Vowel Substrings](#2062-count-vowel-substrings) · Easy
- [2904. Shortest and Lexicographically Smallest Beautiful String](#2904-shortest-and-lexicographically-smallest-beautiful-string) · Medium
- [93. Restore IP Addresses](#93-restore-ip-addresses) · Medium
- [2008. Maximum Earnings From Taxi](#2008-maximum-earnings-from-taxi) · Medium
- [460. LFU Cache](#460-lfu-cache) · Hard

## 20. Valid Parentheses

Easy · [LeetCode 20](https://leetcode.com/problems/valid-parentheses/) · [ValidParentheses.java](../../src/main/java/org/chijai/day5/stack/session3/ValidParentheses.java)

**Problem.** Given a string made up of `()`, `[]`, and `{}`, decide whether every opener is closed by the same bracket type in the correct nesting order.

**Example.** `"{[()]}" → true`, `"([)]" → false`.

### How to derive it in an interview

1. **Notice.** Pick a nested example such as `([{}])`. The first `}` must close the most recent unmatched opener. An earlier opener cannot close while the inner one is still open.
2. **Rule out.** Try counting balance. A single balance loses bracket types, and one balance per type still accepts `([)]`. The missing information is the order of pending closers.
3. **Build.** Write down the expected closers as you read openers. The only operations you need are adding one expectation and removing the most recent one. That is a stack.
4. **Verify.** Before reading each character, the stack lists the closers still owed, with the next one at the top. A mismatched or unexpected closer fails immediately. Empty stack at the end means the whole input closed.

**Pattern.** Stack.

### What to choose and what to skip

**What this reduces to and when to commit.** Nesting with type and order. Commit to a stack as soon as `([)]` shows that counts can balance while the nesting is invalid.

**Where to save time.** Drop frequency maps and recursive parsing for this contract. If the alphabet were just `(` and `)`, a depth counter with an early negative check would suffice.

**How I’d explain it aloud.** “A closer has to match the latest unmatched opener. I’ll push the expected closer and reject a mismatch immediately. At the end the stack must be empty. I’ll test `([)]` because the counts balance even though the nesting is wrong.”

**Trade-off.** A depth counter costs `O(1)` space and is sufficient for a single bracket type. Mixed nesting requires remembering the types in order, so the stack uses `O(depth)` logical state. The linked implementation uses `Stack` and copies the string to a character array. `ArrayDeque` with `charAt` preserves the same algorithm and avoids that full input copy.

**Java entry point.** `Optimal.isValid` in the linked DSA10days topic file.

**Complexity.** `O(n)` time, `O(n)` auxiliary space.

**Checks.** Check a leading closer and a trailing opener. Counting bracket types alone misses `([)]`.

## 121. Best Time to Buy and Sell Stock

Easy · [LeetCode 121](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) · [StockSeries1.java](../../src/main/java/org/chijai/day1/Arrays/session3/StockSeries1.java)

**Problem.** Given daily prices, return the largest profit from buying once and selling on a later day. You may skip the trade and return zero.

**Example.** `[9, 2, 7, 1, 4] → 5` (buy at 2 and sell at 7).

### How to derive it in an interview

1. **Notice.** Fix a possible sell day. The only thing that matters about earlier days is the cheapest buy price. The order constraint matters more than finding the global minimum and maximum.
2. **Rule out.** Checking every earlier buy works but repeats the same search for each sell. Taking the global max minus the global min breaks on `[9, 2, 7]`, where the maximum comes first.
3. **Build.** As the sell day moves right, the previous minimum is still useful. Compare it with the new price and keep only the smaller one. Track the best profit separately so a late low price cannot erase an earlier winning trade.
4. **Verify.** After each day, `minimum` is the smallest price seen and `answer` is the best valid profit so far, including the option to skip. Updating the minimum before evaluating that day can add a zero-profit candidate, which never improves the result.

**Pattern.** One-pass minimum.

### What to choose and what to skip

**What this reduces to and when to commit.** One buy, one later sell, and a single maximum. Commit to a running minimum once you see that each sell day has exactly one best buy price to consider.

**Where to save time.** Skip sorting because it erases chronology. Skip a DP table because two values hold all the state. If the interviewer adds repeated trades, a fee, or a cooldown, clarify the new rules before reusing this scan.

**How I’d explain it aloud.** “For any sell day, the cheapest earlier buy gives its best profit. I can carry that minimum forward and track the best profit separately. That’s one pass and constant extra space. On a falling market the answer stays zero.”

**Trade-off.** Brute force is a useful correctness baseline at `O(n²)`. A prefix-min array computes the same information with `O(n)` storage, and a running minimum compresses it to one value. Multiple trades, fees, or a cooldown change what state must be retained.

**Java entry point.** `LC121Optimal.maxProfit` in the linked DSA10days topic file.

**Complexity.** `O(n)` time, `O(1)` auxiliary space.

**Checks.** Check a descending sequence and a single price. A new minimum must never erase profit already found.

## 56. Merge Intervals

Medium · [LeetCode 56](https://leetcode.com/problems/merge-intervals/) · [IntervalSortByStart.java](../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/IntervalSortByStart.java)

**Problem.** Given closed intervals `[start, end]`, combine every overlapping group and return the disjoint intervals that cover the same points. Touching endpoints overlap.

**Example.** `[[5,7],[1,3],[3,4]] → [[1,4],[5,7]]`.

### How to derive it in an interview

1. **Notice.** Ask what makes an interval safe to output. Without an ordering, a later input can bridge groups you thought were separate. For closed intervals, start equal to end counts as overlap.
2. **Rule out.** Repeatedly comparing and merging pairs can revisit the same groups. Sort by start so that when a new start is beyond the current merged end, every later start is beyond it too.
3. **Build.** Keep just the current group’s start and rightmost end. If a new interval overlaps, extend with `max`. Otherwise write the finished group and start a new one.
4. **Verify.** All emitted groups are final and disjoint. The open group is exactly the union of the current overlapping chain. A contained interval such as `[2,3]` inside `[1,5]` must leave the end at 5.

**Pattern.** Sort and sweep.

### What to choose and what to skip

**What this reduces to and when to commit.** Union of closed intervals. Commit after identifying a certificate that a group is complete. In start order, the next start beyond the current end makes the current group final.

**Where to save time.** Keep the sort-and-scan once it meets the constraints. A heap helps schedule rooms, and counting coverage serves a different output. If input is already start-sorted, drop the sort.

**How I’d explain it aloud.** “I’ll sort by start and maintain one open merged interval. A start at or before its end extends it with `max`. A later start lets me emit the whole group because every future start is at least as late. I’ll test a contained interval and touching endpoints.”

**Trade-off.** The linked implementation converts the input into sortable interval objects and preserves input order at `O(n)` extra space. Sorting the original array saves that conversion if mutation is allowed. Already sorted input reduces the merge pass to `O(n)` time.

**Java entry point.** `MergeIntervals.merge` in the linked DSA10days topic file.

**Complexity.** `O(n log n)` time and `O(n)` auxiliary space for the linked conversion and sort, plus the output.

**Checks.** Keep the larger end when one interval contains another and append the final interval. The linked implementation sorts its own interval list and preserves the caller’s order.

## 703. Kth Largest in a Stream

Easy · [LeetCode 703](https://leetcode.com/problems/kth-largest-element-in-a-stream/) · [KthLargestInStream.java](../../src/main/java/org/chijai/day7/session1/heap/KthLargestInStream.java)

**Problem.** Build an object initialized with `k` and a starting array. Each `add(value)` inserts into the stream and returns the kth largest value seen so far, counting duplicates separately. The judge queries the kth largest only when enough values have been seen.

**Example.** `k=2, initial=[5,1]`. `add(5) → 5`, then `add(6) → 5`.

### How to derive it in an interview

1. **Notice.** Read `add` as a repeated query on a growing stream. You need a cutoff value after every insertion. Duplicates occupy distinct ranks.
2. **Rule out.** Sorting the entire history per add repeats work. A max-heap exposes the largest item, which is usually the wrong endpoint. Keeping every value also spends more space than the repeated query needs.
3. **Build.** Once a value falls below the top `k`, the `k` values ahead of it cannot disappear. Keep only those winners. You need to eject the weakest winner quickly, so choose a min-heap.
4. **Verify.** After each insertion and optional removal, the heap holds the largest `min(k, seen)` values. With at least `k` values, its minimum is the exact kth largest.

**Pattern.** Bounded min-heap.

### What to choose and what to skip

**What this reduces to and when to commit.** An exact rank after each insert. Commit to a size-`k` min-heap when you can explain that the result is the weakest member of the winners.

**Where to save time.** Skip sorting per update and skip keeping all items in a max-heap just to pop `k-1` of them on each query. Reconsider the structure if old values can expire or `k` changes.

**How I’d explain it aloud.** “I’ll keep only the largest `k` values seen so far. If an insertion gives me `k+1`, I discard the smallest. The minimum among the retained values is the kth largest, so each update takes logarithmic time in `k`.”

**Trade-off.** A size-`k` min-heap pays logarithmic work per add and retains only `k` values. Quickselect suits a one-off rank on a fixed array. It does not reuse a compact summary across repeated updates. Expiration or an increasing `k` can make discarded values relevant again.

**Java entry point.** `Optimal.add` in the linked DSA10days topic file.

**Complexity.** `O(n log(k+1))` initialization, `O(log(k+1))` per add, `O(k)` space.

**Checks.** The root comes from a min-heap. Use a max-heap only if you want a different invariant. Test duplicates and `k=1`.

## 200. Number of Islands

Medium · [LeetCode 200](https://leetcode.com/problems/number-of-islands/) · [Islands.java](../../src/main/java/org/chijai/day8/graph/session1/Islands.java)

**Problem.** Count connected groups of land (`'1'`) in a rectangular grid of land and water (`'0'`). Cells connect only vertically or horizontally.

**Example.** `[[1,0,1],[1,0,0],[0,1,1]] → 3` (shown as digits for readability).

### How to derive it in an interview

1. **Notice.** Treat a land cell as a vertex and its four land neighbors as edges. The question asks for connected components. Two cells can be in the same island even if they are far apart.
2. **Rule out.** Counting land cells or checking only immediate neighbors cannot trace winding paths. A traversal from each land cell also repeats work unless earlier traversals leave a visited mark.
3. **Build.** Scan for the first untouched land cell, count one island, and traverse everything reachable from it. DFS or BFS works. Use a BFS queue to avoid deep recursive calls and mark cells when enqueuing.
4. **Verify.** Every enqueued cell belongs to this island, and it can be enqueued only once. When the queue is empty, this whole component is done. A diagonal contact alone never joins components.

**Pattern.** Grid BFS.

### What to choose and what to skip

**What this reduces to and when to commit.** Connected components with four-way adjacency. Commit to a full flood fill as soon as you see that one scan hit may represent a whole winding region.

**Where to save time.** Skip shortest-path reasoning because the route length never appears in the answer. Pick BFS or iterative DFS quickly. Ask about modifying the grid only if the contract leaves that open, since that determines whether you need a separate visited array.

**How I’d explain it aloud.** “I’ll scan for unvisited land. Each time I find some, I count one island and mark every cell reachable from it. Marking on enqueue prevents duplicate work. I’ll test diagonal cells because they should count as separate islands.”

**Trade-off.** The linked BFS uses a `visited` matrix and preserves the input. Marking the grid in place removes the matrix if mutation is allowed, though the queue can still grow. Recursive DFS is concise, but a large component can exhaust the call stack. A union-find structure becomes more attractive if cells are activated over time.

**Java entry point.** `BFSWithVisited.numIslands` in the linked DSA10days topic file.

**Complexity.** `O(rows × cols)` time and auxiliary space for the visited matrix and worst-case queue.

**Checks.** Diagonal land stays separate. The linked BFS marks a separate matrix and leaves the grid intact.

## 713. Subarray Product Less Than K

Medium · [LeetCode 713](https://leetcode.com/problems/subarray-product-less-than-k/)

**Problem.** Given positive integers and a threshold `k`, count contiguous nonempty subarrays whose product is strictly below `k`.

**Example.** `[2,3,4], k=10 → 4` (`[2]`, `[3]`, `[4]`, `[2,3]`).

### How to derive it in an interview

1. **Notice.** Fix a right endpoint and ask which starts give a valid subarray. Positive integer factors are at least one, so moving the start right can only preserve or lower the product.
2. **Rule out.** An incremental product for every start still considers quadratically many windows. The monotonic property means valid starts for a fixed right endpoint form a suffix. Once a start is invalid, extending farther right cannot make it valid again.
3. **Build.** Extend the right edge while keeping a running product. While it is at least `k`, drop factors from the left. The remaining valid starts run from `left` through `right`, so add `right - left + 1` at once.
4. **Verify.** After shrinking, the retained window is the longest valid suffix ending at `right`, or empty. Each subarray is counted at exactly one right endpoint. For `[2,3,4]` with `k=10`, the last step removes 2 and 3 and counts only `[4]`.

**Pattern.** Sliding window.

### What to choose and what to skip

**What this reduces to and when to commit.** Count all qualifying subarrays with a monotone product bound. Commit once you can prove that for a fixed right endpoint, every suffix of a valid window remains valid.

**Where to save time.** Skip prefix sums and binary search once the validity boundary can move forward without retreating. Zero or negative values would require revisiting the proof and possibly the algorithm. Pin down the strict `< k` condition before coding.

**How I’d explain it aloud.** “I’ll fix the right endpoint and shrink from the left until the product drops below `k`. Every suffix of that window is valid because all values are positive integers. I’ll add the window length to the count. Each pointer moves forward at most `n` times.”

**Trade-off.** An incremental-product nested scan is straightforward but still quadratic. The moving window gains linear time because both boundaries only move forward. With zeros, division and the shortcut for `k <= 1` need separate handling. With negatives, the suffix argument itself breaks.

### Java solution

```java
public static int subarrayProductLessThanK(int[] values, int k) {
    if (k <= 1) {
        return 0;
    }
    long product = 1;
    int left = 0;
    int answer = 0;
    for (int right = 0; right < values.length; right++) {
        product *= values[right];
        while (product >= k) {
            product /= values[left++];
        }
        answer += right - left + 1;
    }
    return answer;
}
```

**Complexity.** `O(n)` time, `O(1)` auxiliary space.

**Checks.** `k <= 1` yields zero. Exclude equality, use `long` for the intermediate product, and revisit the algorithm if zeros or negatives are allowed.

## 1768. Merge Strings Alternately

Easy · [LeetCode 1768](https://leetcode.com/problems/merge-strings-alternately/)

**Problem.** Take alternating characters from the first and second strings, starting with the first. Once one is exhausted, append the rest of the other.

**Example.** `"ab"`, `"WXYZ" → "aWbXYZ"`.

### How to derive it in an interview

1. **Notice.** Write the output order as `first[0], second[0], first[1], second[1], …`. Both inputs use the same index until one runs out. After that, only the longer one contributes.
2. **Rule out.** Two pointers and a separate remainder pass work. They add branching you do not need because the input indices advance in step whenever both have a character. Repeated `String` concatenation also rebuilds prefixes.
3. **Build.** Iterate one index to the longer length. Append from each input in the required order if it has that index. Use a `StringBuilder` so appending does not repeatedly copy the full answer.
4. **Verify.** Before index `i`, every existing character at smaller indices has been appended exactly once in the right order. Two independent bounds checks preserve this even when the lengths differ.

**Pattern.** StringBuilder.

### What to choose and what to skip

**What this reduces to and when to commit.** Straight construction with a fixed output order. Commit to one shared index and two bounds checks as soon as you can trace unequal-length inputs.

**Where to save time.** Skip creating a queue or splitting the remainder into separate cases. A builder gives a simple linear implementation. Ask about Unicode code points only if the input contract goes beyond ordinary single-unit characters.

**How I’d explain it aloud.** “At each index I append from the first word and then the second, whenever that index exists. I iterate to the longer length, so those same checks handle the leftover suffix. Each character is appended once.”

**Trade-off.** A builder with one shared index avoids separate remainder logic. A two-pointer loop plus a tail append is equally valid and can express bulk appending clearly. Both take linear time and output space. If the unit becomes a Unicode code point, switch the traversal unit before reusing either implementation.

### Java solution

```java
public static String mergeAlternately(String first, String second) {
    StringBuilder answer = new StringBuilder(first.length() + second.length());
    for (int i = 0; i < Math.max(first.length(), second.length()); i++) {
        if (i < first.length()) {
            answer.append(first.charAt(i));
        }
        if (i < second.length()) {
            answer.append(second.charAt(i));
        }
    }
    return answer.toString();
}
```

**Complexity.** `O(n+m)` time and `O(n+m)` buffer/output space.

**Checks.** Use two independent `if` checks. An `else if` would skip the second character whenever both inputs still have one.

## 796. Rotate String

Easy · [LeetCode 796](https://leetcode.com/problems/rotate-string/)

**Problem.** Decide whether `goal` can be formed from `s` by repeated left rotations, moving the first character to the end each time. Zero rotations are allowed.

**Example.** `s="wxyz", goal="yzwx" → true`. `goal="yz" → false`.

### How to derive it in an interview

1. **Notice.** Try rotating `wxyz` by two. The answer `yzwx` is a suffix followed by a prefix. Both pieces keep their order, and the output length cannot change.
2. **Rule out.** Generating all rotations makes up to `n` full strings. Comparing character counts would also accept reorderings that are not rotations. The only search you need is for one contiguous cyclic traversal.
3. **Build.** Lay down two copies of the input. A length-`n` window starting at any offset in the first copy now contains one entire rotation, even if it crosses the seam.
4. **Verify.** After checking equal lengths, test whether `goal` occurs in the doubled string. Every full-length match represents one legal offset. Reach for KMP only if a guaranteed linear search is required.

**Pattern.** String doubling.

### What to choose and what to skip

**What this reduces to and when to commit.** Cyclic order with the same length. Commit to checking for a full-length substring in a doubled string once you can express a rotation as suffix plus prefix.

**Where to save time.** Drop anagrams and sorting because position order matters. Stop generating each rotated copy after recognizing the doubled representation. Use KMP if guaranteed linear search is a stated requirement. Avoid claiming Java `contains` gives that bound.

**How I’d explain it aloud.** “A rotation cuts the string once and moves the prefix to the end. Every such result appears across some length-`n` window in `s + s`. First I check equal lengths, then the substring match checks every offset.”

**Trade-off.** Doubling makes the cyclic check easy to implement and costs `O(n)` extra space. The search bound depends on the substring algorithm. For a guaranteed linear bound, run KMP with a prefix table and scan the doubled input virtually using modular indexing.

### Java solution

```java
public static boolean rotateString(String s, String goal) {
    return s.length() == goal.length() && (s + s).contains(goal);
}
```

**Complexity.** `O(n)` extra space for doubling. Search time depends on the substring implementation and can be `O(n²)` with naive matching. KMP gives guaranteed `O(n)` time if required.

**Checks.** Length equality is essential. Test no rotation, repeated characters, and a goal of the wrong length.

## 2696. Minimum Length After Removing Substrings

Easy · [LeetCode 2696](https://leetcode.com/problems/minimum-string-length-after-removing-substrings/)

**Problem.** Given an uppercase string, repeatedly delete adjacent `AB` or `CD`. Deletions can join previously separated characters. Return the smallest remaining length.

**Example.** `"AABB" → 0`. Removing the middle `AB` exposes a second `AB`.

### How to derive it in an interview

1. **Notice.** Dry-run `AABB`. Removing the middle `AB` exposes a new adjacency. The next useful check is local to the deletion boundary.
2. **Rule out.** Repeated whole-string searches and rebuilds do unnecessary work. Also check whether grabbing the first pair could make the final answer worse. Current removable pairs cannot overlap, because first letters are `A/C` and second letters are `B/D`. Disjoint deletions commute, so either order reaches the same shorter string after both deletions.
3. **Build.** Keep the reduced prefix. When you append one character, the only newly possible pair is between it and the last survivor. That operation needs access to just one end of the prefix.
4. **Verify.** The stack is the fully reduced prefix. Pop when the new character completes `AB` or `CD`. Otherwise push it. A pop leaves a prefix of an already reduced string, so there is no internal pair left to rescan.

**Pattern.** Stack reduction.

### What to choose and what to skip

**What this reduces to and when to commit.** Local reduction with cascading adjacency. Commit when you see that each new character can form a pair only with the last survivor, and that simultaneously removable pairs cannot overlap.

**Where to save time.** Skip repeated `replace` passes because each one rescans or rebuilds the string. Skip searching deletion orders after proving these rules allow disjoint deletions to commute. If the rules allowed overlapping matches, revisit whether eager removal is safe.

**How I’d explain it aloud.** “I’ll keep the fully reduced prefix on a stack. A new character either forms a removable pair with the top or joins the prefix. The rules have no overlapping matches, so choosing an available deletion is safe. `AABB` tests the chain reaction.”

**Trade-off.** Repeated string replacement is short but may rescan the string for every round. A stack or writable character buffer spends linear storage to preserve the only prefix that still matters. The character buffer can avoid boxing. Greedy removal depends on these exact deletion rules.

### Java solution

```java
public static int minimumLengthAfterRemovingSubstrings(String s) {
    Deque<Character> stack = new ArrayDeque<>();
    for (char current : s.toCharArray()) {
        if (!stack.isEmpty()
                && (stack.peekLast() == 'A' && current == 'B'
                || stack.peekLast() == 'C' && current == 'D')) {
            stack.removeLast();
        } else {
            stack.addLast(current);
        }
    }
    return stack.size();
}
```

**Complexity.** `O(n)` time, `O(n)` auxiliary space.

**Checks.** The second pair is `CD`. Test an input where one deletion exposes another pair, and an input with no deletions.

## 844. Backspace String Compare

Easy · [LeetCode 844](https://leetcode.com/problems/backspace-string-compare/)

**Problem.** A `#` deletes the most recent surviving character, if any. Compare the two strings after all deletions.

**Example.** `"xy##a"` and `"#a" → true` because both become `"a"`.

### How to derive it in an interview

1. **Notice.** Imagine typing into an editor. An ordinary character goes at the end. `#` removes the last character that is still there. That is push and pop.
2. **Rule out.** Comparing raw positions can reject two strings that become equal after later edits. Simulate the edits on each string first.
3. **Build.** Read left to right. Use `Deque<Character> stack = new ArrayDeque<>()`. Call `push(c)` for a normal character. Call `pop()` for `#` when the stack has a character. Compare the two stacks by size, then pop and compare one character from each.
4. **Verify.** After each input character, the stack holds exactly what the editor would show so far. In `"xy##a"`, the stack goes `"x"` → `"xy"` → `"x"` → `""` → `"a"`. In `"#a"`, the first `#` leaves the empty stack alone, then `a` is pushed.

**Pattern.** Stack simulation.

### What to choose and what to skip

**What this reduces to and when to commit.** Each edit affects the end of the text so far. Use the stack as soon as you see that only the last surviving character can be removed.

**Where to save time.** Use one helper to apply the edits to both strings. The top is the last surviving character, so popping from both stacks compares the results in the same right-to-left order. Compare the characters by value.

**How I’d explain it aloud.** “I’ll simulate typing each string. A normal character pushes onto the stack. A backspace pops when the stack has a character. The stack holds the edited text after every step, so I’ll compare the two final texts.”

**Trade-off.** The stack stores both edited strings in linear time and uses `O(n+m)` extra space. For an `O(1)` space follow-up, scan from right to left with a pending-backspace count and compare the next surviving characters.

### Version 1 — Java stack solution using `push` and `pop`

```java
import java.util.ArrayDeque;
import java.util.Deque;

public static boolean backspaceCompare(String first, String second) {
    Deque<Character> firstStack = applyBackspaces(first);
    Deque<Character> secondStack = applyBackspaces(second);
    if (firstStack.size() != secondStack.size()) {
        return false;
    }
    while (!firstStack.isEmpty()) {
        if (!firstStack.pop().equals(secondStack.pop())) {
            return false;
        }
    }
    return true;
}

private static Deque<Character> applyBackspaces(String text) {
    Deque<Character> stack = new ArrayDeque<>();
    for (int i = 0; i < text.length(); i++) {
        char c = text.charAt(i);
        if (c == '#') {
            if (!stack.isEmpty()) {
                stack.pop();
            }
        } else {
            stack.push(c);
        }
    }
    return stack;
}
```

**Version 1 complexity.** `O(n+m)` time and `O(n+m)` worst-case auxiliary space for the stacks.

### Version 2 — Reverse scan with constant space

`previousVisibleIndex` walks backwards, counting backspaces until it finds a character that survives or reaches the start. Advance the two strings independently. If either runs out, they match only if both have run out.

```java
public static boolean backspaceCompareConstantSpace(String first, String second) {
    int i = first.length() - 1;
    int j = second.length() - 1;
    while (i >= 0 || j >= 0) {
        i = previousVisibleIndex(first, i);
        j = previousVisibleIndex(second, j);
        if (i < 0 || j < 0) {
            return i == j;
        }
        if (first.charAt(i--) != second.charAt(j--)) {
            return false;
        }
    }
    return true;
}

private static int previousVisibleIndex(String value, int index) {
    int skipped = 0;
    while (index >= 0) {
        if (value.charAt(index) == '#') {
            skipped++;
            index--;
        } else if (skipped > 0) {
            skipped--;
            index--;
        } else {
            break;
        }
    }
    return index;
}
```

**Version 2 complexity.** `O(n+m)` time and `O(1)` auxiliary space. The indices only move left.

**Checks.** `"a##"` and `"#"` both become empty. `"a#"` and `"a"` differ. `"ab#c"` and `"ad#c"` both become `"ac"`.

## 160. Intersection of Two Linked Lists

Easy · [LeetCode 160](https://leetcode.com/problems/intersection-of-two-linked-lists/) · [Intersection.java](../../src/main/java/org/chijai/day4/LinkedList/session1/Intersection.java)

**Problem.** Given the heads of two acyclic singly linked lists, return the shared node where the lists merge, or `null` when they do not share a node.

**Example.** If `1 → X` and `2 → 3 → X` both point to the same object `X`, return `X`. Equal values in separate objects do not count.

### How to derive it in an interview

1. **Notice.** Clarify that intersection is reference identity. Once acyclic lists share a node, the rest of their path is identical because each node has one `next` pointer.
2. **Rule out.** A set of node references solves it with extra memory. Walking both pointers from their heads can miss the start of the shared tail when their prefixes have different lengths. Counting lengths and advancing the longer list is a valid constant-space option.
3. **Build.** Cancel the length difference without counting. At `null`, send each pointer to the other head. If the exclusive prefixes have lengths `a` and `b` and the shared suffix length is `c`, the switched paths reach the merge after `a+c+1+b` and `b+c+1+a` steps respectively, unless the pointers meet sooner.
4. **Verify.** Compare references at each step. Switching equalizes the distance to the merge, or to the final `null` if there is no shared node. Equal-valued nodes in different lists never qualify.

**Pattern.** Linked-list pointer switching.

### What to choose and what to skip

**What this reduces to and when to commit.** Shared node identity in two acyclic lists. The easiest way to see the alignment is to count both lengths, advance the longer list by the difference, then walk together. The two pointers now have the same distance to the end. Return the first pair that satisfies `left == right`, or `null`.

**Where to save time.** Skip comparing values and mutating pointers in the lists. A reference set works with extra space. Counting lengths and advancing the longer list is a sound fallback if the switch-on-null proof does not come quickly.

**How I’d explain it aloud.** “After two lists share a node, their tails are identical. Switching each pointer to the other head makes them spend the same total distance on the unequal prefixes. They meet at the first shared reference or at `null`.”

**Trade-off.** A reference set skips alignment reasoning but stores up to one whole list. Both length alignment and pointer switching use constant space and linear time. Pick length alignment when it makes the proof clearer. Switch heads to avoid a separate counting pass.

Both complete implementations are in the Java file linked above.

| Version | Java entry point | Time | Auxiliary space |
|---|---|---|---|
| **1. Align by length** | `LengthAlignmentSolution.getIntersectionNode` | `O(n+m)` | `O(1)` |
| **2. Switch heads** | `OptimalSolution.getIntersectionNode` | `O(n+m)` | `O(1)` |

**Checks.** Use reference equality (`==`). The judge supplies its `ListNode` type, so keep only the method when adapting the local snippet.

## 253. Meeting Rooms II

Medium · [LeetCode 253](https://leetcode.com/problems/meeting-rooms-ii/) · [IntervalActiveMinHeap.java](../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/IntervalActiveMinHeap.java)

**Problem.** Given meeting intervals `[start, end)`, return the minimum number of rooms needed. A room becomes available at its meeting’s end time.

**Example.** `[[0,8],[3,5],[5,9]] → 2`. The last meeting can reuse the room freed at 5.

### How to derive it in an interview

1. **Notice.** Process meetings in start order. The answer is the busiest overlap, and room identities can be ignored. At each start, count the meetings that have started and have yet to finish.
2. **Rule out.** Trying every room for each meeting can be quadratic. A chronological sweep of start and end events is another valid solution. With a heap, the earliest remaining end tells you whether more meetings can be removed.
3. **Build.** Store end times in a min-heap. Before processing each meeting, remove every end at or before its start. Insert the current end, then update the largest heap size seen.
4. **Verify.** After insertion the heap represents exactly the meetings active at the current start. Each needs one room. Expired meetings free those rooms, so the highest heap size is both necessary and sufficient.

**Pattern.** Min-heap scheduling.

### What to choose and what to skip

**What this reduces to and when to commit.** The count is the peak number of meetings running at once. For a count-only question, the timeline version is easy to derive. Sort starts and ends separately. Advance the next event in time order, adding `1` at a start and subtracting `1` at an end. Process an end first when times tie. Keep the peak of that counter.

**Where to save time.** Merging ranges loses counts. Either an event sweep or an active heap is enough. If you use the active heap, remove all finished meetings and retain the maximum size, because the final size can be smaller.

**How I’d explain it aloud.** “I’ll process meetings in start order and remove all end times at or before the next start. Then I add that meeting and update the peak. The heap holds exactly the meetings running together. I’ll test a finish at 5 followed by a start at 5, and a later meeting after the peak has dropped.”

**Trade-off.** The linked heap tracks active end times, removes all finished meetings, and records the peak. Sorting start and end arrays separately also works for a count. If actual room IDs are required, keep `(end, roomId)` per allocated room and reuse one available room per meeting. Each variant has a different heap-size interpretation. The same file has the sorted start/end variant, `MeetingRoomsIISortedStartsEnds`.

Both complete count implementations are in the Java file linked above. For assigned room IDs, extend the heap version to retain room identity.

| Version | Java entry point | Time | Auxiliary space |
|---|---|---|---|
| **1. Sweep sorted starts and ends** | `MeetingRoomsIISortedStartsEnds.minMeetingRooms` | `O(n log n)` | `O(n)` for the endpoint arrays |
| **2. Track active ends in a min-heap** | `MeetingRoomsIIActiveHeap.minMeetingRooms` | `O(n log n)` | `O(n)` in the worst case |

**Checks.** Retire ends with `<= start` and return the recorded peak. The linked method accepts `Interval[]` and sorts that array in place. Use the file’s adapter or the judge’s `int[][]` input when recreating it.

## 146. LRU Cache

Medium · [LeetCode 146](https://leetcode.com/problems/lru-cache/) · [LruCache.java](../../src/main/java/org/chijai/day4/LinkedList/session3/LruCache.java)

**Problem.** Implement an LRU cache with fixed capacity, `get(key)` returning the value or `-1`, and `put(key,value)` inserting or updating. A hit or update makes a key most recent. When inserting into a full cache, evict the least recently used key. Aim for average constant-time operations.

**Example.** Capacity 2. `put(1,10)`, `put(2,20)`, `get(1) → 10`, `put(3,30)`, `get(2) → -1`.

### How to derive it in an interview

1. **Notice.** Extract the three operations inside the contract. Find a node by key, move a known node to most recent, and remove the least recent. They all need to be fast.
2. **Rule out.** A map alone does not track recency. An array or singly linked list can maintain order but may need a scan to find an entry or its predecessor before unlinking. Sorting by a timestamp on eviction also misses the time target.
3. **Build.** Use a map to turn a key into a node reference. Give the node both neighbor links so moving it takes a fixed number of pointer updates. Keep the least recent and most recent ends accessible.
4. **Verify.** The map and list represent exactly the same entries. A successful get or update moves a node to the most-recent end. Only inserting a new key into a full cache evicts the first real node at the least-recent end.

**Pattern.** Hash map + doubly linked list.

### What to choose and what to skip

**What this reduces to and when to commit.** You need fast lookup and access order. Ask whether `LinkedHashMap` is allowed. With access order enabled, a hit refreshes the entry and `removeEldestEntry` can evict when `size() > capacity`. For an implementation-from-scratch prompt, use the hash map and doubly linked list described above.

**Where to save time.** Skip timestamps plus a scan or heap if the requirement is average `O(1)`. An access-ordered `LinkedHashMap` is viable if library shortcuts are allowed. Use the explicit map-and-list version when the interview is testing the internals.

**How I’d explain it aloud.** “The map locates a node by key, and the list tells me which key is least recent. A hit or update moves that node to the recent end in constant time. Only a new insert at capacity evicts. I’ll test that updating an existing key changes recency without removing another key.”

**Trade-off.** The manual list makes recency and pointer mutation explicit. Access-ordered `LinkedHashMap` gives the same average time and space with less code if the interviewer allows it. Both have mutable recency on reads, so a concurrent map alone cannot preserve the combined lookup-and-recency invariant. The same file has the library variant, `LRUCacheJava`.

Both complete implementations are in the Java file linked above.

| Version | Java class | Time per `get` or `put` | Space |
|---|---|---|---|
| **1. Access-ordered `LinkedHashMap`** | `LRUCacheJava` | Average `O(1)` | `O(capacity)` |
| **2. Manual map and doubly linked list** | `LRUCache` | Average `O(1)` | `O(capacity)` |

**Checks.** Updating an existing key refreshes its position without allocating a second node or evicting a peer. In the linked implementation, `head.next` is most recent and `tail.prev` is least recent.

## 696. Count Binary Substrings

Easy · [LeetCode 696](https://leetcode.com/problems/count-binary-substrings/)

**Problem.** Count contiguous substrings where zeros and ones appear in exactly two consecutive runs of equal length. Count occurrences at different positions separately.

**Example.** `"00011" → 2` (`"01"` and `"0011"`).

### Draw the runs first

Put a divider every time the digit changes. A valid substring takes some characters immediately to the left of **one** divider and the same number immediately to its right.

```text
000 | 11 | 0
 3     2   1   run lengths
```

| Divider | Take one from each side | Take two from each side | Count |
|---|---|---|---:|
| `000 \| 11` | `01` | `0011` | 2 |
| `11 \| 0` | `10` | The right side has one digit | 1 |

The total is `2 + 1 = 3`. With run lengths `3` and `2`, the shorter side gives you two choices for the size, `1` and `2`. That is where `min(3, 2)` comes from. Each size determines exactly one substring at that divider.

### How to derive it in an interview

1. **Notice.** A valid substring changes digit exactly once. Mark every change in the input.
2. **Rule out.** Equal totals alone would accept `0101`. Its three changes show why the run boundaries matter.
3. **Build.** Write the run lengths. For each adjacent pair, take the smaller count and add it to the answer.
4. **Verify.** Every valid occurrence uses one divider and one size. Since the divider and size determine the start and end, each occurrence is counted once.

**Pattern.** Adjacent run lengths.

### What to choose and what to skip

**What this reduces to and when to commit.** Count the matching sizes around each divider. Start with the run list because the two passes follow the drawing directly.

**Where to save time.** Skip prefix balance because `0101` also has equal counts but crosses multiple boundaries. Skip a general sliding window because valid answers are determined by the neighboring runs.

**How I’d explain it aloud.** “I’ll split the string into runs of the same digit. A valid substring crosses one divider. Around each divider I can take one from each side, then two, until I run out on the shorter side. I’ll add the shorter run length for every pair.”

**Trade-off.** The run list makes the adjacent pairs visible and uses space for every run. The constant-space version counts a valid substring as soon as it reaches that substring’s last digit. If the task asks you to return the matching substrings, retain each divider’s position and account for the output size.

### Version 1 — List the runs, then add the smaller lengths

```java
import java.util.ArrayList;
import java.util.List;

public static int countBinarySubstringsByRuns(String s) {
    List<Integer> runs = new ArrayList<>();
    int start = 0;
    while (start < s.length()) {
        int end = start + 1;
        while (end < s.length() && s.charAt(end) == s.charAt(start)) {
            end++;
        }
        runs.add(end - start);
        start = end;
    }

    int answer = 0;
    for (int i = 1; i < runs.size(); i++) {
        answer += Math.min(runs.get(i - 1), runs.get(i));
    }
    return answer;
}
```

**Version 1 complexity.** `O(n)` time because the first pass visits each character and the second pass visits each run. `O(r)` auxiliary space for `r` runs, or `O(n)` when every digit alternates.

### Version 2 — Count at each ending position

At each position, ask **“Do I have enough characters on the left to match the characters I’ve taken on the right?”** The latest divider fixes where the right half starts. `currentGroupLength` is how many characters you **require** on the left, and `previousGroupLength` is how many are **available**. If available is at least required, the substring is uniquely determined. Start at index `1` because an answer needs at least two digits.

For `AAA | BBBB` (think `000 | 1111`), there are three characters available on the left throughout the right run.

| Right half so far | Required from the left | Check | New substring |
|---|---:|---|---|
| `B` | 1 | `3 >= 1` | `AB` |
| `BB` | 2 | `3 >= 2` | `AABB` |
| `BBB` | 3 | `3 >= 3` | `AAABBB` |
| `BBBB` | 4 | `3 >= 4` is false | — |

The three matches are counted as soon as they end. The fourth `B` would require a fourth `A` on the left.

```java
public int countBinarySubstrings(String s) {
    int previousGroupLength = 0;
    int currentGroupLength = 1;
    int validSubstringCount = 0;

    for (int i = 1; i < s.length(); i++) {
        char currentChar = s.charAt(i);
        char previousChar = s.charAt(i - 1);

        if (currentChar == previousChar) {
            // Extend the current consecutive group
            currentGroupLength++;
        } else {
            // Remember the completed group
            previousGroupLength = currentGroupLength;

            // Start a new group
            currentGroupLength = 1;
        }

        int availableCharacters = previousGroupLength;
        int requiredCharacters = currentGroupLength;
        // For AAA | BBBB, availableCharacters stays at 3.
        // requiredCharacters = 1 -> 3 >= 1 -> count AB
        // requiredCharacters = 2 -> 3 >= 2 -> count AABB
        // requiredCharacters = 3 -> 3 >= 3 -> count AAABBB
        // requiredCharacters = 4 -> 3 >= 4 is false -> count stays at 3
        if (availableCharacters >= requiredCharacters) {
            validSubstringCount++;
        }
    }

    return validSubstringCount;
}
```

**Version 2 complexity.** `O(n)` time and `O(1)` auxiliary space.

**Checks for both.** `"000110" → 3`, `"000" → 0`, and `"0101" → 3`. In `"0101"`, the three length-two occurrences count. The whole string crosses three dividers.

## 2062. Count Vowel Substrings

Easy · [LeetCode 2062](https://leetcode.com/problems/count-vowel-substrings-of-a-string/)

**Problem.** Count contiguous substrings that contain only lowercase vowels and include all five distinct vowels at least once. The input has at most 100 characters.

**Example.** `"baeioua" → 3` (`"aeiou"`, `"aeioua"`, `"eioua"`).

### How to derive it in an interview

1. **Notice.** A substring is determined by its start and end. With at most 100 characters there are at most 5,050 pairs to examine. A consonant makes every longer substring from that start invalid.
2. **Rule out.** Counting vowels alone gives a false positive for `"aaaaa"`. Track which distinct vowels you have seen.
3. **Build.** For each start, extend the end. Stop at a consonant. Record the current vowel in a five-element array. Once you have all five, add one to the answer for this end.
4. **Verify.** The array describes exactly `word[start..end]` so far. Each valid pair contributes once. If the next character is still a vowel, that longer substring also counts.

**Pattern.** Enumerate start and end with a fixed-size presence array.

### What to choose and what to skip

**What this reduces to and when to commit.** Count vowel-only ranges containing every vowel. The published bound makes a direct scan a good first answer.

**Where to save time.** Carry the five flags forward as the end moves. This lets you test a longer substring without scanning its prefix again.

**How I’d explain it aloud.** “I’ll try each start and extend until a consonant. I’ll record distinct vowels as I go and count each end that gives me all five. The string is short enough to check those pairs directly.”

**Trade-off.** The direct scan is easy to dry-run. For a larger input, use the two linear sliding-window passes in Version 2.

### Version 1 — Direct scan with five flags

```java
public static int countVowelSubstrings(String word) {
    int answer = 0;
    for (int start = 0; start < word.length(); start++) {
        boolean[] seen = new boolean[5];
        int distinct = 0;
        for (int end = start; end < word.length(); end++) {
            int vowel = "aeiou".indexOf(word.charAt(end));
            if (vowel < 0) {
                break;
            }
            if (!seen[vowel]) {
                seen[vowel] = true;
                distinct++;
            }
            if (distinct == 5) {
                answer++;
            }
        }
    }
    return answer;
}
```

**Version 1 complexity.** `O(n²)` time and `O(1)` auxiliary space. Each start uses five flags.

### Version 2 — Linear sliding windows

Count vowel-only substrings with at most five distinct vowels, then subtract the number with at most four. For a window satisfying the limit, all its suffixes satisfy it too, so add `right - left + 1`. Reset the window at every consonant.

```java
public static int countVowelSubstringsLinear(String word) {
    return countVowelWindowsAtMostDistinct(word, 5) - countVowelWindowsAtMostDistinct(word, 4);
}

private static int countVowelWindowsAtMostDistinct(String word, int limit) {
    Map<Character, Integer> frequencies = new HashMap<>();
    int answer = 0;
    int left = 0;
    for (int right = 0; right < word.length(); right++) {
        char current = word.charAt(right);
        if (!isVowel(current)) {
            frequencies.clear();
            left = right + 1;
            continue;
        }
        frequencies.merge(current, 1, Integer::sum);
        while (frequencies.size() > limit) {
            char removed = word.charAt(left++);
            frequencies.compute(removed, (ignored, count) -> count == 1 ? null : count - 1);
        }
        answer += right - left + 1;
    }
    return answer;
}

private static boolean isVowel(char value) {
    return value == 'a' || value == 'e' || value == 'i' || value == 'o' || value == 'u';
}
```

**Version 2 complexity.** `O(n)` time across both passes and `O(1)` auxiliary space because the frequency map has at most five keys.

**Checks.** `"aaaaa" → 0`, `"aeiouu" → 2`, and `"aeibou" → 0`. The last example has all five vowels across the full string, with a consonant between them.

## 2904. Shortest and Lexicographically Smallest Beautiful String

Medium · [LeetCode 2904](https://leetcode.com/problems/shortest-and-lexicographically-smallest-beautiful-string/)

**Problem.** Given a binary string and a positive `k`, return the shortest substring containing exactly `k` ones. Break length ties lexicographically and return `""` if there is no candidate.

**Example.** `s="11001011", k=3 → "1011"`. Among length-four substrings, only `"1011"` qualifies. For a tie, `s="1101011", k=3 → "1011"` beats `"1101"`.

### How to derive it in an interview

1. **Notice.** Translate the objective into a comparison rule. First minimize length, then compare lexicographically among equal-length candidates. A few ones close together can beat an earlier valid substring.
2. **Rule out.** Checking every substring by recounting its ones repeats work. For a fixed start, keep a running count. Once it reaches `k`, any later end would be longer for that same start, even if the added characters are all zeros.
3. **Build.** Enumerate starts and stop each scan at its kth one. Keep one best candidate and compare lengths before lexicographic order. The quadratic approach fits this problem’s small input bound. It also lets you reason about both tie rules directly.
4. **Verify.** The global winner must be among the shortest valid candidates for individual starts. Test `1101011` with `k=3`. Both `1101` and `1011` have length four, so `1011` wins on the tie-break.

**Pattern.** Substring enumeration.

### What to choose and what to skip

**What this reduces to and when to commit.** Optimization with two priorities under a small input bound. Commit to bounded enumeration once you prove that for each start only the first end reaching `k` can win.

**Where to save time.** Skip optimizing before checking the size bound. Skip sorting candidates or comparing lexicographically before length. If the input grows, tracking consecutive groups of `k` ones can reduce the candidate search. Tie comparison still needs separate analysis.

**How I’d explain it aloud.** “I’ll rank candidates by length first and lexicographic order second. For any start, the first time I reach `k` ones produces its shortest candidate. The bound is small, so I’ll enumerate those candidates and test an equal-length tie.”

**Trade-off.** Quadratic enumeration is simple and fits the given bound. Tracking the positions of ones reduces candidate generation to groups of consecutive ones when the input grows. Equal-length lexicographic comparisons can still be costly, so a faster candidate scan alone does not establish an overall linear bound.

### Java solution

```java
public static String shortestBeautifulSubstring(String s, int k) {
    if (k == 0) {
        return "";
    }
    String best = null;
    for (int left = 0; left < s.length(); left++) {
        int ones = 0;
        for (int right = left; right < s.length(); right++) {
            ones += s.charAt(right) == '1' ? 1 : 0;
            if (ones == k) {
                String candidate = s.substring(left, right + 1);
                if (best == null || candidate.length() < best.length()
                        || candidate.length() == best.length() && candidate.compareTo(best) < 0) {
                    best = candidate;
                }
                break;
            }
        }
    }
    return best == null ? "" : best;
}
```

**Complexity.** `O(n²)` time including substring copying and tie comparisons, since there is at most one candidate per start. `O(n)` peak extra space for live candidate and best strings.

**Checks.** Check fewer than `k` ones and equal-length candidates. Stop at the kth one for each start.

## 93. Restore IP Addresses

Medium · [LeetCode 93](https://leetcode.com/problems/restore-ip-addresses/)

**Problem.** Insert three dots into a digit string to produce every valid IPv4 address without changing digit order. Each of the four segments must be `0` through `255`. Multi-digit segments cannot start with zero.

**Example.** `"1010" → ["1.0.1.0"]`. `"0000" → ["0.0.0.0"]`.

### How to derive it in an interview

1. **Notice.** Think of placing three cuts, or equivalently choosing lengths for four segments. The digit order is fixed. At each position the only choices are one, two, or three digits.
2. **Rule out.** Making every cut combination and validating at the end works, but invalid prefixes cannot recover. A multi-digit segment beginning with zero and a segment already over 255 can be discarded immediately.
3. **Build.** Backtrack by selecting one segment, recursing on the remaining suffix, then removing that choice. If `p` segments remain, prune whenever the remaining digit count falls outside `[p, 3p]`.
4. **Verify.** The selected segments are valid and cover a contiguous prefix. Emit only when four segments consume the whole string. This is why `0000` has one answer and `00` can never be a single segment.

**Pattern.** Backtracking with pruning.

### What to choose and what to skip

**What this reduces to and when to commit.** Generate every valid placement of three dots, with bounded segment length. Commit to depth-four backtracking once your choices and the two segment rejection rules are explicit.

**Where to save time.** Skip DP that only counts whether a suffix can finish, since the output needs the actual addresses. Testing all cut triples is also valid. Pruning by remaining digits and segment validity keeps the search simple.

**How I’d explain it aloud.** “Each step picks one to three digits for the next segment. I’ll reject leading zeros in multi-digit segments and values above 255. If there are `p` segments left, I need between `p` and `3p` digits. I’ll emit only after four segments consume the whole input.”

**Trade-off.** Checking all three cut positions is easy to audit with such a small search. Backtracking prunes impossible lengths and invalid segments earlier and keeps validation local. If the output were only a count under generalized segment rules, a memoized count could avoid materializing results.

### Java solution

```java
public static List<String> restoreIpAddresses(String digits) {
    List<String> answer = new ArrayList<>();
    restoreIp(digits, 0, new ArrayList<>(), answer);
    return answer;
}

private static void restoreIp(String digits, int index, List<String> parts, List<String> answer) {
    int partsRemaining = 4 - parts.size();
    int charactersRemaining = digits.length() - index;
    if (charactersRemaining < partsRemaining || charactersRemaining > 3 * partsRemaining) {
        return;
    }
    if (parts.size() == 4) {
        answer.add(String.join(".", parts));
        return;
    }
    for (int length = 1; length <= 3 && index + length <= digits.length(); length++) {
        if (length > 1 && digits.charAt(index) == '0') {
            break;
        }
        String part = digits.substring(index, index + length);
        if (Integer.parseInt(part) > 255) {
            break;
        }
        parts.add(part);
        restoreIp(digits, index + length, parts, answer);
        parts.remove(parts.size() - 1);
    }
}
```

**Complexity.** Constant-size search bounded by `O(3⁴)` branches, `O(4)` recursion depth plus output. Segment parsing is bounded to three digits.

**Checks.** `"01"` is invalid as one segment. Stop extending a segment once it exceeds 255.

## 2008. Maximum Earnings From Taxi

Medium · [LeetCode 2008](https://leetcode.com/problems/maximum-earnings-from-taxi/)

**Problem.** A taxi travels forward along points `1` through `n`. Each ride `[start,end,tip]` earns `end-start+tip`. Carry at most one passenger at a time, with drop-off and next pickup allowed at the same point. Return the highest total earnings.

**Example.** `n=8, rides=[[1,4,2],[4,8,1],[2,8,3]] → 10`. The first two rides together beat the overlapping ride’s 9.

### How to derive it in an interview

1. **Notice.** The taxi moves only forward. When you reach point `x` without a passenger, your last action was either driving empty from `x - 1` or finishing a ride at `x`.
2. **Rule out.** Greedy earliest end can take a cheap short ride that blocks a valuable long one. Greedy highest individual reward can lose to several compatible rides. For example, rewards 5 and 5 on touching rides beat a conflicting ride worth 9.
3. **Build.** Define `best[x]` as the most money you can have at point `x` without a passenger. Start from `best[x - 1]`. For every ride `[start, x, tip]` ending here, compare that with `best[start] + (x - start + tip)`. Group rides by endpoint so each ride is examined once.
4. **Verify.** Every ride starts before it ends, so `best[start]` is already computed. It can include another ride that ends exactly at `start`, which is why touching rides are compatible.

**Pattern.** Dynamic programming over road points.

### What to choose and what to skip

**What this reduces to and when to commit.** Best earnings by the time you reach each point. With at most 100,000 points in this problem, use a `long[]` indexed by the road point and work left to right.

**Where to save time.** Use the endpoint as the bucket key and the start as the DP lookup. For the example, `best[4] = 5`. The ride from `4` to `8` adds `5`, so `best[8] = 10`, beating the alternative worth `9`.

**How I’d explain it aloud.** “At each point I’ll carry forward my best earnings or finish a ride. For a ride that ends here, I add its fare to the best amount I had at pickup. Every pickup is earlier on the road, so I already know that amount.”

**Trade-off.** Road-point DP fits the published bound. If coordinates grow very large and rides are sparse, use the ride-indexed DP in Version 2. It sorts by end and binary-searches the compatible prefix. Use `long` for total earnings in either version. The same sparse-interval idea applies to jobs with explicit profits. [Related weighted-job implementation](../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/WeightedIntervalScheduling.java)

### Version 1 — DP indexed by road point

```java
public static long maximumTaxiEarnings(int destination, int[][] rides) {
    Map<Integer, List<int[]>> ridesByEnd = new HashMap<>();
    for (int[] ride : rides) {
        ridesByEnd.computeIfAbsent(ride[1], ignored -> new ArrayList<>()).add(ride);
    }

    long[] best = new long[destination + 1];
    for (int point = 1; point <= destination; point++) {
        best[point] = best[point - 1];
        for (int[] ride : ridesByEnd.getOrDefault(point, List.of())) {
            int start = ride[0];
            long reward = (long) point - start + ride[2];
            best[point] = Math.max(best[point], best[start] + reward);
        }
    }
    return best[destination];
}
```

**Version 1 complexity.** `O(n+r)` expected time with hash buckets and `O(n+r)` auxiliary space for `n` road points and `r` rides.

### Version 2 — DP indexed by ride

`best[i]` is the maximum earnings using the first `i` rides in end-time order. For ride `i`, either keep `best[i]` or take its fare plus the best prefix whose ends are `<= start`. Search only indices before `i`. The code sorts the input array in place.

```java
public static long maximumTaxiEarningsByRide(int[][] rides) {
    Arrays.sort(rides, Comparator.comparingInt(ride -> ride[1]));
    int[] end = new int[rides.length];
    long[] best = new long[rides.length + 1];
    for (int i = 0; i < rides.length; i++) {
        end[i] = rides[i][1];
        int compatibleCount = upperBound(end, i, rides[i][0]);
        long earning = (long) rides[i][1] - rides[i][0] + rides[i][2];
        best[i + 1] = Math.max(best[i], best[compatibleCount] + earning);
    }
    return best[rides.length];
}

private static int upperBound(int[] values, int length, int target) {
    int left = 0;
    int right = length;
    while (left < right) {
        int middle = left + (right - left) / 2;
        if (values[middle] <= target) {
            left = middle + 1;
        } else {
            right = middle;
        }
    }
    return left;
}
```

**Version 2 complexity.** `O(r log r)` time and `O(r)` auxiliary space. The DP and binary search depend on the number of rides.

**Checks.** Take both touching rides in the example. Try two competing rides ending at the same point and a gap with no rides. Use `long` for a long chain of high-tip rides.

## 460. LFU Cache

Hard · [LeetCode 460](https://leetcode.com/problems/lfu-cache/)

**Problem.** Implement an LFU cache with `get` and `put`. A new key starts at frequency 1, and a hit or update increments frequency. On a full-cache insert, evict the least frequent key, breaking frequency ties by least recent use. Missing keys return `-1`. Aim for average constant-time operations.

**Example.** Capacity 2. `put(1,10)`, `put(2,20)`, `get(1) → 10`, `put(3,30)`, `get(2) → -1`. With no preceding `get(1)`, the same insert would evict key 1 on recency.

### How to derive it in an interview

1. **Notice.** Read eviction as a two-part ordering. Frequency comes first and recency breaks ties. Also spot that a successful get or an update moves a key from frequency `f` to exactly `f+1`.
2. **Rule out.** Scanning all keys on eviction is a simple baseline with linear cost. A heap can maintain the global ordering, but maintaining priority after hits adds logarithmic work. A single LRU list handles recency but loses frequency priority.
3. **Build.** Separate the two priorities. Use a map for values and frequencies. For each frequency keep an insertion-ordered set to find the oldest key and remove a known key quickly. On a hit, move the key to the back of the next bucket.
4. **Verify.** Keep the smallest nonempty frequency in `minimumFrequency`. If its last key is promoted, the key itself makes `f+1` nonempty. On a new insert the minimum resets to 1. Remove empty buckets to keep metadata bounded by capacity.

**Pattern.** Hash maps + frequency buckets.

### What to choose and what to skip

**What this reduces to and when to commit.** Eviction ordered by frequency, then by recency inside a tie. Commit to frequency buckets when you see that a hit raises one key’s frequency by exactly one and you need average constant-time operations.

**Where to save time.** Drop a single LRU list because recency alone chooses the wrong victim. Scanning on eviction is a baseline. An indexed heap adds update cost on hits. Leave out a balanced tree once you can maintain the smallest nonempty frequency from the permitted operations.

**How I’d explain it aloud.** “I’ll separate frequency from recency. A map tells me a key’s frequency, and each frequency bucket keeps its keys oldest first. A hit moves the key to the next bucket. If that empties the minimum bucket, the next one is now the minimum. New inserts reset it to one.”

**Trade-off.** Scanning for the victim is easier to implement and can suffice for a tiny cache, but eviction is linear in capacity. A heap buys logarithmic reprioritization. Frequency buckets meet the average constant-time target because promotion always advances by one. Empty-bucket cleanup keeps metadata tied to capacity.

### Java solution

```java
public static final class LFUCache {
    private final int capacity;
    private final Map<Integer, Integer> values = new HashMap<>();
    private final Map<Integer, Integer> frequencies = new HashMap<>();
    private final Map<Integer, LinkedHashSet<Integer>> keysByFrequency = new HashMap<>();
    private int minimumFrequency;

    public LFUCache(int capacity) {
        this.capacity = capacity;
    }

    public int get(int key) {
        if (!values.containsKey(key)) {
            return -1;
        }
        promote(key);
        return values.get(key);
    }

    public void put(int key, int value) {
        if (capacity == 0) {
            return;
        }
        if (values.containsKey(key)) {
            values.put(key, value);
            promote(key);
            return;
        }
        if (values.size() == capacity) {
            LinkedHashSet<Integer> leastFrequent = keysByFrequency.get(minimumFrequency);
            int evicted = leastFrequent.iterator().next();
            leastFrequent.remove(evicted);
            values.remove(evicted);
            frequencies.remove(evicted);
        }
        values.put(key, value);
        frequencies.put(key, 1);
        keysByFrequency.computeIfAbsent(1, ignored -> new LinkedHashSet<>()).add(key);
        minimumFrequency = 1;
    }

    private void promote(int key) {
        int frequency = frequencies.get(key);
        LinkedHashSet<Integer> oldBucket = keysByFrequency.get(frequency);
        oldBucket.remove(key);
        if (frequency == minimumFrequency && oldBucket.isEmpty()) {
            minimumFrequency++;
        }
        int next = frequency + 1;
        frequencies.put(key, next);
        keysByFrequency.computeIfAbsent(next, ignored -> new LinkedHashSet<>()).add(key);
    }
}
```

**Complexity.** Average `O(1)` per operation, `O(capacity)` space with empty frequency buckets removed.

**Checks.** Update counts as a use. Remove empty buckets on both promotion and eviction so metadata cannot grow with the number of operations.

## Additional Java drills

Use these seven drills for extra pattern practice. The Core 10 and Stretch 9 above are the 19 problems from the screenshot.

### Find the Safest Path in a Grid

Find the largest minimum distance from a thief along any path from the top-left to the bottom-right. Both versions start with a multi-source BFS that labels each cell with its distance from the nearest thief. Use the shared helper with either Java version below.

#### Shared Java helper — distance from the nearest thief

```java
private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

private static int[][] nearestThiefDistances(List<List<Integer>> grid) {
    int size = grid.size();
    int[][] distance = new int[size][size];
    for (int[] row : distance) {
        Arrays.fill(row, -1);
    }
    Deque<int[]> queue = new ArrayDeque<>();
    for (int row = 0; row < size; row++) {
        for (int column = 0; column < size; column++) {
            if (grid.get(row).get(column) == 1) {
                distance[row][column] = 0;
                queue.addLast(new int[]{row, column});
            }
        }
    }
    while (!queue.isEmpty()) {
        int[] current = queue.removeFirst();
        for (int[] direction : DIRECTIONS) {
            int row = current[0] + direction[0];
            int column = current[1] + direction[1];
            if (row >= 0 && row < size && column >= 0 && column < size && distance[row][column] == -1) {
                distance[row][column] = distance[current[0]][current[1]] + 1;
                queue.addLast(new int[]{row, column});
            }
        }
    }
    return distance;
}
```

#### Version 1 — Binary search and ordinary BFS

For a candidate threshold, BFS can enter only cells at distance `>= threshold`. If BFS can reach the destination, every lower threshold is also feasible. Search for the largest feasible threshold. The endpoint distances give an upper bound.

```java
public static int maximumSafenessFactorByThreshold(List<List<Integer>> grid) {
    int[][] distance = nearestThiefDistances(grid);
    int last = grid.size() - 1;
    int low = 0;
    int high = Math.min(distance[0][0], distance[last][last]);

    while (low < high) {
        int threshold = low + (high - low + 1) / 2;
        if (canReachAtSafeness(distance, threshold)) {
            low = threshold;
        } else {
            high = threshold - 1;
        }
    }
    return low;
}

private static boolean canReachAtSafeness(int[][] distance, int threshold) {
    int size = distance.length;
    if (distance[0][0] < threshold || distance[size - 1][size - 1] < threshold) {
        return false;
    }

    boolean[][] visited = new boolean[size][size];
    Deque<int[]> queue = new ArrayDeque<>();
    visited[0][0] = true;
    queue.addLast(new int[]{0, 0});
    while (!queue.isEmpty()) {
        int[] current = queue.removeFirst();
        if (current[0] == size - 1 && current[1] == size - 1) {
            return true;
        }
        for (int[] direction : DIRECTIONS) {
            int row = current[0] + direction[0];
            int column = current[1] + direction[1];
            if (row >= 0 && row < size && column >= 0 && column < size
                    && !visited[row][column] && distance[row][column] >= threshold) {
                visited[row][column] = true;
                queue.addLast(new int[]{row, column});
            }
        }
    }
    return false;
}
```

**Version 1 complexity.** `O(n² log(n+1))` time and `O(n²)` auxiliary space for an `n × n` grid. Each feasibility check visits at most `n²` cells.

#### Version 2 — Max-heap over path safeness

Each cell records the best bottleneck seen so far. Extending a path to a neighbor changes its score to the minimum of the current score and that neighbor’s distance from a thief. Explore the highest score first. When the destination comes out of the heap with its best score, return it.

```java
public static int maximumSafenessFactor(List<List<Integer>> grid) {
    int size = grid.size();
    int[][] distance = nearestThiefDistances(grid);
    int[][] best = new int[size][size];
    for (int[] row : best) {
        Arrays.fill(row, -1);
    }
    PriorityQueue<int[]> widestFirst = new PriorityQueue<>((left, right) -> Integer.compare(right[0], left[0]));
    best[0][0] = distance[0][0];
    widestFirst.offer(new int[]{best[0][0], 0, 0});
    while (!widestFirst.isEmpty()) {
        int[] current = widestFirst.poll();
        int safeness = current[0];
        int currentRow = current[1];
        int currentColumn = current[2];
        if (safeness != best[currentRow][currentColumn]) {
            continue;
        }
        if (currentRow == size - 1 && currentColumn == size - 1) {
            return safeness;
        }
        for (int[] direction : DIRECTIONS) {
            int row = currentRow + direction[0];
            int column = currentColumn + direction[1];
            if (row < 0 || row >= size || column < 0 || column >= size) {
                continue;
            }
            int candidate = Math.min(safeness, distance[row][column]);
            if (candidate > best[row][column]) {
                best[row][column] = candidate;
                widestFirst.offer(new int[]{candidate, row, column});
            }
        }
    }
    return 0;
}
```

**Version 2 complexity.** `O(n² log(n+1))` time and `O(n²)` auxiliary space. The grid has a constant number of edges per cell.

**Checks for both.** A thief at either endpoint forces `0`. A one-cell grid containing a thief also returns `0`. Test a grid with two routes whose minimum distances differ.

### Longest substring with a per-character limit

Return the longest substring in which each character occurs at most `k` times. Maintain counts in a sliding window and shrink only while the newly added character exceeds the limit.

```java
public static String longestSubstringWithCharacterLimit(String s, int k) {
    if (k <= 0 || s.isEmpty()) {
        return "";
    }
    Map<Character, Integer> frequencies = new HashMap<>();
    int left = 0;
    int bestStart = 0;
    int bestLength = 0;
    for (int right = 0; right < s.length(); right++) {
        char added = s.charAt(right);
        frequencies.merge(added, 1, Integer::sum);
        while (frequencies.get(added) > k) {
            char removed = s.charAt(left++);
            frequencies.compute(removed, (ignored, count) -> count == 1 ? null : count - 1);
        }
        int length = right - left + 1;
        if (length > bestLength) {
            bestLength = length;
            bestStart = left;
        }
    }
    return s.substring(bestStart, bestStart + bestLength);
}
```

### LCM of permutation cycle lengths

Find the least common multiple of all cycle lengths modulo `1_000_000_007`. The input is a permutation of `1..n`. Factor each length and keep the largest exponent of each prime before multiplying modulo the target.

```java
private static final long MOD = 1_000_000_007L;

public static long permutationCycleLcmModulo(int[] permutation) {
    boolean[] visited = new boolean[permutation.length];
    Map<Integer, Integer> maximumPrimeExponent = new HashMap<>();
    for (int start = 0; start < permutation.length; start++) {
        if (visited[start]) {
            continue;
        }
        int length = 0;
        int current = start;
        while (!visited[current]) {
            visited[current] = true;
            int next = permutation[current];
            if (next < 1 || next > permutation.length) {
                throw new IllegalArgumentException("permutation values must be in [1,n]");
            }
            current = next - 1;
            length++;
        }
        factorIntoMaximumExponents(length, maximumPrimeExponent);
    }
    long answer = 1;
    for (Map.Entry<Integer, Integer> factor : maximumPrimeExponent.entrySet()) {
        answer = answer * modularPower(factor.getKey(), factor.getValue()) % MOD;
    }
    return answer;
}

private static void factorIntoMaximumExponents(int value, Map<Integer, Integer> maximumPrimeExponent) {
    for (int prime = 2; prime * prime <= value; prime++) {
        int exponent = 0;
        while (value % prime == 0) {
            value /= prime;
            exponent++;
        }
        if (exponent > 0) {
            maximumPrimeExponent.merge(prime, exponent, Math::max);
        }
    }
    if (value > 1) {
        maximumPrimeExponent.merge(value, 1, Math::max);
    }
}

private static long modularPower(long base, int exponent) {
    long answer = 1;
    while (exponent > 0) {
        if ((exponent & 1) == 1) {
            answer = answer * base % MOD;
        }
        base = base * base % MOD;
        exponent >>= 1;
    }
    return answer;
}
```

### Binary search

Find the index of a target in a sorted array, or return `-1`. Maintain inclusive bounds and exclude the midpoint on each mismatch.

**Java entry point.** `BinarySearchOptimal.search`. [BinarySearch.java](../../src/main/java/org/chijai/day2/session1/BinarySearch.java)

### Longest Common Prefix

Find the prefix shared by every input string. The linked trie walks down a single-child path and stops at a word ending or branch. For a one-off query, shrinking a candidate prefix by scanning the input is a simpler alternative.

**Java entry point.** `LongestCommonPrefix.longestCommonPrefix`. [TriePrefix.java](../../src/main/java/org/chijai/day10/session1/trie/TriePrefix.java)

### Missing Number

Given distinct values from `0..n` with one missing, XOR the expected and actual values so matching pairs cancel.

**Java entry point.** `MissingNumber.missingNumber`. [MissingNumber.java](../../src/main/java/org/chijai/day10/session2/MissingNumber.java)

### Maximum Subarray

On a nonempty array, track the best sum ending at this index and the best sum seen so far. Initialize from the first value so all-negative input works.

**Java entry point.** `Optimal.maxSubArray`. [KadaneMaxSubArray.java](../../src/main/java/org/chijai/day9/dp/session1/KadaneMaxSubArray.java)
