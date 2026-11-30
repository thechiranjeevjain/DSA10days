# Mixed assessment practice labs

Start with **Lab A**. Close the walkthrough, derive pick-or-skip from the two prompts, and write the small brute-force oracle before optimizing. For an interview tomorrow, use the [emergency sequence](#emergency-sequence).

The six prompts are reconstructed from the 90-minute assessment handoff. They are study inputs. The final assessment score and hidden-test outcomes are unknown. Java uses release 17. The SQL lab runs on SQLite with exact cents and includes a MySQL 8 reference query.

## Master index

| Priority and prerequisite | Problem family | Source and tests | What you must produce cold |
| --- | --- | --- | --- |
| 1 · Recursion and array bounds | [A · Lifting Weights and Maximize CPU Usage](#lab-a-subset-capacity) | [Core Java](../../../src/main/java/org/chijai/day9/dp/session2/SubsetCapacity.java) · [Variants](../../../src/main/java/org/chijai/day9/dp/session2/SubsetVariations.java) · [Tests](../../../src/test/java/org/chijai/day9/dp/session2/SubsetCapacityTest.java) | Shared solver for both wrappers, monotone pairing proof, one signed or cardinality mutation. |
| 2 · Sorted insertion boundaries | [B · Team Formation 3](#lab-b-team-formation) | [Java](../../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/TeamFormation.java) · [Boundary helper](../../../src/main/java/org/chijai/patterns/binarysearch/BinarySearchPatternLab.java) · [Tests](../../../src/test/java/org/chijai/day1/Arrays/session4/Intervals/TeamFormationTest.java) | Correctly separate leader overlap, common presence and transitively connected components. |
| 3 · Map and deque | [C · Message Delivery System](#lab-c-message-delivery) | [Java](../../../src/main/java/org/chijai/design/lld/MessageDelivery.java) · [Tests](../../../src/test/java/org/chijai/design/lld/MessageDeliveryTest.java) | Inclusive cooldown, no timestamp update on rejection, bounded expiry and one atomicity defense. |
| 4 · HTTP and structured reads | [D · Top Rated Food Outlets](#lab-d-rest-outlets) | [Java](../../../src/main/java/org/chijai/design/lld/TopRatedFoodOutlets.java) · [Tests](../../../src/test/java/org/chijai/design/lld/TopRatedFoodOutletsTest.java) · [Page 1](../../../src/test/resources/mastery/outlets/page-1.json) · [Page 2](../../../src/test/resources/mastery/outlets/page-2.json) · [Page 3](../../../src/test/resources/mastery/outlets/page-3.json) | Parse unknown page count, preserve all ties and surface a page failure. |
| 5 · Joins and grouping | [E · Detecting Unusual Product Price Changes](#lab-e-sql-price-changes) | [Queries](../../../sql/price-history/queries.sql) · [Schema](../../../sql/price-history/schema.sql) · [Data](../../../sql/price-history/fixtures.sql) · [Mutations](../../../sql/price-history/variations.sql) · [MySQL](../../../sql/price-history/mysql-window.sql) · [Verifier](../../../sql/price-history/verify.py) | Identify latest by date, compute history average before filtering, defend tie and rounding policies. |

[Study sequences](#study-sequences) · [Run tests](#run-the-labs) · [Question bank](#interview-question-bank) · [Coding drills](#coding-exercises) · [Timed mocks](#timed-mocks) · [Implementation report](#implementation-report)

## Run the labs

Run from the DSA10days repository root. Maven uses Java 17 here. The assessment profile has its own output under `target/assessment-mastery`.

```powershell
mvn -B -Passessment-mastery test
mvn -B -Passessment-mastery '-Dtest=TeamFormationTest' test
mvn -B -Passessment-mastery '-Dmastery.perf=true' test
py -3 sql/price-history/verify.py --explain
```

On macOS/Linux use `python3` instead of `py -3`. Use `mvn -o` after dependencies are locally cached. Java tests use fixture pages and a JDK loopback server. The SQL verifier creates in-memory databases and prints expected currency with two decimal digits while retaining numeric comparison in the queries. For the timed exams, copy the [Java starter](mocks/MockStarter.java) and [SQL starter](../../../sql/price-history/mocks/starter.sql) to scratch space. Afterward run [the Java mock checks](../../../src/test/java/org/chijai/practice/MockExamTest.java) through Maven and the SQL harness.

## Study sequences

Use **attempt → explain → compare → break → mutate → retest**. Start each session with a five-minute blank-recall of yesterday’s failure and end by logging the next unseen variant. Check a row when the evidence column has been met in a closed-book attempt.

### Emergency sequence

| Minutes | Work | Evidence |
| ---: | --- | --- |
| 25 | Solve both [subset prompts](#lab-a-subset-capacity) through one method. Compare against exhaustive small cases. | Explain why capacity and n rule out dense DP and brute at full bounds. |
| 20 | Write [Team Formation](#lab-b-team-formation) including upper/lower bounds. | Trace the touching chain and one int-limit input. |
| 15 | Implement [message delivery](#lab-c-message-delivery). | Defend strict gap and show T,F,F,T with time 1,3,6,7. |
| 25 | Recreate [paged GET and ties](#lab-d-rest-outlets) from the response fields. | Trace two pages with growing max and a later failure. |
| 25 | Write [two SQL forms](#lab-e-sql-price-changes). | Predict the half-cent case and exactly-50% case before running. |
| 10 | Take five questions in the [question bank](#interview-question-bank), one per family. | Score initial explanation and name one weak pattern. |

### Seven-day crash route

| Done | Day and budget | Work | Exit evidence |
| --- | --- | --- | --- |
| ☐ | 1 · 130 min | A, 35 min subset selection/oracle, 45 min recursion–memo–DP, 35 min wrong approaches, 15 min journal. | Code recursion and descending DP from blank and break upward iteration with [4],8. |
| ☐ | 2 · 140 min | A, 45 min both prompts, 40 min MITM variants, 35 min signed or exactly K, 20 min verify. | Re-create either pairing in 20 min, prove no skipped legal optimum and match seed 1703 suite. |
| ☐ | 3 · 130 min | B, 35 min rank search, 45 min Team Formation, 35 min three objectives, 15 min journal. | Code in 20 min and pass duplicate, touching and MaxInt regressions. |
| ☐ | 4 · 130 min | C, 25 min map, 35 min expiry, 45 min scope/admission/replay, 25 min contention trace. | Independently pass original and three variations, explain barriers and durability. |
| ☐ | 5 · 135 min | D, 35 min Java transport, 40 min parser and paging, 40 min filtered count/ties, 20 min failures. | Return [D,F,H] offline with calls 1,2,3 and fail on page 2 when injected. |
| ☐ | 6 · 150 min | E, 50 min original in three forms, 50 min five follow-up queries, 30 min ties/rounding, 20 min plans. | Match expected rows for three forms and correctly explain independent oracle. |
| ☐ | 7 · 175 min | Take [Mock 1](#mock-1) in 90 min, 60 min [grilling](#face-to-face-grilling), 25 min root-cause audit. | Time, points, failed input, fix and retest date written down. |

### Fourteen-day full route

| Done | Day and budget | Work and evidence |
| --- | --- | --- |
| ☐ | 1 · 130 min | A. 35 recursion tree, 45 oracle and five samples, 30 greedy/contiguity counterexamples, 20 audit. Explain why index plus residual is sufficient. |
| ☐ | 2 · 140 min | A. 45 memo and dense, 35 sparse/bitset, 40 compare to oracle, 20 audit. Run fixed-seed agreement and state when each implementation blows its budget. |
| ☐ | 3 · 145 min | A. 45 split derivation, 45 two-pointer/binary-search versions, 35 overflow/size run, 20 oral. Code one variant in 20 min. |
| ☐ | 4 · 145 min | A. 40 actual indices, 45 signed/count/cardinality, 35 mini-exam, 25 debug. Prove one changed objective from scratch. |
| ☐ | 5 · 130 min | B. 40 merge/insert/greedy, 35 rooms/connected, 35 touching and nesting, 20 oral. Produce one case with all three output differences. |
| ☐ | 6 · 130 min | B. 45 exact/lower/upper, 40 range frequency and answer-search, 25 duplicates/extrema, 20 audit. Explain half-open loop and return n. |
| ☐ | 7 · 145 min | B. 50 original + sweeps/compression, 40 half-open/members, 35 differential, 20 boundary defense. Reproduce debugging case before and after the correction. |
| ☐ | 8 · 130 min | C. 35 original, 35 queue expiry, 40 per-scope/at-most-L, 20 audit. Predict each output at cutoff and nonchronological batch. |
| ☐ | 9 · 140 min | C. 40 barrier race, 40 clock/time policy, 40 durable payment replay, 20 verification. Draw two crash windows with explicit outputs and persistence state. |
| ☐ | 10 · 135 min | D. 45 URI → handler → parsing, 50 sequential max/ties, 25 verify, 15 recall. Code a new fixture from blank. |
| ☐ | 11 · 140 min | D. 45 cutoff or ranking, 40 HTTP failure/timeout policy, 35 bounded concurrency sketch, 20 audit. Review page 2 failure end-to-end. |
| ☐ | 12 · 140 min | E. 45 latest/average roles, 45 write self/aggregate/scalar versions, 30 decimal cases, 20 run verifier. Explain tie policy before writing SQL. |
| ☐ | 13 · 150 min | E. 45 window/conditional versions, 45 five mutations, 35 EXPLAIN, 25 audit. Demonstrate ROWS versus calendar semantics on a gap. |
| ☐ | 14 · 180 min | Select unseen [Mock 2](#mock-2) or [Mock 3](#mock-3) (90), face-to-face (60), corrections (30). Grade with all failures and independent repeat dates. |

## Face-to-face grilling

Ask one question at a time. Begin with the contract and a realistic counterexample, ask for brute force and bottleneck, then require working code or SQL, proof, bounds and one failing regression. Change one assumption after the candidate has a baseline. Give a directional hint first, then a concept hint, then a structural hint only after another attempt. Record the hint and time to first explanation.

A 60-minute practice allocation is 10 min each for subset, intervals and admission, 12 for paginated reads, 12 for SQL, 6 for the outcome. Score each family on contract 10, brute force 10, bottleneck 10, optimized derivation 15, independent code 20, line-by-line defense 10, cost 5, edge tests 10 and unfamiliar mutation 10. Target ≥90/100 locally with working code, invariant, tests and a mutation answered without hints. Use a different prompt 1–3 days later and again after a week.

## Error journal

| Type | Failing input / symptom | Incorrect belief and correction | Retest |
| --- | --- | --- | --- |
| Reported Team Formation attempt | Five-interval sample expects 4 | Started-after is suffix count. Missing `n -` subtracted the prefix. Test rank output per leader. | TeamFormationTest |
| Training case | Closed touching pair expects 2 | Half-open bound was applied to closed input. Use starts ≤ end and ends < start. | TeamFormationTest |
| Training case | Original pairs [1,10],[3,5],[7,8] | Independently sorted endpoint copies do counts only. Preserve real pairs for leader queries. | TeamFormationTest |
| Training case | [4,8,5,9], capacity 20 gives 18 | Prefix/suffix scans exclude internal omissions. Use full subset model. | SubsetCapacityTest |
| Training case | [1,3,6,7] gap rule | Reject leaves successful state unchanged. Use > k. | MessageDeliveryTest |
| Training case | Page 2 has a larger maximum | First-page seed is 1; BodyHandler converts body to String; status and body are separate. | TopRatedFoodOutletsTest |
| Training case | Current 100 after old 500 | Latest ≠ max. Separate selected latest from all history in the average. | SQL verifier |
| Implementation verification | Mock 2 second score level has two brand A products | Both 107 and 110 score 8000; the first expected list omitted one tie. Retain both in verifier. | SQL mock2 |

For a real miss record date, problem, attempted approach, start and finish time, input, expected, actual, mistaken assumption, cause, fix, regression, hints, score and next independent attempt.

## Related practice

The topic links below are transfer exercises. Use the named local example when present. Start each problem by asking what changed about the objective or constraint. Keep tie and boundary conventions explicit.

### Subset and knapsack

| Practice | Local source | Transfer cue |
| --- | --- | --- |
| [78 · Subsets](https://leetcode.com/problems/subsets/) | [Java](../../../src/main/java/org/chijai/day11/backtracking/session1/Subsets.java) | Enumerate all selections and account for output size. |
| [90 · Subsets II](https://leetcode.com/problems/subsets-ii/) | [Java](../../../src/main/java/org/chijai/day11/backtracking/session1/Subsets.java) | Sort and skip duplicate values at one recursion depth. |
| [39 · Combination Sum](https://leetcode.com/problems/combination-sum/) | [Java](../../../src/main/java/org/chijai/day11/backtracking/session1/CombinationSum.java) | Keep nondecreasing indices and allow reuse at the chosen index. |
| [40 · Combination Sum II](https://leetcode.com/problems/combination-sum-ii/) | [Java](../../../src/main/java/org/chijai/day11/backtracking/session1/CombinationSum.java) | Advance index after a pick and suppress same-depth duplicates. |
| [416 · Partition Equal Subset Sum](https://leetcode.com/problems/partition-equal-subset-sum/) | [Java](../../../src/main/java/org/chijai/day9/dp/session2/PartitionEqualSubsetSum.java) | Require even total and reach exactly half. |
| [494 · Target Sum](https://leetcode.com/problems/target-sum/) | — | Count sign assignments, preserving zero multiplicity. Reduce to subset counting only under the positive/nonnegative assumptions. |
| [1049 · Last Stone Weight II](https://leetcode.com/problems/last-stone-weight-ii/) | [Java](../../../src/main/java/org/chijai/day9/dp/session2/SubsetVariations.java) | Minimize complementary partition gap. Reuse minimumPartitionDifference. |
| [322 · Coin Change](https://leetcode.com/problems/coin-change/) | [Java](../../../src/main/java/org/chijai/day9/dp/session2/CoinChange.java) | Minimize number of coins with unlimited reuse. |
| [518 · Coin Change II](https://leetcode.com/problems/coin-change-ii/) | [Java](../../../src/main/java/org/chijai/day9/dp/session2/CoinChange.java) | Count unordered combinations by looping coins outside amounts. |
| [1755 · Closest Subsequence Sum](https://leetcode.com/problems/closest-subsequence-sum/) | [Java](../../../src/main/java/org/chijai/day9/dp/session2/SubsetVariations.java) | Check both nearest complementary sums, including overshoots. |
| [2035 · Partition Array to Minimize Sum Difference](https://leetcode.com/problems/partition-array-into-two-arrays-to-minimize-sum-difference/) | — | Split into equal-cardinality groups with signed values and minimize partition difference. Combine popcount with nearest-sum search. |

### Intervals and binary search

| Practice | Local source | Transfer cue |
| --- | --- | --- |
| [704 · Binary Search](https://leetcode.com/problems/binary-search/) | [Java](../../../src/main/java/org/chijai/day2/session1/BinarySearch.java) | Return an exact match or a sentinel. |
| [35 · Search Insert Position](https://leetcode.com/problems/search-insert-position/) | [Java](../../../src/main/java/org/chijai/day2/session1/SearchRange.java) | Insertion position is the first value ≥ target. |
| [34 · First and Last Position](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/) | [Java](../../../src/main/java/org/chijai/day2/session1/SearchRange.java) | Target frequency is upper−lower. Last index is upper−1 if present. |
| [56 · Merge Intervals](https://leetcode.com/problems/merge-intervals/) | [Java](../../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/IntervalSortByStart.java) | Merge ranges after sorting by start. |
| [57 · Insert Interval](https://leetcode.com/problems/insert-interval/) | [Java](../../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/IntervalSortByStart.java) | Three groups around the inserted range: before, overlapping, after. |
| [435 · Non-overlapping Intervals](https://leetcode.com/problems/non-overlapping-intervals/) | [Java](../../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/IntervalGreedyByEnd.java) | Maximize kept intervals by choosing earliest end. |
| [252 · Meeting Rooms](https://leetcode.com/problems/meeting-rooms/) | [Java](../../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/IntervalSortByStart.java) | Find pair conflicts under the problem’s endpoint semantics. |
| [253 · Meeting Rooms II](https://leetcode.com/problems/meeting-rooms-ii/) | [Java](../../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/IntervalActiveMinHeap.java) | Count concurrent rooms or track a free room using end times. |
| [986 · Interval List Intersections](https://leetcode.com/problems/interval-list-intersections/) | — | Emit each valid max-start/min-end intersection and advance earlier end. |
| [452 · Minimum Number of Arrows](https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/) | [Java](../../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/IntervalGreedyByEnd.java) | Pick a right endpoint to cover every compatible balloon in a group. |
| [2251 · Number of Flowers in Full Bloom](https://leetcode.com/problems/number-of-flowers-in-full-bloom/) | [Java](../../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/TeamFormation.java) | Use the same two boundary primitives at a point; the local file is a related lab. |
| [875 · Koko Eating Bananas](https://leetcode.com/problems/koko-eating-bananas/) | [Java](../../../src/main/java/org/chijai/day2/session2/KokoBananas.java) | Binary-search speed using a monotone count of required hours. |
| [1011 · Capacity to Ship Packages](https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/) | [Java](../../../src/main/java/org/chijai/day2/session2/KokoBananas.java) | Binary-search ship capacity and greedily count days. |
| [410 · Split Array Largest Sum](https://leetcode.com/problems/split-array-largest-sum/) | [Java](../../../src/main/java/org/chijai/day2/session2/KokoBananas.java) | For nonnegative inputs binary-search max allowed subarray sum. |

### Maps, queues and cache state

| Practice | Local source | Transfer cue |
| --- | --- | --- |
| [217 · Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | [Java](../../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) | HashSet detects duplicate values anywhere. |
| [219 · Contains Duplicate II](https://leetcode.com/problems/contains-duplicate-ii/) | — | Retain last index or a bounded set, measuring index gap instead of time. |
| [359 · Logger Rate Limiter](https://leetcode.com/problems/logger-rate-limiter/) | [Java](../../../src/main/java/org/chijai/design/lld/LoggerRateLimiterV4.java) | Re-read the allowed-at-cutoff rule before adapting inclusive delivery. |
| [362 · Design Hit Counter](https://leetcode.com/problems/design-hit-counter/) | [Java](../../../src/main/java/org/chijai/design/lld/DesignHitCounter.java) | Count events within a declared time window. |
| [933 · Number of Recent Calls](https://leetcode.com/problems/number-of-recent-calls/) | — | Enqueue every ping and remove timestamps strictly outside the range. |
| [981 · Time Based Key-Value Store](https://leetcode.com/problems/time-based-key-value-store/) | [Java](../../../src/main/java/org/chijai/day2/session3/TimeBasedKeyValueStore.java) | Find last write at or before a timestamp, separately per key. |
| [146 · LRU Cache](https://leetcode.com/problems/lru-cache/) | [Java](../../../src/main/java/org/chijai/day4/LinkedList/session3/LruCache.java) | Hash map and list keep recency updates constant time. |
| [460 · LFU Cache](https://leetcode.com/problems/lfu-cache/) | [Java](../../../src/main/java/org/chijai/revision/MixedDsaPracticeSolutions.java) | Track frequency groups and recency within a group. |

### SQL

| Practice | Local source | Transfer cue |
| --- | --- | --- |
| [176 · Second Highest Salary](https://leetcode.com/problems/second-highest-salary/) | [Related SQL](../../../sql/price-history/variations.sql) | Return one row even when the second distinct value is absent. |
| [177 · Nth Highest Salary](https://leetcode.com/problems/nth-highest-salary/) | [Related SQL](../../../sql/price-history/variations.sql) | Parameterize ordinal and define duplicate and absent result policy. |
| [178 · Rank Scores](https://leetcode.com/problems/rank-scores/) | [Related SQL](../../../sql/price-history/variations.sql) | Assign uninterrupted ranks to equal scores with DENSE_RANK. |
| [180 · Consecutive Numbers](https://leetcode.com/problems/consecutive-numbers/) | [Related SQL](../../../sql/price-history/variations.sql) | Determine whether consecutiveness requires contiguous IDs or neighboring rows. |
| [184 · Department Highest Salary](https://leetcode.com/problems/department-highest-salary/) | [Related SQL](../../../sql/price-history/variations.sql) | Return all top salaries within each department. |
| [185 · Department Top Three Salaries](https://leetcode.com/problems/department-top-three-salaries/) | [Related SQL](../../../sql/price-history/variations.sql) | Choose top three distinct salary levels and retain peers. |
| [197 · Rising Temperature](https://leetcode.com/problems/rising-temperature/) | [Related SQL](../../../sql/price-history/variations.sql) | Join exactly the previous calendar date, not merely the preceding row. |
| [1321 · Restaurant Growth](https://leetcode.com/problems/restaurant-growth/) | [Related SQL](../../../sql/price-history/variations.sql) | Aggregate to one row per day before a seven-day window. |
| [1164 · Product Price at a Given Date](https://leetcode.com/problems/product-price-at-a-given-date/) | [Related SQL](../../../sql/price-history/variations.sql) | Find latest price as of a date and define fallback for products without a prior price. |

### Backend references

| Need | Open |
| --- | --- |
| Compare exact rolling-window admission with a token bucket | [Java token-bucket lab](../../../src/main/java/org/chijai/design/lld/DesignTokenBucketRateLimiter.java) · [Delivery answers](#interview-answer-bank) |
| Compare DTO and transport boundaries, failure handling and rate-limiting placement | [Java API integration lab](../../../src/main/java/org/chijai/design/lld/ApiIntegrationExample.java) · [Outlets lab](#lab-d-rest-outlets) |
| Reuse a real Spring endpoint and controller test for a scoped admission wrapper | [Booking controller](../../../../../Booking/src/main/java/org/chijai/booking/controller/HotelController.java) · [Booking controller test](../../../../../Booking/src/test/java/org/chijai/booking/HotelControllerTest.java) |
| Optional timed practice | [HackerRank skill verification](https://www.hackerrank.com/skills-verification) · [REST API practice](https://www.hackerrank.com/skills-verification/rest_api_intermediate) · [SQL practice](https://www.hackerrank.com/domains/sql) · [LeetCode contests](https://leetcode.com/contest/) |

Spring/Redis persistence and a distributed deployment are design follow-ups. Start with a real controller test and fake the adapter locally. For time limits, choose whether a fixed window, exact rolling log, weighted sliding counter, token bucket or leaky bucket fits the contract, then test a boundary burst. For a downstream read, count failures and retry budget before adding a circuit breaker. Prefer a bounded open/half-open policy and test recovery with a fake clock. Every service or tenant scope needs a distinct budget key. Production workload and dependencies are separate from the runnable assessment profile.

## Lab A. Subset capacity

[Source](../../../src/main/java/org/chijai/day9/dp/session2/SubsetCapacity.java) · [Runnable variants](../../../src/main/java/org/chijai/day9/dp/session2/SubsetVariations.java) · [JUnit](../../../src/test/java/org/chijai/day9/dp/session2/SubsetCapacityTest.java) · [Blank-editor exercises](#coding-exercises) · [Defend your answer](#interview-question-bank)

### Contracts

| Original | Java starter | Input and output | Examples |
| --- | --- | --- | --- |
| Lifting Weights | `int weightCapacity(List<Integer> weights, int maxCapacity)` | Select plates once to maximize their total weight within barbell capacity. Return the weight. | `[7,1,5,6,2], 7 → 7`; `[4,8,5,9], 20 → 18` |
| Maximize CPU Usage | `int maximizeCPU(List<Integer> requirements, int processingCapacity)` | Select tasks once, in any order, to maximize total requirements within CPU capacity. Return the total. | `[15,12,3,7,8], 18 → 18`; `[2,9,7], 15 → 11`; `[7,6,9,11], 25 → 24` |

Each has 1–42 items, positive values and capacity up to 10⁹. Equal values at different indices are distinct items. Empty choice yields zero. These methods accept any ordinary List implementation, including LinkedList.

### Derive it

For each index choose a binary variable xᵢ. Maximize Σ aᵢxᵢ subject to Σ aᵢxᵢ ≤ C. A legal choice can skip an interior item. `[4,8,5,9]` with capacity 20 chooses 4,5,9. A heaviest-first policy on `[8,6,4], C=10` picks 8 and gets stranded, while 6+4 achieves 10.

In `pickOrSkip(values, i, remaining)`, the prefix decisions are complete. Return the best additional weight from the suffix. At i=n the suffix is empty. Both branches increment i. The pick branch is legal exactly when the current positive weight fits, and consumes that much capacity. On `[4,5], C=5`, skip 4 leaves a best suffix of 5, while taking 4 leaves 1 and yields 4 overall. Additions are bounded by remaining. Worst-case O(2ⁿ) time and O(n) call stack.

A memo key (i, remaining) can merge two paths that left the same residual problem. The 2D recurrence uses row i−1 for the skip and the take; the 1D form updates capacities high to low so both reads still mean the previous row. With an upward loop and single weight 4, capacity 8 would read the newly written state at 4 and return 8. Dense DP costs O(nC) time and O(C) space. The runnable sparse DP keeps a set of reachable sums and builds additions separately; on highly varied inputs it can still have exponentially many states. Shift/OR bitsets model reachability when C is modest. For Java, shift a bounded word array manually or use a suitably bounded BigInteger, then mask bits beyond C. A general binary search over attainable sums fails on holes (e.g. 0, 2, 7, 9).

At n=42 brute force can visit roughly 4.4 trillion leaves; C=10⁹ also rules out dense DP. Split at n/2. A full subset has exactly one left and one right subset. Once a left sum is fixed, the only remaining decision is the largest right sum inside its residual capacity.

```text
L = sorted sums of left half including 0
R = sorted sums of right half including 0
j = size(R) - 1
for each x in ascending L:
    decrease j until x + R[j] fits
    if j is exhausted, finish
    update best with x + R[j]
```

- `1 << k` allocates 2ᵏ slots with k≤21. The first slot describes the empty subset. After processing a new value, copy the existing prefix with that value added. Each old subset yields two disjoint choices. Recursive generation is another O(2ᵏ)-output traversal with O(k) stack.
- `long` accommodates interim sums up to 42 billion. Only a feasible best is narrowed to int.
- If `x + R[j]` is too large, that right sum is infeasible for this and every later left sum. If it fits, it is the best partner for x. Exhaustion implies all later pairs are infeasible. Combining these statements proves the best across all left sums is optimal.
- A match at capacity meets the upper bound. The alternative `viaBinarySearch` avoids sorting L and asks for the first right sum greater than C−x, then checks its predecessor.
- With A and B equal to the two array lengths, generation and pairing cost O(A+B), sorting O(A log A+B log B). Two arrays at n=42 have 32 MiB of element payload. The selection variant also packs a mask with each right sum and proves the packed value fits in long under these bounds.

Dry run `[4,8] | [5,9]`. L is 0,4,8,12 and R is 0,5,9,14. The best partner choices are 14,14,9,5, giving totals 14,18,17,17. The decreasing j skips 14 for x=8 and 9 for x=12.

Compact choices by input regime: memo and sparse are optional small-state teaching methods; `bitsetDp` uses bounded BigInteger shifts and `denseDp` is the optimized bottom-up row. The tests compare all of them against recursion before benchmarking only MITM.

### Test and transfer

| Check | Expected and what it catches |
| --- | --- |
| `[10], C=5` and `[5], C=5` | 0 and 5. Empty choice and exact bound. |
| `[4,4,4], C=9` | 8. Distinct equal-weight indices. |
| `[2,3,4], C=100` | 9. All fit. |
| 42 weights of 10⁹, C=999,999,999 | 0 with no overflow. Opt-in size run. |
| `[4], C=8` | 4 for once, 8 for unlimited. |
| Fixed seeds 1703 and 411 | Agreement with brute force; independently enumerate masks for signed/count/cardinality variants. Check returned indices, input preservation, permutation and capacity monotonicity. |

Minimum exit gate. Implement both signatures through a shared solver in 20 minutes. Derive the invariant, dry-run the sample that defeats greedy and pass the JUnit suite without hints. Then randomly change either the allowed signs or the selected item count and explain which proof step changes.

Deeper track. Work through [A1–A12](#a--subset-choices-exercises), defend the signed and reconstruction tests, and measure [the opt-in run](#run-the-labs). Select an exact algorithm using n, C, value range and the memory budget before discussing approximation.

## Lab B. Team formation

[Source](../../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/TeamFormation.java) · [Reused lower bound](../../../src/main/java/org/chijai/patterns/binarysearch/BinarySearchPatternLab.java) · [Interval neighbors](../../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/IntervalSortByStart.java) · [JUnit](../../../src/test/java/org/chijai/day1/Arrays/session4/Intervals/TeamFormationTest.java)

### Contract

Given paired start and end lists, return the largest team with one member who overlaps every member of that team. Include the leader. Closed endpoints count as overlap. There are 1–200,000 intervals, with 1 ≤ start ≤ end ≤ 10⁹. The extended methods also work at the int endpoints.

`int getMaximumTeamSize(List<Integer> startTime, List<Integer> endTime)`

| Starts | Ends | Answer |
| --- | --- | --- |
| 1,6,4,3,1 | 2,7,5,8,2 | 3 |
| 2,5,6,8 | 5,6,10,9 | 3 |
| 1,2,8,8,10 | 4,8,12,9,11 | 4 |

### Derive it

For each candidate i, compare every j using `start[i] <= end[j] && start[j] <= end[i]`. Count self and maximize. This searches the entire feasible neighborhood for each leader, and every valid team belongs to some leader's neighborhood. O(n²) comparisons; the implementation copies input into arrays in O(n) space for reliable indexing. At 200,000 candidates that is about 40 billion pairs.

Invert the constraint. The forbidden sets are end[j] < start[i] and start[j] > end[i]. They are disjoint because start[j] ≤ end[j] and start[i] ≤ end[i]. Hence for each leader:

```text
finished = first index with sortedEnd >= myStart
started  = first index with sortedStart > myEnd
team     = started - finished
```

Keep paired original arrays for i and sort only copies for counts. The first bound counts strictly smaller values and the second counts values less than or equal. In each, `[left,right)` is the remaining search zone and n is a valid answer. If mid qualifies for the discarded prefix advance left to mid+1. Otherwise keep mid as a possible boundary by assigning right=mid. Starting right at n−1 loses the all-prefix case. Java exact binary search is free to return any matching index when duplicates exist. Explicit upper bound avoids overflow from `end + 1` and works at Integer.MAX_VALUE. Iteration over Lists builds arrays once, so LinkedList inputs avoid repeated linear indexing.

| Leader | Ended before | Started after | Neighborhood |
| --- | ---: | ---: | ---: |
| [1,4] | 0 | 3 | 2 |
| [2,8] | 0 | 1 | 4 |
| [8,12] | 1 | 0 | 4 |
| [8,9] | 1 | 1 | 3 |
| [10,11] | 3 | 0 | 2 |

For `[1,2,8,8,10]`, lower bound of 9 visits mid 2 (8, move left to 3), mid 4 (10, keep right at 4), mid 3 (8, move left to 4). For 8, the lower and upper bounds are 2 and 4. The incorrect complement `startedAfter = upperBound(...)` swaps the prefix with the suffix; the expression must be `n - upperBound(...)`. An endpoint touched at exactly myEnd belongs to the team. Sorting starts and ends then pairing them invents employees, for example `[1,10],[3,5],[7,8]` becomes `[1,5],[3,8],[7,10]`.

Sorting plus two binary searches per employee is O(n log n) time, O(n) space. The sweep alternative processes the original indices in order of each query boundary, retaining identity in an array. Each rank pointer moves at most n times after sorting. Compressed counts bucket unique timestamps; at time x store starts through x and ends strictly before x. TreeMap construction and lookups cost O(n log m) for m distinct endpoints; rank storage O(m). Raw counts can work with a proven small timestamp universe.

### Distinguish the questions

- On `[1,2],[2,3],[3,4],[4,5]`, the largest leader team is 3, common presence is 2 and indirect connectivity gives 4. Use two sorted event lists for common presence, processing starts before equal ends. A clique of intervals has a common point since max start ≤ min end.
- For connected components, maintain the furthest end of the component while scanning by start. Start a new component only beyond that end. `connected` counts members rather than merging their output ranges.
- Long earlier intervals can overlap a query after many short intervals have ended, so a contiguous sliding window in start order loses valid membership. An ordinary meetings heap tracks a single instant. One retained heap size cannot answer overlaps anywhere within a leader's span.
- Direct maximization computes the answer once. Add a monotone feasibility check only when it changes the cost of the underlying search.

### Test and transfer

Start from the touching pair and the five-interval table. Add a singleton, disjoint intervals, all identical zero-length intervals, a nesting case and integer extremes. Fixed seeds 6114 and 814 compare four methods and check bounds against linear counts including empty arrays and duplicate values. The opt-in run checks 200,000 employees.

Minimum exit gate. Reconstruct both endpoint conditions without looking, derive the neighborhood count from the forbidden sets, implement it in 20 minutes and pass the sample and boundary tests. Draw the chain example and explain all three outputs. Then try [B1–B8](#b--interval-objectives-exercises), including an endpoint or weighting change.

## Lab C. Message delivery

[Source and alternatives](../../../src/main/java/org/chijai/design/lld/MessageDelivery.java) · [JUnit](../../../src/test/java/org/chijai/design/lld/MessageDeliveryTest.java) · [Related logger lab](../../../src/main/java/org/chijai/design/lld/LoggerRateLimiterV4.java)

### Contract

Each arrival has a timestamp and case-sensitive message text. Return a list of strings `"true"` or `"false"` in input order. A duplicate is an equal text successfully delivered in the previous k seconds, inclusive. Rejecting an arrival leaves the last successful delivery unchanged. There are up to 100,000 pairs, timestamps 1–10⁶ and message lengths 1–15. Order is chronological for this lab, because it is implied by examples but was not guaranteed in the captured constraints. The input transparently accepts hyphens and digits. Require k≥0 for extensions.

`List<String> getMessageStatus(List<Integer> timestamps, List<String> messages, int k)`

- `[1,4,5,9,10,14], [hello,bye,bye,bye,bye,hello], k=5` gives `[true,true,false,false,true,true]`.
- `[1,1,1,11], [message-2,message-2,message-3,message-2], k=5` gives `[true,false,true,true]`.

### Derive it

The brute solver retains delivered events. At time t, look backwards for an equal delivered text within the window. Once an event is older than k, chronological order guarantees all preceding events are too old. Append only successful events. Worst case every distinct arrival is inside the window and each scans all predecessors, O(n²) time and O(n) memory plus output.

The latest successful delivery for a key is the closest previous one. When it is stale, all earlier deliveries are also stale. Compress the relevant history to a map of text to last successful timestamp. Unseen or gap > k admits the event; update the map then. Emit one result regardless of the decision. The inductive invariant is that after every processed input the map stores the latest accepted timestamp for every previously accepted text. Use a wide difference for extended bounds, and pair iterators to support non-indexed Lists. Expected O(n) time with hash lookup, O(u) state for u distinct accepted texts and O(n) output.

At `t=[1,3,6,7]` with one text, k=5, the last accepted time is 1 until t=7. The gap is exactly 5 at t=6, so the decisions are T,F,F,T. Updating on drops would set time to 6 and incorrectly reject t=7; using >= would incorrectly accept at 6. A set alone cannot distinguish an expired old text, and timestamp keys would conflate different usernames or messages.

```mermaid
flowchart LR
    A["Arrival (text, time)"] --> L["Read last accepted time for text"]
    L --> D{"Unseen or gap > k?"}
    D -->|Yes| S["Store time and emit true"]
    D -->|No| F["Emit false"]
```

### Extend it under new requirements

`expiring` maintains a FIFO of accepted events and a blocked set. With fixed k, chronological arrivals and one active acceptance per text, deque order is expiry order and stale duplicate expiry entries never coexist. Each event is enqueued and removed once. A heap with per-key window sizes can store expiry candidates, but removal must check that the candidate still matches the current reservation. Idle eviction needs a timer or background sweep; a request-driven deque only frees entries when a new request arrives.

`atMost` keeps each key's accepted timestamps in a deque. Evict while gap > window; admit when its length is below L. This exact moving log differs from a minute-aligned counter that permits a burst either side of the minute boundary. Token buckets model replenishment and burst budget; they do not reproduce this exact rule. For an exact hit counter count all observed hits (not just admits), including same-time events. Use a fixed-size time bucket ring for an integer clock and bounded window, resetting buckets with stale epoch tags.

`Reservations` uses an immutable tuple (tenant, recipient, text). A delimiter string can collide when fields contain the delimiter. The atomic compute callback checks and commits a reservation per key. The return flag reflects the local update. External delivery has no business inside this callback: it may block competing updates, throw, or complete remotely before local state is written. Callers must serialize event-time ordering per key or define arrival-order admission.

For multiple processes, use a single authoritative atomic admit operation by key. TTL duration depends on inclusive boundary and the clock (e.g. an integer-tick window of k admits again at last+k+1). Decide what happens when the store is unavailable; bounded retries use a request ID. Durable payments require a business identity, unique key per operation, a payload hash to reject conflicting reuse, an atomic intent/outbox write and downstream idempotency or reconciliation. A crash after remote success before local acknowledgment can resend; a crash after reserving before remote send requires recovery of the pending intent. A cache reservation is limited to its scope and durability.

Out-of-order arrivals require a contract. To decide chronologically, buffer and release events below a watermark with original indices for output. With unbounded lateness and immediate final answers, an earlier event that arrives later can change a previously valid decision, so both guarantees cannot hold simultaneously. If processing time governs, assign a monotonic local clock and ignore event timestamps for duplicate control.

### Test and transfer

Exercise the inclusive cutoff, dropped-then-allowed, same timestamp with same and different texts, k=0 and interleavings. Seed 722 checks map, expiry and maximum-one rate limiting against backward scan. A two-thread barrier test checks a same-key reservation and tenant isolation. With 100,000 events, the opt-in harness checks the expected result with bounded active cardinality.

Minimum exit gate. Implement the original in 12 minutes, demonstrate the failing update-on-drop input, explain why last accepted suffices and pass the tests. Code one scoped or rate-limited mutation. For the deeper track, draw the two crash windows and walk a replay through a durable store. [Exercises](#c--delivery-and-admission-exercises)

## Lab D. REST outlets

[Java client](../../../src/main/java/org/chijai/design/lld/TopRatedFoodOutlets.java) · [JUnit](../../../src/test/java/org/chijai/design/lld/TopRatedFoodOutletsTest.java) · [Offline pages](../../../src/test/resources/mastery/outlets/) · [Related API integration lab](../../../src/main/java/org/chijai/design/lld/ApiIntegrationExample.java)

### Contract

`List<String> getTopRatedFoodOutlets(String city)` returns names of all outlets with the greatest `user_rating.average_rating` (0–5). Preserve page and record encounter order, including ties. The GET endpoint from the handoff uses `city=<encoded>&page=<one-based page>`. The required envelope has `page`, `total_pages` and `data`; `per_page` and `total` are informational. An outlet has a name and nested user rating, with optional votes, cost and id for local exercises. A captured Denver example listed Sushi Kashiba, Peninsula Grand Hotel, Plum by Bent Chair, R' ADDA and Palladium Social at 4.9. The tests use synthetic responses.

Assume stable pagination. The local client additionally checks the page number, caps total pages at 10,000 and throws on inconsistent metadata, malformed required fields, non-200 status or IO failure. An empty response with zero pages is supported. Ratings use exact BigDecimal ordering; different decimal representations of the same value tie. Optional practice fields default to zero, so ID-based variations require their own valid-ID contract.

### Derive it

Two passes over all records give a reference. First retain every parsed outlet, find the max, then filter named ties. Sorting loses O(N log N) work compared with this O(N) baseline. Reduce to one pass because future lower ratings cannot change a current winner, a higher rating invalidates all current winners, and equal ratings extend the list at the tail.

```text
pages = 1
for page = 1 to pages, rechecking the bound:
    fetch, validate envelope, learn pages
    for each outlet:
        if rating > best: store rating and clear names
        if rating equals current best: append name
```

Before and after each outlet, the accumulator contains exactly the max and its ties across the processed prefix. A null best means no record yet, so 0 is a real candidate. On page 1 `[A:4.2,B:4.5,C:4.5]` the names become B,C. On page 2 `[D:4.9,E:4.7,F:4.9]` clearing is correct at D and the list ends D,F. Page 3 `[G:0,H:4.90]` adds H. A Set could remove required duplicate names; sorting the answer alphabetically would change the order.

```mermaid
sequenceDiagram
    participant Caller
    participant Client
    participant Source
    Caller->>Client: city
    Client->>Source: GET page 1
    Source-->>Client: total_pages, data
    loop pages 2 through total_pages
        Client->>Source: GET encoded city and page
        Source-->>Client: data in response order
    end
    Client-->>Caller: all ties at highest rating
```

Encode only the city query value with UTF-8. For GET, the URL is parsed into a URI and request options include the method and timeout. `send` blocks and needs a BodyHandler to turn received bytes into a body of a chosen type. `ofString` yields a String alongside the status and headers. Check status before parsing the body. Gson's tree is navigated object → data array → outlet → user_rating → average_rating. Reuse HttpClient across requests to allow connection reuse. On interruption, the catch restores the interrupt flag and propagates failure. The fetch seam injects fixtures without requiring a web framework.

With P pages and N outlets, the original does P requests and O(N) processing plus parsing/byte and network costs. Retained memory is O(B + Kpeak), around a page tree and largest intermediate tie count. Two pass retains O(N) records. The `List.copyOf` return also owns the final output. A paging loop that initializes its bound to 0 never makes the request that reveals the number of pages.

### Test and transfer

Fixtures and tests cover growing max, cross-page ties, scale-insensitive decimals, zero ratings, empty middle pages, and exact requests 1..P. Loopback transport checks an encoded city with spaces, an ampersand and non-ASCII characters, plus a failed later page. Malformed JSON and changing totals fail clearly. Seed 916 runs 180 synthetic catalogs against two-pass aggregation.

Minimum exit gate. With blank Java and the DTO fields only, implement URL construction, one-page parsing and streaming ties in 15 minutes. Pass supplied synthetic pages, then receive a mutation on ranking or ID policy.

Deeper track. Implement [D1–D8](#d--paginated-reads-exercises). With a bounded worker pool, first fetch page 1, keep at most W outstanding pages, assign results by page number and reduce in order. To preserve order without unbounded buffering, make page submission follow the reduction frontier as well as completion. Cancel remaining requests on fail-fast and propagate interruption. Retry retryable idempotent GET failures (e.g. 429, 503) within a total deadline, respecting Retry-After, adding bounded jitter, and budgeting calls. 400/401/403/404 normally need correction or authorization rather than automatic retries. Keep auth data out of logs and metrics tagged by failure category and page count. If the dataset is mutable, request a consistent snapshot or a stable cursor. ID dedup can remove duplicates but cannot recover records skipped due to offset drift.

[Java 17 HttpClient reference](https://docs.oracle.com/en/java/javase/17/docs/api/java.net.http/java/net/http/HttpClient.html)

## Lab E. SQL price changes

[Schema](../../../sql/price-history/schema.sql) · [Fixtures](../../../sql/price-history/fixtures.sql) · [Five runnable query forms](../../../sql/price-history/queries.sql) · [MySQL window form](../../../sql/price-history/mysql-window.sql) · [Mutations](../../../sql/price-history/variations.sql) · [Oracle and assertions](../../../sql/price-history/verify.py)

### Contract

For each product with price history return product_id, name, latest price, and entire-history average including the latest, rounded to two decimal digits. A row qualifies only when latest price > 1.5 × the **rounded** average. Sort by numeric average descending, then product_id ascending. Two-decimal display belongs at the output boundary.

The reconstructed schema is `products(id INT PRIMARY KEY, name VARCHAR(255), brand VARCHAR(255))` and `price_history(id INT PRIMARY KEY, product_id INT REFERENCES products(id), price DECIMAL(10,2), changed_at DATE)`. No engine, same-day tie resolution or NULL policy was visible in the capture. The isolated fixture chooses highest ID only *within* the latest date for deterministic ordering, ignores null price observations, and excludes products with no priced observation. It models nonnegative money in integer cents to keep SQLite's comparisons exact. MySQL uses DECIMAL.

For product 101, history `1020.10,3500.00` gives `101, Mate Pro X, 3500.00, 2260.05`. Compare 3500.00 against 3390.075. Product 102 with only 1000.30 has current=average and stays out. On exact half-cent averages round to the nearest cent, ties upward for nonnegative amounts. `0.01,0.04` has raw average 0.025 and rounded 0.03, so 0.04 exceeds 0.0375 yet fails the contract's 0.045 threshold. The SQLite formula `(2*SUM(cents)+COUNT(*))/(2*COUNT(*))` performs that rounding for positive integer arithmetic (within signed 64-bit aggregate bounds), and `2*current > 3*average` avoids fractional arithmetic at the threshold.

### Derive it

A brute application loop scans history per product, uses a tuple (date,id) for latest, and divides an exact sum by count. That is O(PH) for P products and H history rows if each product scans all history. The Python oracle groups independently and uses Decimal to avoid imitation of SQL arithmetic. It sorts final qualifying rows in O(R log R). Gathering rows by product once gives an O(H) grouping stage.

Logical SQL order for this problem is FROM and JOIN, WHERE row filters, grouped aggregate/HAVING or window metrics on the eligible set, outer filtering and projection, then ORDER BY. Joining an already filtered latest alias to the independent history alias retains both historical prices. Restricting the only history alias to the newest row before averaging makes current equal to the average. MAX(price) selects the historical high and fails `[500,100]`. Keep fields numeric until formatting; formatted strings sort lexically.

| Form | Derive, prove and defend |
| --- | --- |
| Self-join | Choose one current row per product, join it to all priced histories, group by product/current price. Unique current row ensures each price contributes once. Multiple latest rows without a policy can duplicate output or history. |
| Aggregate join | Group history for rounded average and greatest date, pick the highest ID from rows on that date, then retrieve one price. Selecting MAX(id) across all rows would be wrong when inserts and dates disagree. |
| Scalar subqueries | For each product independently retrieve current and average. Index-supported lookup may help selective product subsets. Check the plan for repetition instead of assuming the optimizer materializes a CTE. |
| Window | Partition to keep all rows for the average. Apply ROW_NUMBER ordered by date then ID for latest, then filter rn=1 from outside. ORDER BY in the averaging window can create a running average. |
| Conditional aggregate | First compute rank. MAX(CASE WHEN rn=1 THEN price END) projects the one selected value from each group. Aggregation still sees all priced observations. |

ROW_NUMBER chooses one deterministic row given a total ordering. RANK permits ties with gaps after a tie; DENSE_RANK gives an uninterrupted sequence of distinct rank keys. Using either rank with only dates can return several rows per product. An inner join drops products without history; with a left join, place history row filters in ON or conditional aggregation if the unmatched product must survive.

Plans depend on engine and cardinality. Composite index (product_id, changed_at DESC, id DESC) can satisfy latest lookup ordering and narrow groups; full-period aggregates still need priced observations unless a maintained summary exists. Ranking can require a scan and partition sort up to O(H log H), aggregation may hash or sort, final ORDER BY sorts qualifying rows. The local `--explain` option shows SQLite plan shapes. At 100M rows, compare read/write workload, storage, write amplification, stale summaries and index-only scan eligibility. A materialized running sum/count needs correction and replay plans when late data changes history.

### Test and transfer

Run [the verifier](../../../sql/price-history/verify.py). It checks all forms against fixtures (exact threshold, half-cent, nulls, duplicate latest dates, out-of-order IDs, no history and tied sort keys), then 120 independent random datasets with fixed seed. The callable variations cover previous/next, median, calendar windows, three transitions, per-brand rank, no recent data, latest three and monthly analytics. [Practice prompts](#e--analytics-and-operational-constraints-exercises)

Minimum exit gate. Write self-join, aggregate-join and window forms independently. Prove 0.01/0.04, explain null and latest ties, then run the oracle against a modified case. Solve one follow-up that moves the comparison from lifetime average to a temporal window or predecessor.

[SQLite window documentation](https://www.sqlite.org/windowfunctions.html)

## Interview question bank

Attempt one question aloud before opening [the answer bank](#interview-answer-bank). When challenged, state an assumption, a concrete falsifier and what you would change.

### A · Subset decisions
1. **A1** What is the state in the brute solver?
2. **A2** Could input order matter?
3. **A3** Give a greedy counterexample you derived.
4. **A4** Why avoid sliding windows or prefix/suffix?
5. **A5** Why is exact-target binary search invalid?
6. **A6** What bottleneck does memoization remove?
7. **A7** Why does descending capacity enforce 0/1?
8. **A8** Why use two halves of similar size?
9. **A9** Where does the 1 in generated counts come from?
10. **A10** How do you justify moving only one pointer?
11. **A11** What happens if no right sum fits?
12. **A12** Why is long necessary even if the answer is int?
13. **A13** Can sorting be omitted?
14. **A14** How does the argument change with negatives and nearest distance?
15. **A15** Will removing duplicate sums affect every variant equally?
16. **A16** Why does exactly K need an empty Optional?
17. **A17** How would you recover indices without boxes on every sum?
18. **A18** When does greedy finally apply?

### B · Interval decisions
1. **B1** Restate the quantifiers in the team contract.
2. **B2** Give one case separating all three answers.
3. **B3** Why can you subtract the two “outside” counts?
4. **B4** What does upperBound return with duplicate 8s?
5. **B5** Why use right=n?
6. **B6** Show how the missing complement fails.
7. **B7** Why avoid upperBound(target) via target+1?
8. **B8** Does sorting the input modify the problem?
9. **B9** Can a heap answer the team question if it knows the best simultaneous count?
10. **B10** How do you remove the searches after sorting?
11. **B11** Can O(n) be achieved with bounded coordinates?
12. **B12** When do all pairwise overlaps imply common presence?
13. **B13** How would half-open intervals change both counts?
14. **B14** How should the solution return the team itself?
15. **B15** How does weighted membership change the design?
16. **B16** What if queries and updates interleave?
17. **B17** Is “there exists a team of size ≥ K” monotonic in K?
18. **B18** Why does List type matter?

### C · Delivery and admission
1. **C1** What does a success mean in the exercise?
2. **C2** Why do you need text as the key?
3. **C3** What formal fact lets the map drop earlier history?
4. **C4** Give a counterexample for updating a rejection.
5. **C5** What happens at k=0?
6. **C6** Which comparison gives the inclusive boundary?
7. **C7** What is the separate complexity of state and output?
8. **C8** Why is a FIFO sufficient for expiry?
9. **C9** What can go wrong if an old expiry deletes a renewed key?
10. **C10** How does at-most-L differ from last-only?
11. **C11** Why not a counter reset each minute?
12. **C12** How do two threads both pass a ConcurrentHashMap read-then-write?
13. **C13** Why keep external sends out of compute?
14. **C14** How do you test the race without sleep?
15. **C15** How do composite keys fail if string-concatenated?
16. **C16** What if timestamps are out of order?
17. **C17** What does Redis TTL guarantee by itself?
18. **C18** How would you protect payment retries?

### D · Paginated reads
1. **D1** Why is the initial page bound 1?
2. **D2** What does BodyHandlers.ofString supply?
3. **D3** Why encode the city alone?
4. **D4** Why use a URI before building the request?
5. **D5** Why max and list rather than a set?
6. **D6** Why use BigDecimal.compareTo?
7. **D7** Why clear old winners when rating grows?
8. **D8** Why use an empty sentinel distinct from zero?
9. **D9** What if page 2 says there are only two pages after page 1 said three?
10. **D10** How do you count time and memory?
11. **D11** Can you test without contacting the vendor?
12. **D12** What if page 3 fails after some best records?
13. **D13** Why restore interrupt status?
14. **D14** How does top K with ties differ from top K exactly?
15. **D15** Can parallel requests preserve order and bounded space?
16. **D16** What would you retry?
17. **D17** What do DTOs change compared with the tree model?
18. **D18** How does mutable offset pagination lose records?

### E · SQL decisions
1. **E1** Where do grouping and partitioning differ?
2. **E2** Why not MAX(price) for current?
3. **E3** Why do we reference price_history twice in the self-join?
4. **E4** Which stage uses WHERE and which uses HAVING?
5. **E5** What makes the threshold strict?
6. **E6** Show average rounding changing eligibility.
7. **E7** Does casting to DECIMAL(10,2) ensure exact math in SQLite?
8. **E8** What does the named per_product window include?
9. **E9** How would same-date latest rows otherwise behave?
10. **E10** What happens to rows with null prices?
11. **E11** Why is NULLIF useful in LAG percentage change?
12. **E12** What must a calendar rolling average declare?
13. **E13** How do you calculate the median for even counts?
14. **E14** What do you count for three increases?
15. **E15** When would you prefer RANK over ROW_NUMBER?
16. **E16** How do no-history and no-change differ?
17. **E17** What can an index speed up?
18. **E18** How would you rewrite for suspicious trades?

## Coding exercises

Work without the answer file. State input/output, write a small oracle, then implement and test the borrowed constraints. Lab-specific methods are in the [master index](#master-index). Open [worked answers](#worked-exercise-answers) after the attempt.

### A · Subset choices exercises
#### A1 · Exact load

Up to 42 positive ints and C≤10⁹. Implement boolean exact(List<Integer> a,int c). [4,4,4],9 → false; [8,6,4],10 → true.

#### A2 · Balanced cargo

For n≤42 positive values and total ≤2³¹−1, return minimum difference of complementary loads. [2,7,4,1,8,1] → 1. Add a boolean equal-partition variant.

#### A3 · Nearest signed load

Up to 42 signed int values; return the smallest absolute distance from any subset sum to a signed int goal. [7,−5,8],3 → 0; [6,10],5 → 1.

#### A4 · Return chosen indices

Use the original bounds. Implement List<Integer> selectedIndices(List<Integer> a,int c), stable ties, increasing original indices. [4,8,5,9],20 → [0,2,3].

#### A5 · Exactly K choices

Return OptionalLong bestExactlyK(int[] a,int c,int k), n≤42 and signed ints. [2,5,7],10,k=2 → 9; [4,5],8,k=2 → empty.

#### A6 · Count index subsets

Return long exact-target count and count ≤ target for n≤42, signed ints. [2,2,2],4 → 3 exact and 7 at most.

#### A7 · Unlimited copies and counting

Positive weights, C≤100,000. Maximize repeatable sum. [4],9 → 8. For coins [1,2] and target 3, give combinations and permutations counts.

#### A8 · Separate profit

Positive integer weights, int profits, C≤100,000. [2,3,4] weights, [4,6,7] profits, C=5 → 10. Explain behavior when C=10⁹ but n≤42.

#### A9 · Fewest items on ties

Use positive weights, C≤50,000. Return optimal sum and least number of items achieving it. [2,2,4],4 → (4,1).

#### A10 · Divisible cargo

Positive divisible weights and nonnegative profits. [(weight 4, profit 7),(6,9)], C=7 → 11.5.

#### A11 · Dynamic stock

Queries interleave with add/remove; C≤1000 and duplicates have identity. Adding 4 twice with C=8 reaches 8; removing one reaches 4.

#### A12 · Choose by regime

Recommend a method for (n,C) of (15,10⁹), (42,10⁹), (1000,1000) and (1000,10⁹).


### B · Interval objectives exercises
#### B1 · Only positive-duration interaction

Use n≤200,000 valid pairs and half-open [start,end). Empty intervals cannot lead or join. [1,2),[2,3),[2,2) → 1.

#### B2 · Actual team or leaders

Closed original contract. Return all best leader IDs in increasing original order or the teammates for the first best leader. Four consecutive touching intervals yield leaders [1,2] and team [0,1,2].

#### B3 · Meeting rooms and first conflict

For nonempty half-open intervals return peak active count and whether a single room suffices. [1,3),[3,5),[2,4) → 2 and false.

#### B4 · Direct versus indirect

Given the touching chain of four, return largest common group and largest indirectly connected group.

#### B5 · Normalize, insert, remove or intersect

Closed [1,3],[5,6] and new [3,5] normalize to [1,6]. For half-open jobs [1,3),[2,5),[3,4) minimize removals → 1. For two internally disjoint lists return their intersections.

#### B6 · Count active appointments

Return active count per query timestamp, including endpoints and duplicates. Starts [1,3], ends [3,4]; queries [0,3,4,5] → [0,2,1,0].

#### B7 · Weight, time precision and mixed bounds

Find max total score of optional followers with required leader. For leader [1,8] weight −1 and followers [2,3] weight 4, [7,8] weight −2, leader score 3. Extend to fractional and open/closed endpoints.

#### B8 · Dynamic fixed query versus global best

Add/delete intervals, query overlap of a supplied range, or report best leader after every update. [1,3],[4,6] queried by [3,4] → 2; delete first → 1.


### C · Delivery and admission exercises
#### C1 · Expire state

Same contract as original and chronological order. [1,4,5] for a,a,a with k=3 → T,F,T. Maintain only active keys.

#### C2 · Scoped IDs

Deduplicate per (tenant,recipient,text). Same text at t=1 to two recipients → T,T; repeat original recipient at t=2,k=5 → F.

#### C3 · At most L and hit counter

Implement rolling L=2 during k=5 inclusive. Same key at [0,1,5,6] → T,T,F,T. For a hit counter over the same window, count all arrivals at t=6.

#### C4 · Atomic competition

Two threads reserve the same key/timestamp. Exactly one must succeed. Different tenant must be independent.

#### C5 · Event-time batch

Unordered timestamps; sort by (time,input index) for decisions, return statuses aligned to input. x at [8,1,3], k=5 → T,T,F.

#### C6 · Distributed, restart and payment retry

Two nodes receive operation 42. First dispatch succeeds remotely then crashes before acknowledging. Duplicate request may also carry a different amount. Specify result and recovery.


### D · Paginated reads exercises
#### D1 · Filtered count and min cost

Process all pages. Count items with rating≥4.5 and votes≥5, or get minimum cost under the filter. On [A:4.6/5/20,B:4.4/10/5,C:4.9/4/8] return count 1 and min 20.

#### D2 · Top K including cutoff ties

Return encounter-order names with rating at least the kth highest. For [A:3,B:4.9,C:4,D:4],k=2 → [B,C,D].

#### D3 · Rank and deduplicate

Keep first occurrence per ID then order by rating desc, votes desc, cost asc, exact ties preserve input. ID1 A:4.2, ID2 B:4.5, ID1 A2:4.9 → [B,A] with equal votes/cost.

#### D4 · One page, grouping and average

Return count/sum/average per city over all records or only page 1 when requested. A has values 4 and 5 on different pages, B has 3 → A(2,9,4.5), B(1,3,3).

#### D5 · Malformed/missing fields

Page 2 status 200 but body invalid; define complete result semantics. Also compare 4.90 and 4.9 and missing cost.

#### D6 · Retries and failed HTTP

Page 2 responds 429 with Retry-After, later 200. Trace a three-attempt plan, also for terminal 403 or timeout.

#### D7 · Bounded parallel, offset or cursor

P=5, W=2. Page 3 completes before 2, then 2 fails. Give the ordered, bounded reduction and cancellation behavior.

#### D8 · Streaming, caching and observability

Expected millions of outlets under high read traffic. Defend max accuracy and request behavior during updates.


### E · Analytics and operational constraints exercises
#### E1 · Predecessor and successor

Return previous price, next price and percent vs previous ordered by (date,id). [0,30,45] → pct null,null,50%.

#### E2 · Median

Return median per product including even midpoint. [1,4] → 2.5 cents and [1,4,9] → 4 cents.

#### E3 · Seven calendar days

For each observation, average priced rows on its date and previous 6 dates. Days 1,2,5,12 with values 1,2,3,4 → 4 at day 12.

#### E4 · Three transitions

Return observations that end three strictly positive consecutive changes, gaps allowed. [1,2,3,2,3,4,5] → last observation only.

#### E5 · Ranks by brand or category

Return at most three products per brand by greatest adjacent increase. For exact score tie use smallest product ID. Extend to keep ties.

#### E6 · No change vs no record

At date 2023-09-20 find products with no valid record on that day or preceding 29 dates. Also design unchanged-price query.

#### E7 · Latest records, duplicate histories, monthly totals

Return three latest observed records per product including ties ordered deterministically. Then total/month, running total and growth vs previous observed month.

#### E8 · Per-account anomaly

At least three prior valid trades in preceding seven days, exclude current transaction, compare amount to 150% of rounded prior mean. Account a sees [10,10,10,16] within window → latest qualifies.

#### E9 · 100M histories and corrections

Given index on product/date/id, compare SELECT for one product to all-product alert job. What change is needed when an old observation gets corrected?

## Timed mocks

[Mock 1](#mock-1) · [Mock 2](#mock-2) · [Mock 3](#mock-3) · [Mini-exams](#targeted-mini-exams) · [Answers after review](#mock-answer-keys)

### Mock 1

90 minutes. Work from a blank editor or [Java stubs](mocks/MockStarter.java) and [SQL stubs](../../../sql/price-history/mocks/starter.sql). Java tasks 1–4 get 55 minutes total, API 15, SQL 15, review 5. Inputs are synthetic. Stop before opening [the answer key](#mock-answer-keys).

1. **Capacity audit (13 min).** A shipment picks each carton at most once. Given 1–42 positive carton weights and capacity up to 10⁹, report whether exact capacity can be used. [6,4,8], C=10 → true; [3,3], C=5 → false. Implement `exactFill`. Adversary may use 42 identical large weights and no exact fit.
2. **Reach by employee (14 min).** For each employee in original order return the number of closed intervals overlapping theirs, including self. n≤200,000; full int endpoints, start≤end. [1,3,4]/[10,3,5] → [3,2,2]. Implement `connections`. Input lists can be linked lists.
3. **Concurrent desks (13 min).** Find the maximum number of staff present at an instant with closed intervals. n≤200,000. [1,2,4]/[3,5,6] → 2. Implement `peakStaff`. Points of zero duration and ties are included.
4. **Gate quota (15 min).** Admit at most L same-key requests in the inclusive past W seconds, counting accepted ones only. n≤100,000, sorted timestamps and nonnegative W, L≥1. Return strings aligned to input. Times [0,1,3,5,6], keys [x,x,y,x,x], W=5,L=2 → [true,true,true,false,true]. Implement `quota`.
5. **Inspection feed.** A one-based paginated response has `page,total_pages,data` and records with `name,user_rating.average_rating,user_rating.votes`. Return the count with rating ≥4.5 and votes ≥5. Fetch all pages exactly once. Report any failed page as failure. Example pages `[A:4.6,5; B:4.4,10]`, `[C:4.90,4; D:4.50,5]` → 2. Implement `countQualified` via the provided PageSource.
6. **Latest price jump.** In `products(id,name,brand)` and `price_history(id,product_id,price_cents,changed_at)` (integer cents, ISO dates), ignore null prices. Find the latest observation per product ordered by date and ID and its immediate priced predecessor. Return product_id, name, current_price and previous_price only if previous is positive and current exceeds it by strictly more than 25%. Order by product_id ascending. For a single product with 100 then 125: no result; 100 then 126: one row. Write query `mock1`.

### Mock 2

90 minutes. Java 55, API 15, SQL 15, review 5. Use [Java stubs](mocks/MockStarter.java) or a blank editor and [SQL stubs](../../../sql/price-history/mocks/starter.sql). [Answer key](#mock-answer-keys) stays closed until review.

1. **Signed corrections (15 min).** Select any subset of at most 42 signed ints, each index once, including empty. Return the absolute distance of the closest sum to signed int target. [−8,6,4], target 5 → 1. Implement `closestCorrection`; avoid overflow.
2. **Indirect availability (12 min).** Closed shifts connect transitively when each consecutive pair intersects. Return size of the largest component. n≤200,000, full int bounds. [1,2,3,7]/[2,3,4,8] → 3. Implement `largestConnectedShift`. Compare your answer with common-time presence.
3. **Fixed shipment count (15 min).** Given up to 42 signed values, one use per index, choose exactly k. Return best sum not exceeding signed capacity or empty OptionalLong if impossible. [−2,4,9], k=2,C=6 → 2; [2], k=1,C=1 → empty. Implement `fixedCountLoad`.
4. **Live key expiry (13 min).** Process chronological partner callbacks. Deliver only if no accepted timestamp for the identical key has age ≤W. Retain keys with live timestamps only. [1,3,4,9] and [q,q,q,r], W=2 → [true,false,true,true]. Implement `boundedDelivery`; nonnegative W, n≤100,000.
5. **Ratings cutoff.** The same one-based JSON feed as Mock 1 adds records on each page. Given K>0, return all names at or above the Kth highest rating in encounter order (all if fewer than K). Example `[a:4.0,b:4.9]` then `[c:4.0,d:3.9]`, K=2 → [a,b,c]. Implement `bestIncludingTies`. Discuss input retention and pagination stability.
6. **Recovering brands.** Use the price tables from [SQL stubs](../../../sql/price-history/mocks/starter.sql), ignoring null prices. For each product score the sum of positive differences from the previous priced observation (date/id order). Include only positive scores. Return the products from the top two distinct score levels per brand, with ties. Sort by brand asc, score desc, ID asc. For one brand, scores 60,40,40,20 → first three products. Write query `mock2`.

### Mock 3

90 minutes. Java 55, API 15, SQL 15, review 5. Use [Java stubs](mocks/MockStarter.java) and [SQL stubs](../../../sql/price-history/mocks/starter.sql). Open [the keys](#mock-answer-keys) only after time runs out.

1. **Manifest selection (17 min).** With 1–42 positive ints and C≤10⁹, return increasing original indices of any subset with maximum feasible total. State a repeatable tie rule. [7,3,8,5], C=12 → [0,3]. Implement `loadManifest`. If none fit, return an empty list.
2. **Count eligible batches (13 min).** For n≤42 signed ints count index subsets, including empty if it qualifies, with sum at most signed target. [−1,2,2], target 1 → 4. Implement `countEligible` using a long count. Duplicate values are distinct items.
3. **Show all winning coordinators (12 min).** Closed intervals, valid starts≤ends, up to 200,000. Return original indices of all employees whose overlap count is largest. [1,2,3,4]/[2,3,4,5] → [1,2]. Implement `winningCoordinators`.
4. **Replay same-time events (13 min).** Given up to 100,000 unordered timestamps and keys, evaluate the original inclusive delivery rule in chronological order, preserving original order on ties. Return strings in original input order. [8,1,3,1] with four x and W=5 → [true,true,false,false]. Implement `replay`. Explain why direct online output has a different contract.
5. **Snapshots with duplicates.** Consume pages as above, with `id,name,estimated_cost,user_rating.average_rating,user_rating.votes`. Keep first record for each ID, then rank rating descending, votes descending, cost ascending and encounter order for exact ties. Pages `[a id1 4.5/5/10, b id2 4.5/5/7]`, `[c id1 5/10/3, d id3 4.7/2/15]` → [d,b,a]. Implement `distinctRanked`.
6. **Seven-day coverage.** Supply an `:as_of` date. Include every product even with no matching record. Return product_id, count of priced observations in the seven calendar dates including as_of, and their rounded average in integer cents using half-up. Return NULL mean for no observations. Sort by count desc then product_id asc. On as_of=2023-09-10, [Sep 03:50, Sep 04:20, Sep 10:30, Sep 11:90] → count 2, mean 25. Write query `mock3`.

### Targeted mini-exams

Keep the relevant lab and answers closed until time is up. Award 4 points for stating the invariant, 8 for working code/query, 4 for independently chosen edge cases, and 4 for the changed contract. Record hints separately.

| Exam | Time | Prompt | Stress input to run during exam |
| --- | ---: | --- | --- |
| A · Half selection | 22 min | Write a solver returning the best sum from exactly 3 signed indices below an upper bound. Compare with an exhaustive oracle on n≤11. | [−7,−4,2,8,9], C=10, k=3 → 10 |
| B · Scheduling dispute | 20 min | For closed input pairs give peak presence and maximum team with a leader. Flip both to half-open and decide what empty shifts mean. | [1,4],[2,2],[4,5] |
| C · Admission regression | 17 min | Implement inclusive dedup with expiry, add two equal-time tenant-scoped events and explain the update-on-rejection bug. | x at [1,2,4,5], k=3 → T,F,F,T |
| D · Audit a read | 20 min | Fetch all pages yielding the highest-rated eligible name(s) while keeping ties. Eligibility is cost≤15 and votes≥2. Define failure of page 2. | First page max fails cost, page 2 ties with 4.90 and 4.9 |
| E · Preceding observation | 25 min | Write latest vs predecessor query, then exclude observations whose prior price is zero. Produce test rows with equal dates, NULL, and dates out of ID order. | [0,1,1,4] in priced chronological order |

## Interview answer bank

<details>
<summary>Open after your independent attempt</summary>

Use this after an independent attempt at [the corresponding question](#interview-question-bank). Verify algorithm answers against the lab code and tests.

### A · Subset decisions answers
[Lab and executable references](#lab-a-subset-capacity)

#### A1 · What is the state in the brute solver?

The suffix index and unused capacity determine every future legal choice. Prefix history matters only through consumed capacity. Adding cardinality makes k remaining another state.

#### A2 · Could input order matter?

The objective is a sum over distinct indices with no precedence relation. Shuffling the items preserves the attainable multiset of sums. If adjacent operations have setup cost, this proof fails.

#### A3 · Give a greedy counterexample you derived.

Make the largest affordable item 8 under capacity 10 and smaller items 6,4 whose sum is 10. Taking 8 blocks both. A profit/weight ratio is meaningless when every ratio is 1.

#### A4 · Why avoid sliding windows or prefix/suffix?

Each describes a restricted family of selections. With [4,8,5,9], the unique 18 uses positions 0,2,3, skipping the internal 8. A positive input improves pruning, not contiguity.

#### A5 · Why is exact-target binary search invalid?

A subset-sum predicate has holes. For [2,7], target 6 is false yet 7 is true and 8 is false. Search a sorted half-list with a fixed residual bound, where the comparison actually is monotonic.

#### A6 · What bottleneck does memoization remove?

It collapses repeated (i,remaining) states. Distinct subset sums may leave distinct remaining capacities, so the guarantee is bounded by nC rather than just n. A map changes storage sparsity without fixing worst-case state count.

#### A7 · Why does descending capacity enforce 0/1?

When visiting c, c−w is lower and remains from the previous item. Ascending visits permit the current item to contribute to c−w already. [4], capacity 8 is the regression.

#### A8 · Why use two halves of similar size?

Splitting preserves all solutions by Cartesian pairing. A split with sides 10 and 32 still requires over four billion entries on the big side, so balance the exponents.

#### A9 · Where does the 1 in generated counts come from?

The empty selection exists before any item. Its zero sum provides the singleton when the first item is added. Omitting it also loses any valid subset entirely in one half.

#### A10 · How do you justify moving only one pointer?

If the sum is too high, later lefts are even larger, so discard that right forever. If valid, it is the greatest feasible right for this left; score it and advance left.

#### A11 · What happens if no right sum fits?

Upper bound returns 0 and index −1 is invalid. With sorted left and right, exhaustion of valid partners gives a global stop. Preserve the current best, initialized to the legal empty sum.

#### A12 · Why is long necessary even if the answer is int?

The enumeration includes infeasible totals. Forty-two entries of 10⁹ sum beyond int; the final best is bounded by the int capacity. Compare before casting.

#### A13 · Can sorting be omitted?

Sort the right half and binary search independently for each possibly unsorted left. Sorting neither returns to Cartesian work unless a different structure can answer floor queries with sufficient guarantees.

#### A14 · How does the argument change with negatives and nearest distance?

Do not discard large positive partial choices before the negative complement is available. For each residual, check both sides of the sorted boundary, then minimize absolute difference.

#### A15 · Will removing duplicate sums affect every variant equally?

Max and boolean tolerate dedup because only attainable sums matter. Counting index subsets needs multiplicities. Reconstruction and exact K require preserving representative identity or cardinality metadata.

#### A16 · Why does exactly K need an empty Optional?

No subset can meet some cardinality/budget pairs. Zero may itself be a valid sum and signed cases may have an optimal negative sum. Neither is an appropriate sentinel.

#### A17 · How would you recover indices without boxes on every sum?

Within bounds pack a right sum and its mask, sort by packed long, and recover mask bits from the chosen pair. Specify the deterministic tie rule and prove shifting the largest sum cannot overflow.

#### A18 · When does greedy finally apply?

With divisible weights, no integrality constraint blocks exchanging lower ratio for a higher ratio. The exchange proof requires additive independent profits, divisible items and positive weights.


### B · Interval decisions answers
[Lab and executable references](#lab-b-team-formation)

#### B1 · Restate the quantifiers in the team contract.

There exists one leader in the team such that every member intersects the leader. Pairwise intersection of members is a stronger requirement; indirect paths are weaker.

#### B2 · Give one case separating all three answers.

A chain [1,2],[2,3],[3,4],[4,5] gives neighborhoods of size 3, maximum simultaneous 2, and one component of size 4.

#### B3 · Why can you subtract the two “outside” counts?

An interval ending before my start cannot also start after my end because both durations are valid. The forbidden sets are disjoint, so subtract the sizes directly.

#### B4 · What does upperBound return with duplicate 8s?

On [1,2,8,8,10], upperBound(8)=4 and lowerBound(8)=2. These count prefix lengths, with a valid answer n if all entries qualify.

#### B5 · Why use right=n?

The output can be n. The search keeps a half-open zone and uses right=mid to preserve a candidate. For a singleton [4] with target 5, using right=0 returns the wrong count.

#### B6 · Show how the missing complement fails.

In the five-interval sample, leader [2,8] has started-by-end count 4 and started-after count 1. Subtracting 4 instead of 1 undercounts its neighborhood.

#### B7 · Why avoid upperBound(target) via target+1?

It works for discrete nonmaximum integer targets. Integer.MAX_VALUE overflows and fractional domains have no unit step that preserves the cutoff. Compare the correct inequality directly.

#### B8 · Does sorting the input modify the problem?

You may sort cloned arrays to answer ranks. Sort paired records for identity-sensitive scans. Separately sorting and re-pairing changes which ends belong to each employee.

#### B9 · Can a heap answer the team question if it knows the best simultaneous count?

The heap tracks active attendees at an instant. A long leader can meet two attendees at disjoint times. The required count spans the whole leader interval.

#### B10 · How do you remove the searches after sorting?

Sort query IDs by end for the monotone started pointer, then sort them by start for the ended pointer. Store each rank against the ID and combine. Sorting still dominates.

#### B11 · Can O(n) be achieved with bounded coordinates?

With U small, frequency arrays plus prefix counts give O(n+U). Sparse compression across m timestamps preserves ranks without allocating through the largest coordinate. TreeMap still incurs O(log m) lookup.

#### B12 · When do all pairwise overlaps imply common presence?

For intervals take greatest start and smallest end, from two specific members. Their intersection forces greatest start ≤ smallest end, which implies the intersection of all.

#### B13 · How would half-open intervals change both counts?

For nonempty [s,e), count starts < e and subtract ends ≤ s. Exclude empty intervals from both endpoint lists and leadership under a contract that requires an actual interaction time.

#### B14 · How should the solution return the team itself?

Find the leader, then scan original pairs with the closed overlap condition. Output original indices including leader. Returning all arbitrary qualifying subsets could require exponential output.

#### B15 · How does weighted membership change the design?

With nonnegative weights replace rank counts by prefix weight sums over endpoints. If optional negative followers are allowed, skip them and include any designated leader once even if its own weight is negative.

#### B16 · What if queries and updates interleave?

Differentiate a fixed leader/query range from global best after each mutation. Known coordinate ranks permit two Fenwick trees for fixed-range weighted counts. The global maximum changes for potentially many leaders.

#### B17 · Is “there exists a team of size ≥ K” monotonic in K?

Yes. Direct rank computation already yields the maximum with one pass over leaders after sorting. Wrapping it in a binary search repeats that work without an improved feasibility primitive.

#### B18 · Why does List type matter?

Every get on LinkedList may walk its nodes. Copy into primitive arrays via traversal before sorting or rank queries. Then indexing is O(1) and pairing is preserved.


### C · Delivery and admission answers
[Lab and executable references](#lab-c-message-delivery)

#### C1 · What does a success mean in the exercise?

An admission decision with true string output and a timestamp update. A remote broker acknowledgment is a separate production event, requiring a contract.

#### C2 · Why do you need text as the key?

The rule compares equal text. Keying by time conflates two distinct messages that arrive simultaneously and fails to connect equal texts at different times.

#### C3 · What formal fact lets the map drop earlier history?

Under chronological arrivals the latest accepted timestamp yields minimum age. If its age exceeds k then every other accepted occurrence is older.

#### C4 · Give a counterexample for updating a rejection.

At 1,3,6,7 with k=5, only 1 and 7 should pass. If 3 and 6 update state, 7 appears one second after 6 and is incorrectly dropped.

#### C5 · What happens at k=0?

Only repeats at the exact same timestamp are dropped. An unseen text can always be accepted at that timestamp.

#### C6 · Which comparison gives the inclusive boundary?

Deliver on difference > k. With last=1 and k=5, t=6 is rejected and t=7 passes. Cast to long before subtraction if full int range is allowed.

#### C7 · What is the separate complexity of state and output?

Map O(u) distinct delivered keys; output O(n) plus amortized append. The expiry version retains O(a) keys/events in the active window, but a can still be very large.

#### C8 · Why is a FIFO sufficient for expiry?

All accepts occur in chronological order and share the same duration. Therefore acceptance order is deadline order. Variable TTL requires a different priority structure or TTL store.

#### C9 · What can go wrong if an old expiry deletes a renewed key?

An outdated token can clear a current reservation. Match its timestamp/version before removal. In the fixed original queue/set, replacement only happens after eviction of the previous acceptance.

#### C10 · How does at-most-L differ from last-only?

You need the L newest accepted timestamps to know how many still lie in-window. Evict expired entries then admit if size < L. Rejected events still do not extend time.

#### C11 · Why not a counter reset each minute?

Two bursts either side of a minute boundary can exceed the same-size rolling threshold. Token buckets and sliding logs offer different rate and burst semantics.

#### C12 · How do two threads both pass a ConcurrentHashMap read-then-write?

Both observe absence and compute allowed before either writes. Use a single atomic transition per key; unrelated keys can proceed independently.

#### C13 · Why keep external sends out of compute?

A blocked or failing remote call stalls map updates and introduces ambiguous remote side effects. Reserve, dispatch and finalize based on explicit states. Local acceptance alone cannot prove delivery.

#### C14 · How do you test the race without sleep?

Start two workers on a barrier at the same key/time, join with a deadline and assert exactly one true. Include a different tenant and boundary time as controls.

#### C15 · How do composite keys fail if string-concatenated?

Delimiter-bearing fields can yield the same concatenated key under different partitions. Use a record or an encoding with unambiguous length prefixes.

#### C16 · What if timestamps are out of order?

Define arrival order or event order. For event order wait for a watermark or an explicit batch and preserve indices when returning output. Immediate final decisions and unbounded late events can conflict.

#### C17 · What does Redis TTL guarantee by itself?

At most one successful conditional reservation for a key during its TTL under store assumptions. A crash before or after the external effect still needs a durable state machine and downstream cooperation.

#### C18 · How would you protect payment retries?

Use business-scoped idempotency keys, payload-fingerprint conflicts, unique insert or reservation, durable pending work, destination idempotency, and a reconciliation path for unresolved effects.


### D · Paginated reads answers
[Lab and executable references](#lab-d-rest-outlets)

#### D1 · Why is the initial page bound 1?

Page 1 reveals the bound. Starting at zero makes zero calls; fetching page 1 ahead and starting again at 1 makes it twice.

#### D2 · What does BodyHandlers.ofString supply?

A body-consuming handler for HttpClient, so the response exposes body as a String instead of bytes/stream. Status and headers are accessible on the same response.

#### D3 · Why encode the city alone?

An ampersand inside a value would start another query parameter. Encode values then assemble structural separators. Encoding the whole URL also changes those separators.

#### D4 · Why use a URI before building the request?

HttpRequest needs a parsed transport target. HTTP method, headers and timeout are request properties. Without explicit GET, the builder defaults to GET here.

#### D5 · Why max and list rather than a set?

The output keeps ordered duplicate names and ties. State represents the exact best of processed records. Replacing on larger, appending on equal and ignoring smaller preserves it.

#### D6 · Why use BigDecimal.compareTo?

Numeric 4.9 and 4.90 tie even with different scales. BigDecimal.equals would distinguish their scale. Double comparisons are reasonable for some directly parsed finite ratings but do not encode exact decimal equality.

#### D7 · Why clear old winners when rating grows?

Their ratings are all below the new best, so none can qualify due to a later lower/equal value. The prefix invariant is exact, not eventual.

#### D8 · Why use an empty sentinel distinct from zero?

Zero is a valid rating. null means no outlets have been processed. The first parsed value sets it even at zero.

#### D9 · What if page 2 says there are only two pages after page 1 said three?

A changing snapshot defeats stable result guarantees. The lab fails explicitly. A cursor or snapshot token can resolve that issue if the server supports it.

#### D10 · How do you count time and memory?

P HTTP requests with sequential network latency plus N record visits and parsing proportional to payload. Peak ties can be larger than final output, so O(B+Kpeak) drives retained memory.

#### D11 · Can you test without contacting the vendor?

Inject a page provider for deterministic metadata and parsing tests. Add a loopback server to observe actual GET/query encoding/status behavior, without credentials.

#### D12 · What if page 3 fails after some best records?

Fail the whole operation or return an explicitly partial result type. A plain list would otherwise give callers incomplete data presented as complete.

#### D13 · Why restore interrupt status?

The checked exception clears the status. Restoring it preserves cancellation information for callers and outer task infrastructure while surfacing the error.

#### D14 · How does top K with ties differ from top K exactly?

Find the kth threshold with a size-K min-heap, then retain every record at or above it in encounter order. The heap alone cannot enumerate discarded ties. Replay or retain input separately.

#### D15 · Can parallel requests preserve order and bounded space?

Fetch page 1 first, bound the outstanding page range relative to the next ordered reduction, and buffer by page index. Keep concurrency bounded and cancel outstanding work on fail-fast.

#### D16 · What would you retry?

Retry idempotent GET for selected transient failures, with capped attempts, deadline, backoff and jitter. Respect Retry-After. A permanent authorization or input error needs a different correction.

#### D17 · What do DTOs change compared with the tree model?

DTOs give typed named fields and easier reuse; default deserialization may hide missing primitives. Trees expose structural validation directly. Jackson with Spring lands on the same contract with different APIs.

#### D18 · How does mutable offset pagination lose records?

Inserts/removals before a subsequent offset shift its boundary. An observed ID set removes duplicates, but cannot recreate skipped records. Use a stable cursor/snapshot or surface weak consistency.


### E · SQL decisions answers
[Lab and executable references](#lab-e-sql-price-changes)

#### E1 · Where do grouping and partitioning differ?

GROUP BY collapses rows to group outputs. A window repeats a metric on each row while keeping individual row identity for latest selection.

#### E2 · Why not MAX(price) for current?

Latest means greatest changed date. On old 500 and current 100, MAX picks 500. Choose row identity by date and explicit tie policy.

#### E3 · Why do we reference price_history twice in the self-join?

Latest alias identifies the selected row and history alias retains every price for the denominator and sum. Filtering to latest first on the same alias incorrectly shrinks the average.

#### E4 · Which stage uses WHERE and which uses HAVING?

WHERE prunes rows before grouping. HAVING can compare aggregated values after grouping. An outer query can filter already computed average aliases portably.

#### E5 · What makes the threshold strict?

Use >. For 50,150, rounded average 100 gives threshold 150 and equality does not qualify.

#### E6 · Show average rounding changing eligibility.

0.01 and 0.04 average to 0.025. Comparing to 0.0375 would qualify; compare to 1.5×0.03=0.045 and it does not.

#### E7 · Does casting to DECIMAL(10,2) ensure exact math in SQLite?

SQLite uses numeric affinity rather than fixed-scale decimal. Use validated integer cents or a dedicated decimal facility. MySQL DECIMAL is a different numeric type.

#### E8 · What does the named per_product window include?

The whole product partition with no temporal ORDER BY. Adding order can turn it into a default running frame and make past observations have unequal denominators.

#### E9 · How would same-date latest rows otherwise behave?

A MAX(date) join can match multiple histories. Choose a documented tiebreak or return all ties by contract. Greatest ID is deterministic within equal dates even if it is not a time promise.

#### E10 · What happens to rows with null prices?

AVG skips NULL and the local policy excludes it from latest selection as well. If no valid record survives, no product qualifies. An alternate policy can retain a product with unknown current.

#### E11 · Why is NULLIF useful in LAG percentage change?

A zero predecessor gives undefined percentage. NULLIF makes the denominator NULL. A missing predecessor already yields NULL; do not assume it is zero.

#### E12 · What must a calendar rolling average declare?

Exactly which dates belong, whether the current date appears and whether peer rows all enter. ROWS 6 PRECEDING can reach arbitrarily far back across gaps.

#### E13 · How do you calculate the median for even counts?

Rank by price with stable ties, take floor((n+1)/2) and floor((n+2)/2) in 1-based integer arithmetic, and average the selected center rows. Define decimal display without changing the statistic.

#### E14 · What do you count for three increases?

Three transitions need at least four observations. Mark each row whether it exceeded the previous; a three-row window of transition flags must sum to 3.

#### E15 · When would you prefer RANK over ROW_NUMBER?

When equally scored products must share the same cohort position. RANK gaps reflect tied positions; DENSE_RANK selects levels without gaps. ROW_NUMBER returns exactly K rows given enough records.

#### E16 · How do no-history and no-change differ?

NOT EXISTS detects no observations for the chosen time window. A product can have many identical recorded values; comparing consecutive observations detects actual value changes.

#### E17 · What can an index speed up?

Leading product ID aligns groups and date/id supports latest lookup. The aggregate still needs relevant history unless stored precomputed. Plans show actual scan/order choices.

#### E18 · How would you rewrite for suspicious trades?

Partition by account, use an as-of trailing time window excluding candidate, require minimum history, and test a strict threshold. Define how late trades and outliers affect alerting.

### Follow-up chains

- **A · Derivation → bug → new state.** Defend the decreasing right pointer, trace [8,6,4] under capacity 10, then allow negative items and closest target. Replace residual-only feasibility with neighbor distance and remove positive pruning.
- **B · Boundary → failure → contract change.** Count one neighborhood from the sample, correct a missing complement, then handle half-open intervals. Test a touching pair and distinguish empty leaders.
- **C · State → race → durability.** Give a dropped-arrival regression, show a read/put interleaving, then tell what survives after remote success without a durable local acknowledgment.
- **D · Invariant → failure → parallelism.** Trace cross-page ties, specify failure on page 2, then show bounded out-of-order fetching and deterministic output reduction.
- **E · Logical read → numeric edge → scale.** Describe which rows enter AVG, derive the half-cent regression, then inspect what can use the composite index and what still reads history.

</details>

## Worked exercise answers

<details>
<summary>Open after your independent attempt</summary>

Each solution starts with a reference or a property you can test. Use the associated lab code when a solution is labeled runnable. Design exercises use a trace and invariants as their evidence.

### A · Subset choices answers
#### A1 · Exact load

Enumerate masks for the reference. The best valid sum cannot exceed C, so exactly C iff maxUnder(C)=C. Use reachesExactly; cost O(n·2^(ceil(n/2))). Verify both cases and C=0.

#### A2 · Balanced cargo

Reference compare both sides of every assignment. The smaller side never exceeds total/2 and maximizing it minimizes total−2s. Use minimumPartitionDifference. For the small-target boolean case equalPartition reuses PartitionEqualSubsetSum. [1,2,5] fails parity/capacity, [1,5,11,5] succeeds.

#### A3 · Nearest signed load

Reference computes abs(goal−sum) per mask, including overshoots. For each left sum, only the two right neighbors of the residual can minimize distance. Use closestDistance with long; +8 may need a later negative, so positive-only pruning loses valid choices. Seed 411 checks both sides.

#### A4 · Return chosen indices

Reference tracks an optimal mask and reconstructs set bits. Store the right mask in the low bits of its packed sum; bound uses residual with all low bits set. Take the first improving left mask and the largest right mask among that right sum. O(n·2^(ceil(n/2))) time; test selected sum, uniqueness and stable ties.

#### A5 · Exactly K choices

Reference filters masks by bit count. Group right sums by popcount, then search only k−leftCount. Feasibility is stored separately from numeric sum. Test k=0 with negative and nonnegative C, all-negative valid results, infeasible k and random masks. See exactlyK.

#### A6 · Count index subsets

Count all matching mask pairs, including equal sums from distinct indices. Each left residual yields an upper-bound prefix; subtract the strict prefix for equality. Integer domain lets upperBound(residual−1) count that prefix safely in this bounded long range. Reference enumerate masks; seed 411 verifies zeros and signs.

#### A7 · Unlimited copies and counting

Reference tries each quantity bounded by residual. For max, loop capacities upward per weight so the current row permits repeated use. For combination counts initialize ways[0]=1, coins outer; [1+1+1,1+2] gives 2. For ordered sequences amounts outer, [1+1+1,1+2,2+1] gives 3. Large counts require specified modular or arbitrary precision. See unlimitedMax and the repository CoinChange.

#### A8 · Separate profit

Reference picks/skips and compares profit separately from consumed weight. Dense descending DP stores maximum profit at each capacity. Large C: enumerate right weight/profit pairs, sort by weight and prefix-max profit, drop dominated pairs (no less weight and no more profit), search residual. Test duplicate weights with different profits and negative profits. maxProfit is the dense version.

#### A9 · Fewest items on ties

Enumerate feasible masks then compare (sum desc, count asc). In descending DP store both values and replace on higher sum or equal sum/fewer items. Initialize empty (0,0); empty dominates zero-weight optional picks. O(nC) time, O(C) storage. Add C=0 and duplicate equal-value inputs.

#### A10 · Divisible cargo

Enumerate breakpoints for small reference, then exchange any lower-ratio mass for higher-ratio mass until optimal. Sort ratios descending, take each in order, use final fraction. O(n log n). Counterexample for indivisible ratio-greedy: same example has best profit 9 at C=7.

#### A11 · Dynamic stock

On each query rebuild descending DP from active IDs O(nC). Incremental add is easy via one DP row; deletion is not an inverse because several subsets may explain a state. Offline segment tree over event-time active ranges can share rollback work; for approximation choose a declared error policy. Check removing one of equal-valued IDs.

#### A12 · Choose by regime

Brute force for n=15 suits a verified baseline; MITM for n=42 large C; bounded DP/bitsets for n=1000 C=1000. For n and C both large, request structure or approximation; neither exact exponential nor pseudo-polynomial bounds are automatically viable. State memory costs before coding.


### B · Interval objectives answers
#### B1 · Only positive-duration interaction

Brute count strict cross-bound comparisons after removing empties. Optimized count starts < end minus ends ≤ start. Use halfOpenTeam. Test all-empty returns 0 and [1,4),[2,3) gives 2.

#### B2 · Actual team or leaders

Compute leader scores once, then filter by maximum and scan original pairs for one winning neighborhood. O(n log n + output) time; reject enumerating all possible team choices. Test duplicates and unchanged original order. See leaders and members.

#### B3 · Meeting rooms and first conflict

Reference test every start instant. In sorted start/end scan release ends ≤ new start, then add current. For allocated room identities use a min-heap of room end times plus IDs. A shared endpoint alone needs no extra room. Contrast the closed simultaneous variant.

#### B4 · Direct versus indirect

Common group requires an instant, attained at some start; sweep releases earlier ends only. Connectivity merges starts until each next start is strictly beyond current furthest end. Brute compare every pair in graph and BFS. Expected 2 and 4. See simultaneous/connected.

#### B5 · Normalize, insert, remove or intersect

Sort by start and merge when touching by closed policy; normalized insert scans before, overlapping, after. Min removal keeps earliest end, proven by replacing the first selected interval without harming suffix options. Intersection emit max(start) through min(end) when legal, advance earlier ending list. Check [1,2] and [2,3] gives [2,2] closed. Reuse the interval source links in Lab B.

#### B6 · Count active appointments

Linear count reference per query. Sort starts/ends once and use upperBound(time)−lowerBound(time). O(n log n+q log n). The formula uses the same point at both ranks, unlike a leader with a span.

#### B7 · Weight, time precision and mixed bounds

Reference add each positive intersecting follower and leader once. Prefix aggregate over positive weights and add min(0,leaderWeight). Compare endpoint values directly; at equal coordinates order openness according to whether the pair includes the shared point. Test equal rational coordinates and empty intervals. O(n log n) prefix/query work.

#### B8 · Dynamic fixed query versus global best

Rebuild rank arrays as reference. For fixed known endpoint domain, update two Fenwick trees per insertion/deletion and answer using inclusive start prefix minus exclusive end prefix. Global best can change for many leaders; start by recomputing it, then discuss data size and specialized indexes before claiming logarithmic updates.


### C · Delivery and admission answers
#### C1 · Expire state

Brute scan successful history. FIFO evicts ages > k; blocked set has one live event per key. Include exact expiry and many expired keys then a new key. O(n) amortized and active-state memory. See expiring.

#### C2 · Scoped IDs

Reference compare all tuple fields. Use record as HashMap key, sharing delivery transition with original through scoped. Test fields containing delimiter and same user across tenants. O(n) expected.

#### C3 · At most L and hit counter

Scan all successes within window for reference. Keep timestamp deque, evict only >5, then add if size<2. True hit count includes rejection and returns 3 at t=6. Distinguish a time-bucket ring for bounded integer ticks and output with zero hits.

#### C4 · Atomic competition

Barrier-start both workers, use compute with an in-process mapping function, reject simultaneous duplicates, assert return values differ. Check at t+k and t+k+1. Remote send occurs later outside callback. See Reservations and deterministic test.

#### C5 · Event-time batch

Reference sort entries then scan accepted history. Stable sort IDs and map-based decisions, scatter back by original index. O(n log n), O(n) auxiliary. Live stream requires watermark and explicit lateness policy; stable batch calculation cannot give immediate immutable decisions.

#### C6 · Distributed, restart and payment retry

Unique scoped operation ID plus payload fingerprint and durable pending status. Atomic transaction includes outbox event; replay its pending send with the same downstream idempotency key. A conflicting payload is rejected, a completed request returns stored result. A timeout leaves unknown until venue reconciliation or safe retry proves disposition. Test reservation-before-send and acknowledgment-before-persist crash traces; conceptual only.


### D · Paginated reads answers
#### D1 · Filtered count and min cost

Two-pass collect/filter min as reference. Compare numeric options during visit and keep scalar count/min, using explicit empty result for min. O(N) processing and one page retained. Use countMatching for count. Tests at exact rating/vote thresholds, missing matching records and later-page minimum.

#### D2 · Top K including cutoff ties

Sort copy of ratings as reference. Maintain bounded min-heap then replay original records against cutoff, retain duplicates and ties. O(N log k) time plus replay. Test k>N and empty input. See topKWithTies.

#### D3 · Rank and deduplicate

Reference compare original indices for first occurrence. Preserve only first with Set.add; stable sort with separate reversed comparators for rating and votes. Reversing entire comparator also reverses tie policies. O(N+U log U), O(U) plus page storage. See ranked and firstPerId.

#### D4 · One page, grouping and average

Reference group after materialization, then use map of aggregates updated per record. Divide at output with a stated rounding policy and define missing groups. To restrict to page 1 fetch only once. Use DTO when grouping by an optional field like city.

#### D5 · Malformed/missing fields

The local client throws with failing page; an explicitly tagged partial API is another contract. Validate required JSON fields at parse boundary, use BigDecimal.compareTo, and treat optional cost as unknown before using it in ranking if the extension permits missing fields. Test malformed shape, wrong page and invalid ratings.

#### D6 · Retries and failed HTTP

Separate HTTP policy from accumulation. Retry appropriate reads with remaining deadline, bounded attempts and jitter, honoring Retry-After if it fits. Stop on 403, parse failure or cancellation under local policy. A stub should assert call counts and fake-clock delays. Original fails fast; retry policy is a design exercise.

#### D7 · Bounded parallel, offset or cursor

Probe page 1, submit only a window beyond next ordered page; buffer by number, only emit contiguous pages. Failure at 2 cancels later work without silently reporting partial success. A single cursor chain cannot be parallelized unless cursors can be partitioned or preissued. Test held page 2, late completed page 3 and bounded outstanding tasks. Design exercise.

#### D8 · Streaming, caching and observability

Scan each page and retain max/ties; if ties must be streamed without retractions use two passes over the same snapshot or spill ties with generation marker. Bound bytes/page, deadline and outstanding reads. Cache by city plus snapshot/filter, define TTL and invalidation. Measure failures, bytes, attempts and latency without logging credentials.


### E · Analytics and operational constraints answers
#### E1 · Predecessor and successor

Reference traverse ordered partition, then use LAG/LEAD and NULLIF. Need a total ordering to resolve ties; filter latest outside if only latest requested. O(H log H) worst-case sort. See previous_and_next and zero fixture.

#### E2 · Median

Sort each group and index midpoint as reference. ROW_NUMBER and COUNT select one or two center ranks. Avg them with desired display precision and no threshold rounding unless asked. See median.

#### E3 · Seven calendar days

Brute range scan, then join on each row's bounded interval (indexed on product/date) or use a compatible RANGE frame with numeric day keys. ROWS incorrectly counts old rows across gaps. Range join can be quadratic per dense window, so preaggregate sum/count per date if needed. See seven_calendar_days.

#### E4 · Three transitions

Define transitions with LAG; a 3-row sum of increase flags equals 3 exactly for the qualifying window. A constant price resets the chain. Compare against a counter reset on non-increase. Test 3 observations (only 2 transitions) and duplicated dates. See three_increases.

#### E5 · Ranks by brand or category

Partition LAG by product, compute maxima per product, join brand, then rank by score/ID. To preserve ties remove ID from RANK window order and use ID only to order output. For category add a modeled product-category relationship and define multi-category membership. See top_three_per_brand.

#### E6 · No change vs no record

Use NOT EXISTS with both inclusive date bounds for absent records, including no history. For no actual change compute LAG across all earlier history, then search for price != previous in-range. Filtering to the range first hides a change from the pre-range predecessor. See without_recent_changes.

#### E7 · Latest records, duplicate histories, monthly totals

ROW_NUMBER on (date,id) selects fixed count. Define dedup by source/event identity only if replay duplicates should be collapsed. Aggregate to product-month before totaling via ROWS UNBOUNDED PRECEDING; LAG over grouped month yields previous observed month. Generate a calendar grid if missing months must report 0. Use NULLIF to protect zero. See latest_three and monthly_and_running.

#### E8 · Per-account anomaly

Brute scan each candidate's prior key/window. Index account/date/id, range-join by timestamp between lower window bound and current, exclude current with strict order tuple, group and filter COUNT≥3. Preserve exact currency and avoid leakage of future transactions. Test identical timestamp ordering and exactly 50%. Concept exercise.

#### E9 · 100M histories and corrections

One product can seek to a bounded run and obtain latest from the index. Global historical average still measures most rows. Inspect EXPLAIN and estimate bytes, selectivity and sort costs; consider maintained sum/count per product and last selected ID. Correct both aggregate and latest on backfill or deletion, test reconciliation against authoritative history. Query plans are included; production load is conceptual.

[Master index and source links](#master-index)

</details>

## Mock answer keys

<details>
<summary>Open after your independent attempt</summary>

[Mock 1](#mock-1) · [Mock 2](#mock-2) · [Mock 3](#mock-3) · [Java assertions](../../../src/test/java/org/chijai/practice/MockExamTest.java) · [Runnable SQL answers](../../../sql/price-history/mocks/answers.sql)

Use 15 points per DSA task, 20 each for API and SQL, 100 total. For each DSA task award 4 for contract/derivation, 6 for a working result, 3 for adversarial test and 2 for time/space. For each backend task award 5 for contract and correct stages, 9 for correctness, 4 for edges/failure and 2 for cost. Mark time and hints separately. A correct guess without a valid explanation loses reasoning points.

### Mock 1 key

1. **Exact fill.** Compare the feasible maximum to capacity. Use `SubsetVariations.reachesExactly`; 42 items rule out brute force and large capacity rules out dense DP. Empty choice makes C=0 true if tested as extension. With weights [4,4,4] and C=9 the max is 8 so false.
2. **Connections.** Preserve identity, sort endpoint copies, and use starts ≤ e minus ends < s. `TeamFormation.teamSizes` returns one entry per employee in input order. A single point at Integer.MAX_VALUE can join another interval ending there; avoid end+1.
3. **Peak staff.** Sweep sorted starts and remove ends strictly smaller than the current start; update the global count. `TeamFormation.simultaneous`. A touching pair overlaps at one instant, the four-interval touching chain still peaks at 2. O(n log n).
4. **Quota.** Deque per key, evict ages strictly >W, then append only admitted times. `MessageDelivery.atMost`. W=0 retains simultaneous events. Bound per-key deque state by L, with O(n) output and expected amortized O(n) processing.
5. **Filtered count.** `TopRatedFoodOutlets.countMatching(city, pages, outlet -> outlet.rating().compareTo(new BigDecimal("4.5")) >= 0 && outlet.votes() >= 5)`, store the cutoff outside the lambda. One scalar and one page tree. Assert the equality-threshold record counts and failed pages do not yield a partial count.
6. **Price jump.** On nonnull history compute LAG in ascending order and ROW_NUMBER in reverse. Filter rn=1 outside both windows, require previous>0, compare 4×current >5×previous. The SQL answer handles duplicate dates and out-of-order IDs. Try previous=0 and null latest history.

### Mock 2 key

1. **Closest signed.** `SubsetVariations.closestDistance`. Try predecessor and successor of target−left in sorted rights. Empty choice handles target zero; no partial positive pruning with negatives. Long keeps differences safe.
2. **Connected shift.** `TeamFormation.connected`. Sort original pairs by start and carry component max end. A later start beyond it starts a new component. Touching extends the component even when no one interval reaches all the others.
3. **Exactly K.** `SubsetVariations.exactlyK`. Group right half by cardinality, find best sum in need=k−popcount(left), sum as longs. Try K=0 with capacity<0 and a feasible negative sum. Optional makes infeasible distinct.
4. **Expiry.** `MessageDelivery.expiring`. Fixed windows and chronological callbacks imply FIFO expiry. Remove successful keys older than W before attempting insert. An exact-boundary rejected callback does not add another expiry.
5. **Rating cutoff.** Call `readAll`, then `topKWithTies`, map to names. Maintain size K heap for the numeric cutoff; retain all names at or above it in original order. If source is replayable and stable the second pass can be re-fetched. Ack separate costs of sorting/heap and network pages.
6. **Brand levels.** Compute LAG per product, sum strictly positive changes per product, use DENSE_RANK by score only per brand. ID added to the ranking ORDER BY would break ties. Test same-score peers around second level.

### Mock 3 key

1. **Manifest.** `SubsetVariations.selectedIndices`. Keep original identities while searching best half-pair, using masks or immutable pairs. Return selected bits in index order. Verify sum equals the value-only solution and duplicate weights still refer to different indices.
2. **Count eligible.** `SubsetVariations.countSubsets(values, target, false)`. For every left sum, add its sorted right upper-bound index. Keep multiplicity; possible count 2⁴² fits in long. Test empty subset, duplicate zeroes, and infeasible negative residuals.
3. **Winning coordinators.** `TeamFormation.leaders`; score all then retain original IDs with the maximum. Return all with identical intervals. O(n log n) plus output.
4. **Replay.** `MessageDelivery.eventTimeBatch`. Stable sort indices by event time, evaluate actual accepted history, scatter results. Test same-time ties and distinguishing original output order from processing order. Explain why an unbounded live late arrival can force changing a past answer.
5. **Dedup/rank.** `readAll → firstPerId → ranked`; apply first-seen before sorting so a later better duplicate cannot win. Use BigDecimal numeric compare, separate vote direction and increasing cost. Stable sorting preserves exact ties. Use valid unique IDs in the input schema.
6. **Coverage.** Date/price eligibility lives in the LEFT JOIN, not WHERE. COUNT(h.id) ignores unmatched padding. Use cent arithmetic with NULLIF count 0. Try all-null history, a date exactly as_of−6 and a future record.

### Mini-exam keys

- A uses the cardinality groups in [Lab A](#lab-a-subset-capacity) and the signed enumeration test.
- B gets closed peak 2 and closed team 3; excluding the empty interval and touching endpoint yields half-open peak 1 and team 1. See [Lab B](#lab-b-team-formation).
- C expiry boundary, set and queue invariant are in [Lab C](#lab-c-message-delivery). Check scoped tuple equality and timestamp ordering.
- D use [Lab D](#lab-d-rest-outlets), filter before applying the best/tie accumulator, throw on failed page and test an empty result.
- E compute prior from the unfiltered price sequence before filtering the latest result. The example latest 4 has previous 1. See [Mock 1 SQL solution](../../../sql/price-history/mocks/answers.sql).

</details>

## Implementation report

### What was reused and what changed

| Artifact | Repository placement and reuse |
| --- | --- |
| Single study entry point | This README contains all six reconstructed contracts, five derivations, 90 adversarial Q&As, 43 coding/design variants, 42 related public problems, timed prompts, answer keys and the two study routes. Walkthroughs and all answer banks are reachable from this file. |
| Subset selection | [SubsetCapacity.java](../../../src/main/java/org/chijai/day9/dp/session2/SubsetCapacity.java) has both wrappers and six strategies (brute, memo, dense, sparse, bitset, and MITM with two ways to pair). [SubsetVariations.java](../../../src/main/java/org/chijai/day9/dp/session2/SubsetVariations.java) has the priority mutations and calls the existing [PartitionEqualSubsetSum.java](../../../src/main/java/org/chijai/day9/dp/session2/PartitionEqualSubsetSum.java) for its small-capacity equal-partition contract. |
| Interval lab | [TeamFormation.java](../../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/TeamFormation.java) is beside the existing sort/heap/greedy implementations. It calls the existing [lower bound](../../../src/main/java/org/chijai/patterns/binarysearch/BinarySearchPatternLab.java). |
| Backend labs | [MessageDelivery.java](../../../src/main/java/org/chijai/design/lld/MessageDelivery.java) and [TopRatedFoodOutlets.java](../../../src/main/java/org/chijai/design/lld/TopRatedFoodOutlets.java) sit beside LoggerRateLimiterV4 and ApiIntegrationExample. Those examples informed the queue expiry and transport seam. Each original has its own boundary behavior. |
| Tests and fixtures | [Subset](../../../src/test/java/org/chijai/day9/dp/session2/SubsetCapacityTest.java), [intervals](../../../src/test/java/org/chijai/day1/Arrays/session4/Intervals/TeamFormationTest.java), [delivery](../../../src/test/java/org/chijai/design/lld/MessageDeliveryTest.java), [REST](../../../src/test/java/org/chijai/design/lld/TopRatedFoodOutletsTest.java), [mocks](../../../src/test/java/org/chijai/practice/MockExamTest.java), and [fixture pages](../../../src/test/resources/mastery/outlets/). |
| SQL lab | [Schema](../../../sql/price-history/schema.sql), [sample and adversarial inserts](../../../sql/price-history/fixtures.sql), [five queries](../../../sql/price-history/queries.sql), [eight variations](../../../sql/price-history/variations.sql), [MySQL reference](../../../sql/price-history/mysql-window.sql), [Python verifier](../../../sql/price-history/verify.py). SQLite ships with the local Python installation. |
| Starter artifacts | [Java](mocks/MockStarter.java), [SQL](../../../sql/price-history/mocks/starter.sql) and separate [runnable SQL answers](../../../sql/price-history/mocks/answers.sql). |
| Integration | [Maven](../../../pom.xml) adds Gson 2.10.1 for response parsing and a scoped compiler/test profile. The [interview cockpit](../../interview/README.md) points to study routes that reuse these labs. Existing notes, unrelated code and pending edits were preserved. |

### Original lab verification

These are the original suite results before the later trading-ledger extension. The paths below use the current shared layout.

| Command from repository root | Observed result |
| --- | --- |
| `mvn -B -o -Passessment-mastery test` | 22 passed, 3 opt-in size tests skipped, zero failures or errors. JDK 17 and Java release 17. |
| `mvn -B -o -Passessment-mastery '-Dmastery.perf=true' clean test` | 25 passed, no skips, failures or errors. One run measured 440.6 ms for two 42-item subset cases, 138.3 ms for 200,000 intervals and 44.9 ms for 100,000 deliveries. Fixture smoke measurements are machine-specific. |
| `py -3 sql/price-history/verify.py --explain` | SQLite 3.50.4 passed 5 equivalent forms, 8 variants and 3 mock queries. Five forms agreed with the Decimal oracle over 120 datasets (seed 51872). Query plans printed successfully. |
| `javac --release 17 -d <temp-dir> dsa-review/solutions/assessment-labs/mocks/MockStarter.java` | Starter compiled independently. |
| `mvn -B test` before edits | Exit 1 during compile. Existing duplicate PTR classes (including Side, Result, Account and Order) and an unrelated CashAllocationMarginBreach type error block the full build. The optional profile isolates the new labs. |

The Java differential checks cover 700 capacity and reconstruction cases, 250 signed/count/cardinality cases, 650 interval sets, 300 boundary arrays over 23 targets each, 800 delivery histories and 180 paginated catalogs. Seeds and the input are part of assertion diagnostics. The REST loopback case also exercises UTF-8 query encoding, actual request order, a 503 failure and stable tie output.

### Remaining gaps and assumptions

- Assessment prompts use the supplied reconstruction. Ordering for delivery is an explicit assumption, same-date SQL policy is local, and current employer questions and hidden outcomes remain unknown.
- SQLite fixture output was executed. The MySQL query is a reference and has no local MySQL verification. No vendor endpoint was contacted. The live wrapper has local transport verification with a loopback URL.
- Production extensions such as Redis reservation, a Spring admission endpoint, durable database state, rate limiting across nodes, parallel cursor/page policies and retries have design exercises and failure traces. The runnable scope is Java 17 in-process admission and REST reads plus exact local SQL. External infrastructure and load claims remain unverified.
- Some public transfer problems are deliberately challenge-only. Their related source or cue describes the difference in constraints. Practice website availability and any retake entitlement depend on the user’s account.
