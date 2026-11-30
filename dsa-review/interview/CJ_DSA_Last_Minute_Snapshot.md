# DSA Last-Minute Revision Snapshot

Pick the pattern you want to refresh. Read the problem name, recall the invariant and one edge case, then open **Java** to check your approach.

Problem names open LeetCode unless the row names another source or a PDF variant. A class or method beside **Java** points you to the right implementation in a shared file.

## Arrays, hash maps and bit operations

| Problem | Local Java | Recall cue |
| --- | --- | --- |
| [1. Two Sum](https://leetcode.com/problems/two-sum/) | [Java](../../src/main/java/org/chijai/day1/Arrays/session2/Three3Sum2Sum.java) · `twoSum` | Look up the complement before storing the current index. |
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | [Java](../../src/main/java/org/chijai/day1/Arrays/session3/StockSeries1.java) · `LC121Optimal.maxProfit` | Track the minimum earlier price and the best sell profit. |
| [217. Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `containsDuplicate` | A failed set insertion exposes the first duplicate. |
| [169. Majority Element](https://leetcode.com/problems/majority-element/) | [Java](../../src/main/java/org/chijai/day1/Arrays/session2/MajorityElement.java) · `majorityElement` | Cancel pairs of different values. The guaranteed majority survives. |
| [383. Ransom Note](https://leetcode.com/problems/ransom-note/) | [Java](../../src/main/java/org/chijai/day1/Arrays/session1/RansomNote.java) · `canConstruct` | Count available letters and consume one per requested letter. |
| [238. Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | [Java](../../src/main/java/org/chijai/day3/session2/prefix/suffix/ProductOfArrayExceptSelf.java) · `productExceptSelf` | Write prefix products, then multiply by a running suffix. |
| [15. 3Sum](https://leetcode.com/problems/3sum/) | [Java](../../src/main/java/org/chijai/day1/Arrays/session2/Three3Sum2Sum.java) · `threeSum` | Sort, fix one value, scan with two pointers and skip duplicates. |
| [75. Sort Colors](https://leetcode.com/problems/sort-colors/) | [Java](../../src/main/java/org/chijai/day1/Arrays/session1/SortColors.java) · `sortColors` | Partition into 0s, unknowns and 2s. Recheck the item swapped from the right. |
| [11. Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | [Java](../../src/main/java/org/chijai/day1/Arrays/session2/ContainerWithMostWater.java) · `maxArea` | The shorter wall limits current area. Move that pointer inward. |
| [128. Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `longestConsecutive` | Start a run only at a value whose predecessor is absent. |
| [1431. Kids With the Greatest Number of Candies](https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `kidsWithCandies` | Find the maximum once and compare each value plus the extra candies. |
| [1338. Reduce Array Size to The Half](https://leetcode.com/problems/reduce-array-size-to-the-half/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `minSetSize` | Remove values in descending frequency until half the array is gone. |
| [1636. Sort Array by Increasing Frequency](https://leetcode.com/problems/sort-array-by-increasing-frequency/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `frequencySort` | Sort by ascending count, then descending numeric value for ties. |
| [67. Add Binary](https://leetcode.com/problems/add-binary/) | [Java](../../src/main/java/org/chijai/day10/session2/AddBinary.java) · `addBinary` | Work right to left, accumulating a binary carry. |
| [371. Sum of Two Integers](https://leetcode.com/problems/sum-of-two-integers/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `getSum` | XOR gives the sum without carries. Shift the shared set bits to form carries. |
| [191. Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `hammingWeight` | Clear the lowest set bit until the value is zero. |
| [338. Counting Bits](https://leetcode.com/problems/counting-bits/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `countBits` | Reuse the count for i shifted right and add i's low bit. |
| [268. Missing Number](https://leetcode.com/problems/missing-number/) | [Java](../../src/main/java/org/chijai/day10/session2/MissingNumber.java) · `missingNumber` | XOR all input values and all expected values. Pairs cancel. |
| [190. Reverse Bits](https://leetcode.com/problems/reverse-bits/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `reverseBits` | Move the low input bit into the result 32 times using an unsigned shift. |
| [168. Excel Sheet Column Title](https://leetcode.com/problems/excel-sheet-column-title/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `convertToTitle` | Subtract one before each base-26 step because the alphabet is one-indexed. |

## Intervals and binary search

| Problem | Local Java | Recall cue |
| --- | --- | --- |
| [56. Merge Intervals](https://leetcode.com/problems/merge-intervals/) | [Java](../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/IntervalSortByStart.java) · `MergeIntervals.merge` | Sort by start. Extend the last merged end while ranges overlap. |
| [57. Insert Interval](https://leetcode.com/problems/insert-interval/) | [Java](../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/IntervalSortByStart.java) · `insert` | Emit intervals before the new range, merge overlaps, then emit the rest. |
| [435. Non-overlapping Intervals](https://leetcode.com/problems/non-overlapping-intervals/) | [Java](../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/IntervalGreedyByEnd.java) · `eraseOverlapIntervals` | Keep the earliest ending compatible interval so later options stay open. |
| [252. Meeting Rooms](https://leetcode.com/problems/meeting-rooms/) · Premium | [Java](../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/IntervalSortByStart.java) · `canAttendMeetings` | Sort by start. Any start before the previous end is a conflict. |
| [253. Meeting Rooms II](https://leetcode.com/problems/meeting-rooms-ii/) · Premium | [Java](../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/IntervalActiveMinHeap.java) · `MeetingRoomsIISortedStartsEnds.minMeetingRooms` | Sort starts and ends. Release a room when its end is at or before the next start. |
| [704. Binary Search](https://leetcode.com/problems/binary-search/) | [Java](../../src/main/java/org/chijai/day2/session1/BinarySearch.java) · `search` | Maintain sorted bounds and discard the half that cannot contain the target. |
| [278. First Bad Version](https://leetcode.com/problems/first-bad-version/) | [Java](../../src/main/java/org/chijai/day2/session1/BinarySearch.java) · `FirstBadVersion` | If mid is bad, keep it as the right bound. Find the first true predicate. |
| [33. Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) | [Java](../../src/main/java/org/chijai/day2/session1/SearchRange.java) · `SearchRotatedArray` | Identify the sorted half and test whether the target fits its bounds. |
| [153. Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `findMin` | Compare mid to the right endpoint to decide where the pivot can be. |
| [981. Time Based Key-Value Store](https://leetcode.com/problems/time-based-key-value-store/) | [Java](../../src/main/java/org/chijai/day2/session3/TimeBasedKeyValueStore.java) · `OptimalTimeMap` | Keep sorted timestamps per key and binary search for the last eligible value. |
| [1235. Maximum Profit in Job Scheduling](https://leetcode.com/problems/maximum-profit-in-job-scheduling/) | [Java](../../src/main/java/org/chijai/day2/session3/MaximumProfitInJobScheduling.java) · `jobScheduling` | Sort by end and compare skip with profit plus the last compatible job. |
| [2008. Maximum Earnings From Taxi](https://leetcode.com/problems/maximum-earnings-from-taxi/) | [Java](../../src/main/java/org/chijai/revision/MixedDsaPracticeSolutions.java) · `maximumTaxiEarnings` | Sort by end. Take a ride plus the best compatible prefix, or skip it. |

## Strings and sliding windows

| Problem | Local Java | Recall cue |
| --- | --- | --- |
| [125. Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | [Java](../../src/main/java/org/chijai/day3/session3/ValidPalindrome.java) · `isPalindrome` | Skip punctuation and compare normalized characters from both ends. |
| [242. Valid Anagram](https://leetcode.com/problems/valid-anagram/) | [Java](../../src/main/java/org/chijai/day3/session3/ValidAnagram.java) · `isAnagram` | Match character counts. Define alphabet handling from the input contract. |
| [409. Longest Palindrome](https://leetcode.com/problems/longest-palindrome/) | [Java](../../src/main/java/org/chijai/day3/session3/LongestPalindrome.java) · `longestPalindrome` | Use every available pair and at most one odd center. |
| [49. Group Anagrams](https://leetcode.com/problems/group-anagrams/) | [Java](../../src/main/java/org/chijai/day3/session3/GroupAnagrams.java) · `groupAnagrams` | Group by a sorted string or a fixed-alphabet count signature. |
| [3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | [Java](../../src/main/java/org/chijai/day3/session1/LongestSubString.java) · `lengthOfLongestSubstring` | Move left past the previous occurrence without moving left backward. |
| [713. Subarray Product Less Than K](https://leetcode.com/problems/subarray-product-less-than-k/) | [Java](../../src/main/java/org/chijai/revision/MixedDsaPracticeSolutions.java) · `subarrayProductLessThanK` | For positive values, shrink until valid, then count every suffix ending at right. |
| [2062. Count Vowel Substrings of a String](https://leetcode.com/problems/count-vowel-substrings-of-a-string/) | [Java](../../src/main/java/org/chijai/revision/MixedDsaPracticeSolutions.java) · `countVowelSubstrings` | Split at consonants. Subtract vowel-only windows with at most four distinct vowels from those with at most five. |
| [2904. Shortest and Lexicographically Smallest Beautiful String](https://leetcode.com/problems/shortest-and-lexicographically-smallest-beautiful-string/) | [Java](../../src/main/java/org/chijai/revision/MixedDsaPracticeSolutions.java) · `shortestBeautifulSubstring` | For each start, stop at the kth one. Compare candidate length first, then lexicographic order. |
| [159. Longest Substring with At Most Two Distinct Characters](https://leetcode.com/problems/longest-substring-with-at-most-two-distinct-characters/) · Premium | [Java](../../src/main/java/org/chijai/day3/session1/AtMostKDistinct.java) · `k = 2` | Track frequencies and shrink when a third distinct character enters. Call the general routine with `k = 2`. |
| [340. Longest Substring with At Most K Distinct Characters](https://leetcode.com/problems/longest-substring-with-at-most-k-distinct-characters/) · Premium | [Java](../../src/main/java/org/chijai/day3/session1/AtMostKDistinct.java) · `lengthOfLongestSubstringAtMostKDistinct` | Shrink until the count map contains at most k keys. |
| [424. Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) | [Java](../../src/main/java/org/chijai/day3/session1/LongestRepeatingCharacterReplacement.java) · `characterReplacement` | The window needs length minus its largest frequency replacements. |
| [76. Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) | [Java](../../src/main/java/org/chijai/day3/session1/MinimumWindowSubstring.java) · `minWindow` | Count satisfied requirements. After covering all, shrink to the smallest valid window. |
| [438. Find All Anagrams in a String](https://leetcode.com/problems/find-all-anagrams-in-a-string/) | [Java](../../src/main/java/org/chijai/day3/session1/FindAllAnagramsInAString.java) · `findAnagrams` | Maintain counts of a fixed-size window equal to the pattern length. |
| [8. String to Integer (atoi)](https://leetcode.com/problems/string-to-integer-atoi/) | [Java](../../src/main/java/org/chijai/day3/session3/StringToIntegerAtoi.java) · `myAtoi` | Read sign and digits, checking the bound before multiplying. |
| [5. Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/) | [Java](../../src/main/java/org/chijai/day3/session3/LongestPalindromicSubstring.java) · `longestPalindrome` | Expand around both odd and even centers and save the best bounds. |
| [647. Palindromic Substrings](https://leetcode.com/problems/palindromic-substrings/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `countSubstrings` | Expand around each center and count every successful expansion. |
| [271. Encode and Decode Strings](https://leetcode.com/problems/encode-and-decode-strings/) · Premium | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `StringListCodec` | Use length-prefixed blocks so any payload character is allowed. |
| [686. Repeated String Match](https://leetcode.com/problems/repeated-string-match/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `repeatedStringMatch` | Try just enough copies to cover the pattern plus one boundary-crossing copy. |
| [451. Sort Characters By Frequency](https://leetcode.com/problems/sort-characters-by-frequency/) | [Java](../../src/main/java/org/chijai/day7/session1/heap/HeapSort.java) · `frequencySort` | Count characters, then emit them in descending frequency. |
| [443. String Compression](https://leetcode.com/problems/string-compression/) | [Java](../../src/main/java/org/chijai/day3/session3/StringCompression.java) · `compress` | Flush each run through a write pointer and write multi-digit counts in order. |
| [1768. Merge Strings Alternately](https://leetcode.com/problems/merge-strings-alternately/) | [Java](../../src/main/java/org/chijai/revision/MixedDsaPracticeSolutions.java) · `mergeAlternately` | Append one character from each string while either has input. |
| [796. Rotate String](https://leetcode.com/problems/rotate-string/) | [Java](../../src/main/java/org/chijai/revision/MixedDsaPracticeSolutions.java) · `rotateString` | Check equal lengths, then look for the goal in the doubled source. |
| [696. Count Binary Substrings](https://leetcode.com/problems/count-binary-substrings/) | [Java](../../src/main/java/org/chijai/revision/MixedDsaPracticeSolutions.java) · `countBinarySubstrings` | A boundary contributes the smaller of its two adjacent run lengths. |

## Stack and queue

| Problem | Local Java | Recall cue |
| --- | --- | --- |
| [20. Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | [Java](../../src/main/java/org/chijai/day5/stack/session3/ValidParentheses.java) · `Optimal.isValid` | Push expected closers. Match each closing token against the top. |
| [2696. Minimum String Length After Removing Substrings](https://leetcode.com/problems/minimum-string-length-after-removing-substrings/) | [Java](../../src/main/java/org/chijai/revision/MixedDsaPracticeSolutions.java) · `minimumLengthAfterRemovingSubstrings` | Use a stack so deleting AB or CD exposes any new adjacent pair. |
| [844. Backspace String Compare](https://leetcode.com/problems/backspace-string-compare/) | [Java](../../src/main/java/org/chijai/revision/MixedDsaPracticeSolutions.java) · `backspaceCompare` | Simulate typing with a stack. For constant space, use `backspaceCompareConstantSpace` and scan backward with skip counts. |
| [232. Implement Queue using Stacks](https://leetcode.com/problems/implement-queue-using-stacks/) | [Java](../../src/main/java/org/chijai/day5/stack/session2/StackQueue.java) · `MyQueueOptimal` | Push into input. Reverse into output only when output is empty. |
| [225. Implement Stack using Queues](https://leetcode.com/problems/implement-stack-using-queues/) | [Java](../../src/main/java/org/chijai/day5/stack/session2/StackQueue.java) · `MyStackOptimal` | Rotate older values behind the newest after every push. |
| [150. Evaluate Reverse Polish Notation](https://leetcode.com/problems/evaluate-reverse-polish-notation/) | [Java](../../src/main/java/org/chijai/day5/stack/session3/EvalRPN.java) · `evalRPN` | Pop right, then left, before a noncommutative operation. |
| [155. Min Stack](https://leetcode.com/problems/min-stack/) | [Java](../../src/main/java/org/chijai/day5/stack/session2/MinStackDesign.java) · `MinStack` | Track the minimum at each depth or keep a duplicate-aware min stack. |
| [42. Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) | [Java](../../src/main/java/org/chijai/day3/session2/prefix/suffix/TrappingRainwater.java) · `trap` | The side with the lower running maximum determines its trapped water. |
| [224. Basic Calculator](https://leetcode.com/problems/basic-calculator/) | [Java](../../src/main/java/org/chijai/day5/stack/session3/BasicCalculator.java) · `calculate` | Store the subtotal and sign when entering parentheses. |
| [84. Largest Rectangle in Histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/) | [Java](../../src/main/java/org/chijai/day5/stack/session1/monotonic/LargestRectangle.java) · `largestRectangleArea` | Pop taller bars when a smaller bar fixes their right boundary. |

## Linked lists and cache building blocks

| Problem | Local Java | Recall cue |
| --- | --- | --- |
| [160. Intersection of Two Linked Lists](https://leetcode.com/problems/intersection-of-two-linked-lists/) | [Java](../../src/main/java/org/chijai/day4/LinkedList/session1/Intersection.java) · `LengthAlignmentSolution.getIntersectionNode` | Align remaining lengths. Compare node identity. |
| [21. Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) | [Java](../../src/main/java/org/chijai/day4/LinkedList/session4/Merge2SortedLists.java) · `mergeTwoLists` | Use a dummy head, splice the smaller node, then attach the remaining list. |
| [141. Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) | [Java](../../src/main/java/org/chijai/day4/LinkedList/session1/LinkedListCycle.java) · `hasCycle` | Advance fast by two and slow by one. A meeting proves a cycle. |
| [142. Linked List Cycle II](https://leetcode.com/problems/linked-list-cycle-ii/) | [Java](../../src/main/java/org/chijai/day4/LinkedList/session4/LinkedListCycleII.java) · `detectCycle` | After a meeting, walk one pointer from head and one from the meeting point. |
| [876. Middle of the Linked List](https://leetcode.com/problems/middle-of-the-linked-list/) | [Java](../../src/main/java/org/chijai/day4/LinkedList/session4/MiddleOfLinkedList.java) · `middleNode` | When fast finishes, slow has covered half the list. |
| [206. Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) | [Java](../../src/main/java/org/chijai/day4/LinkedList/session1/ReverseLinkedList.java) · `reverseList` | Save next before reversing the current link. |
| [19. Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) | [Java](../../src/main/java/org/chijai/day4/LinkedList/session1/RemoveNthFromEnd.java) · `removeNthFromEnd` | Use a dummy and an n-node gap so deleting the head works. |
| [143. Reorder List](https://leetcode.com/problems/reorder-list/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `reorderList` | Split in half, reverse the second half, then weave. |
| [24. Swap Nodes in Pairs](https://leetcode.com/problems/swap-nodes-in-pairs/) | [Java](../../src/main/java/org/chijai/day4/LinkedList/session2/ReverseLinkedListNodesK.java) · `swapPairs` | Rewire complete pairs using a predecessor. Leave a lone tail unchanged. |
| [2. Add Two Numbers](https://leetcode.com/problems/add-two-numbers/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `addTwoNumbers` | Walk both lists together and keep the carry after either list runs out. |
| [146. LRU Cache](https://leetcode.com/problems/lru-cache/) | [Java](../../src/main/java/org/chijai/day4/LinkedList/session3/LruCache.java) · `LRUCache` | Map keys to list nodes. Move every accessed node to the most recent end. |
| [460. LFU Cache](https://leetcode.com/problems/lfu-cache/) | [Java](../../src/main/java/org/chijai/revision/MixedDsaPracticeSolutions.java) · `LFUCache` | Keep a list per frequency, recency within each list, and the minimum frequency. |
| [706. Design HashMap](https://leetcode.com/problems/design-hashmap/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `MyHashMap` | Resolve collisions by bucket. Support update and remove as well as insert. |

## Binary trees and BSTs

| Problem | Local Java | Recall cue |
| --- | --- | --- |
| [226. Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | [Java](../../src/main/java/org/chijai/day6/trees/session3/InvertBinaryTree.java) · `invertTree` | Swap the children and visit each subtree. |
| [110. Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) | [Java](../../src/main/java/org/chijai/day6/trees/session3/BinaryTree.java) · `isBalanced` | Return subtree heights bottom-up and propagate an imbalance sentinel. |
| [104. Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | [Java](../../src/main/java/org/chijai/day6/trees/session3/BinaryTree.java) · `MaximumDepth.maxDepth` | Return one plus the larger child depth. |
| [111. Minimum Depth of Binary Tree](https://leetcode.com/problems/minimum-depth-of-binary-tree/) | [Java](../../src/main/java/org/chijai/day6/trees/session3/BinaryTree.java) · `MinimumDepthBfs.minDepth` | Stop BFS at the first leaf. A missing child does not end a path. |
| [543. Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) | [Java](../../src/main/java/org/chijai/day6/trees/session3/BinaryTree.java) · `diameterOfBinaryTree` | Return one branch's height and separately score paths using both branches. |
| [102. Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) | [Java](../../src/main/java/org/chijai/day6/trees/session1/BinaryTreeTraversal.java) · `levelOrder` | Process a snapshot of the queue size for each level. |
| [107. Binary Tree Level Order Traversal II](https://leetcode.com/problems/binary-tree-level-order-traversal-ii/) | [Java](../../src/main/java/org/chijai/day6/trees/session1/BinaryTreeTraversal.java) · `levelOrderBottom` | Collect BFS levels and reverse the level order. |
| [987. Vertical Order Traversal of a Binary Tree](https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/) | [Java](../../src/main/java/org/chijai/day6/trees/session1/BinaryTreeTraversal.java) · `verticalTraversal` | Collect coordinates and sort by column, row, then value. |
| [236. Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) | [Java](../../src/main/java/org/chijai/day6/trees/session1/LCA.java) · `lowestCommonAncestor` | Bubble up a target from each subtree. A merge identifies their ancestor. |
| [199. Binary Tree Right Side View](https://leetcode.com/problems/binary-tree-right-side-view/) | [Java](../../src/main/java/org/chijai/day6/trees/session1/BinaryTreeSideView.java) · `rightSideView` | Record the last node from each left-to-right BFS level. |
| [105. Construct Binary Tree from Preorder and Inorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) | [Java](../../src/main/java/org/chijai/day6/trees/session2/ConstructTree.java) · `buildTree` | Preorder picks root first. Inorder splits the two subtrees. |
| [106. Construct Binary Tree from Inorder and Postorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-inorder-and-postorder-traversal/) | [Java](../../src/main/java/org/chijai/day6/trees/session2/ConstructTree.java) · `buildTree` | Read postorder backward and build right before left. |
| [297. Serialize and Deserialize Binary Tree](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/) | [Java](../../src/main/java/org/chijai/day6/trees/session2/SerializeAndDeserializeBinaryTree.java) · `serialize` | Write null markers so the traversal preserves structure. |
| [100. Same Tree](https://leetcode.com/problems/same-tree/) | [Java](../../src/main/java/org/chijai/day6/trees/session2/SerializeAndDeserializeBinaryTree.java) · `sameTree helper` | Compare values and child positions recursively. Two nulls match. |
| [124. Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/) | [Java](../../src/main/java/org/chijai/day6/trees/session4/BinaryTreePathProblems.java) · `maxPathSum` | Score both positive branches at a node. Return only one branch to its parent. |
| [572. Subtree of Another Tree](https://leetcode.com/problems/subtree-of-another-tree/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `isSubtree` | At a candidate root, compare the entire structure against the target. |
| [108. Convert Sorted Array to Binary Search Tree](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `sortedArrayToBST` | Use the middle index as root to balance both halves. |
| [101. Symmetric Tree](https://leetcode.com/problems/symmetric-tree/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `isSymmetric` | Compare opposite children in mirrored pairs. |
| [235. Lowest Common Ancestor of a Binary Search Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) | [Java](../../src/main/java/org/chijai/day6/trees/session1/LCA_BST.java) · `lowestCommonAncestor` | Descend only if both targets are on the same side. |
| [94. Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/) | [Java](../../src/main/java/org/chijai/day6/trees/session1/BinaryTreeInorderTraversal.java) · `inorderTraversal` | Push the left spine, then visit and take the right subtree. |
| [98. Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | [Java](../../src/main/java/org/chijai/day6/trees/session3/ValidateBST.java) · `isValidBST` | Propagate exclusive ancestor bounds or check strictly increasing inorder. |
| [230. Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | [Java](../../src/main/java/org/chijai/day6/trees/session3/KthSmallestElementInBST.java) · `kthSmallest` | Stop inorder traversal after k visits. |

## Heaps and streaming

| Problem | Local Java | Recall cue |
| --- | --- | --- |
| [973. K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/) | [Java](../../src/main/java/org/chijai/day7/session1/heap/KClosestPointsToOrigin.java) · `kClosest` | Keep a size-k max-heap by squared distance or partition with quickselect. |
| [703. Kth Largest Element in a Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/) | [Java](../../src/main/java/org/chijai/day7/session1/heap/KthLargestInStream.java) · `Optimal.add` | Keep the largest k values in a min-heap. Its root is kth largest. |
| [621. Task Scheduler](https://leetcode.com/problems/task-scheduler/) | [Java](../../src/main/java/org/chijai/day7/session1/heap/TaskScheduler.java) · `leastInterval` | The largest frequency and ties determine the gaps. Compare with total tasks. |
| [295. Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) | [Java](../../src/main/java/org/chijai/day7/session1/heap/Median.java) · `MedianFinder` | Maintain two ordered heaps with sizes differing by at most one. |
| [23. Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/) | [Java](../../src/main/java/org/chijai/day4/LinkedList/session4/MergeKSortedLists.java) · `mergeKLists` | Heap the frontier node of each list. Replace each popped node with its successor. |
| [347. Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | [Java](../../src/main/java/org/chijai/day7/session1/heap/TopKFrequentElements.java) · `LC347` | Count first, then select with a bounded heap or frequency buckets. |
| [692. Top K Frequent Words](https://leetcode.com/problems/top-k-frequent-words/) | [Java](../../src/main/java/org/chijai/day7/session1/heap/TopKFrequentElements.java) · `LC692` | Rank by count, using lexicographic order to break ties. |
| [1387. Sort Integers by The Power Value](https://leetcode.com/problems/sort-integers-by-the-power-value/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `getKth` | Memoize Collatz step counts and sort by power, then number. |
| [480. Sliding Window Median](https://leetcode.com/problems/sliding-window-median/) | [Java](../../src/main/java/org/chijai/day7/session1/heap/SlidingWindowMedian.java) · `medianSlidingWindow` | Maintain two halves and handle outgoing values, including duplicates. |

## Backtracking and tries

| Problem | Local Java | Recall cue |
| --- | --- | --- |
| [46. Permutations](https://leetcode.com/problems/permutations/) | [Java](../../src/main/java/org/chijai/day11/backtracking/session1/Permutations.java) · `permute` | Choose any unused index, recurse, then undo the choice. |
| [47. Permutations II](https://leetcode.com/problems/permutations-ii/) | [Java](../../src/main/java/org/chijai/day11/backtracking/session1/Permutations.java) · `permuteUnique` | Sort first and skip a duplicate when its previous twin is still unused. |
| [78. Subsets](https://leetcode.com/problems/subsets/) | [Java](../../src/main/java/org/chijai/day11/backtracking/session1/Subsets.java) · `subsets` | Choose from increasing indices to enumerate each subset once. |
| [90. Subsets II](https://leetcode.com/problems/subsets-ii/) | [Java](../../src/main/java/org/chijai/day11/backtracking/session1/Subsets.java) · `subsetsWithDup` | Sort and skip equal values at the same recursion depth. |
| [17. Letter Combinations of a Phone Number](https://leetcode.com/problems/letter-combinations-of-a-phone-number/) | [Java](../../src/main/java/org/chijai/day11/backtracking/session1/LetterCombinationsOfAPhoneNumber.java) · `letterCombinations` | Choose one letter per digit and undo it when returning. |
| [39. Combination Sum](https://leetcode.com/problems/combination-sum/) | [Java](../../src/main/java/org/chijai/day11/backtracking/session1/CombinationSum.java) · `combinationSum` | Allow reuse by recursing from the chosen index. Keep indices nondecreasing. |
| [93. Restore IP Addresses](https://leetcode.com/problems/restore-ip-addresses/) | [Java](../../src/main/java/org/chijai/revision/MixedDsaPracticeSolutions.java) · `restoreIpAddresses` | Choose four segments. Reject leading zeros and values above 255. |
| [208. Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) | [Java](../../src/main/java/org/chijai/day10/session1/trie/TriePrefix.java) · `Trie` | Follow one edge per character. Mark ends separately from path existence. |
| [211. Design Add and Search Words Data Structure](https://leetcode.com/problems/design-add-and-search-words-data-structure/) | [Java](../../src/main/java/org/chijai/day10/session1/trie/TrieWordDictionary.java) · `WordDictionary` | For a dot, branch over all existing children. |
| [212. Word Search II](https://leetcode.com/problems/word-search-ii/) | [Java](../../src/main/java/org/chijai/day10/session1/trie/WordSearchII.java) · `findWords` | Walk the board along trie edges and prune absent prefixes. |
| [140. Word Break II](https://leetcode.com/problems/word-break-ii/) | [Java](../../src/main/java/org/chijai/day8/graph/session3/WordBreak.java) · `WordBreakII.wordBreak` | Match each dictionary prefix and memoize all sentences for the remaining suffix. |
| [Hotel Reviews](https://www.interviewbit.com/problems/hotel-reviews/) · InterviewBit | [Java](../../src/main/java/org/chijai/day10/session1/trie/HotelReviews.java) · `Optimal.solve` | Split hints and reviews into words. Sort by matched-word count, preserving ties. |

## Graphs and grids

| Problem | Local Java | Recall cue |
| --- | --- | --- |
| [54. Spiral Matrix](https://leetcode.com/problems/spiral-matrix/) | [Java](../../src/main/java/org/chijai/day1/Arrays/session1/SpiralMatrix.java) · `spiralOrder` | Shrink four boundaries and recheck them before the return passes. |
| [73. Set Matrix Zeroes](https://leetcode.com/problems/set-matrix-zeroes/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `setZeroes` | Use the first row and column as markers and retain their own zero flags. |
| [48. Rotate Image](https://leetcode.com/problems/rotate-image/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `rotate` | Transpose the square matrix, then reverse each row. |
| [733. Flood Fill](https://leetcode.com/problems/flood-fill/) | [Java](../../src/main/java/org/chijai/day8/graph/session1/FloodFill.java) · `floodFill` | Traverse the original color component. Return early if colors are equal. |
| [200. Number of Islands](https://leetcode.com/problems/number-of-islands/) | [Java](../../src/main/java/org/chijai/day8/graph/session1/Islands.java) · `BFSWithVisited.numIslands` | Start a flood fill at each unvisited land cell. |
| [79. Word Search](https://leetcode.com/problems/word-search/) | [Java](../../src/main/java/org/chijai/day8/graph/session1/WordSearch.java) · `exist` | Mark the current path and restore the cell when backtracking. |
| [542. 01 Matrix](https://leetcode.com/problems/01-matrix/) | [Java](../../src/main/java/org/chijai/day8/graph/session1/Matrix01.java) · `updateMatrix` | Start BFS from every zero. The first visit gives nearest-zero distance. |
| [133. Clone Graph](https://leetcode.com/problems/clone-graph/) | [Java](../../src/main/java/org/chijai/day8/graph/session2/CloneGraph.java) · `cloneGraph` | Map original nodes to their clones before exploring neighbors. |
| [207. Course Schedule](https://leetcode.com/problems/course-schedule/) | [Java](../../src/main/java/org/chijai/day8/graph/session2/CourseSchedule.java) · `canFinish` | Use indegrees to remove prerequisites until all courses are processed or a cycle remains. |
| [310. Minimum Height Trees](https://leetcode.com/problems/minimum-height-trees/) | [Java](../../src/main/java/org/chijai/day8/graph/session3/MinHTree.java) · `findMinHeightTrees` | Peel all leaves in layers until one or two centers remain. |
| [994. Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) | [Java](../../src/main/java/org/chijai/day8/graph/session1/RottenOranges.java) · `orangesRotting` | Start all sources together and count BFS layers. Check remaining fresh cells. |
| [721. Accounts Merge](https://leetcode.com/problems/accounts-merge/) | [Java](../../src/main/java/org/chijai/day8/graph/session3/AccountsMerge.java) · `accountsMerge` | Union accounts that share an email, then group and sort emails. |
| [127. Word Ladder](https://leetcode.com/problems/word-ladder/) | [Java](../../src/main/java/org/chijai/day8/graph/session3/WordLadder.java) · `ladderLength` | Search by BFS where each edge changes exactly one character. |
| [417. Pacific Atlantic Water Flow](https://leetcode.com/problems/pacific-atlantic-water-flow/) | [Java](../../src/main/java/org/chijai/day8/graph/session1/PacificAtlanticWaterFlow.java) · `pacificAtlantic` | Walk uphill from both oceans and intersect the visited sets. |
| [269. Alien Dictionary](https://leetcode.com/problems/alien-dictionary/) · Premium | [Java](../../src/main/java/org/chijai/day8/graph/session2/CourseSchedule.java) · `alienOrder` | Use the first differing character from adjacent words. Check invalid prefixes and cycles. |
| [261. Graph Valid Tree](https://leetcode.com/problems/graph-valid-tree/) · Premium | [Java](../../src/main/java/org/chijai/day8/graph/session2/GraphBipartite.java) · `validTree` | Check for n minus one edges and reachability of all nodes. |
| [323. Number of Connected Components in an Undirected Graph](https://leetcode.com/problems/number-of-connected-components-in-an-undirected-graph/) · Premium | [Java](../../src/main/java/org/chijai/patterns/unionfind/UnionFindPatternLab.java) · `countComponents` | Start a traversal from every unvisited vertex, including isolated ones. |
| [684. Redundant Connection](https://leetcode.com/problems/redundant-connection/) | [Java](../../src/main/java/org/chijai/day8/graph/session3/AccountsMerge.java) · `findRedundantConnection` | Union edges in input order. An edge within one component closes a cycle. |
| [1615. Maximal Network Rank](https://leetcode.com/problems/maximal-network-rank/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `maximalNetworkRank` | Sum degrees of each city pair and subtract their shared road once. |
| [1236. Web Crawler](https://leetcode.com/problems/web-crawler/) · Premium | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `crawl` | Extract the hostname, traverse same-host links and deduplicate URLs. |

## Dynamic programming and greedy

| Problem | Local Java | Recall cue |
| --- | --- | --- |
| [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | [Java](../../src/main/java/org/chijai/day9/dp/session1/ClimbingStairsFib.java) · `climbStairs` | Sum ways from the previous one and two steps, with one way to stand at zero. |
| Climbing stairs with 1, 2 or 3 steps · PDF variant | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `countWays123` | Count all ordered ways by summing the previous three states. Set ways(0) to 1. |
| [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | [Java](../../src/main/java/org/chijai/day9/dp/session1/KadaneMaxSubArray.java) · `maxSubArray` | Choose start fresh or extend. Track the global best. Use `maxSubArrayWithIndices` to recover the winning range. |
| [152. Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/) | [Java](../../src/main/java/org/chijai/day9/dp/session1/KadaneMaxSubArray.java) · `maxProduct` | Track both extremes because a negative value can turn a minimum into a maximum. |
| [322. Coin Change](https://leetcode.com/problems/coin-change/) | [Java](../../src/main/java/org/chijai/day9/dp/session2/CoinChange.java) · `coinChange` | Minimize one plus the best reachable state for amount minus the coin. |
| [518. Coin Change II](https://leetcode.com/problems/coin-change-ii/) | [Java](../../src/main/java/org/chijai/day9/dp/session2/CoinChange.java) · `change` | Loop over coins before amounts so different orderings are counted once. |
| [416. Partition Equal Subset Sum](https://leetcode.com/problems/partition-equal-subset-sum/) | [Java](../../src/main/java/org/chijai/day9/dp/session2/PartitionEqualSubsetSum.java) · `canPartition` | Find a subset totaling half the sum. Update the one-dimensional table backward. |
| [62. Unique Paths](https://leetcode.com/problems/unique-paths/) | [Java](../../src/main/java/org/chijai/day9/dp/session1/UniquePaths.java) · `uniquePaths` | Each position inherits paths from above and left. |
| [63. Unique Paths II](https://leetcode.com/problems/unique-paths-ii/) | [Java](../../src/main/java/org/chijai/revision/SnapshotDsaSolutions.java) · `uniquePathsWithObstacles` | Use the same recurrence and reset blocked cells to zero. |
| [300. Longest Increasing Subsequence](https://leetcode.com/problems/longest-increasing-subsequence/) | [Java](../../src/main/java/org/chijai/day9/dp/session2/LIS.java) · `lengthOfLIS` | Maintain the smallest possible tail for each length. Replace the first tail at least x. |
| [1143. Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/) | [Java](../../src/main/java/org/chijai/day9/dp/session2/EditDistance.java) · `longestCommonSubsequence` | Match the two final characters or drop one from either side. |
| [139. Word Break](https://leetcode.com/problems/word-break/) | [Java](../../src/main/java/org/chijai/day8/graph/session3/WordBreak.java) · `wordBreak` | A prefix is reachable if a dictionary word follows an earlier reachable prefix. |
| [198. House Robber](https://leetcode.com/problems/house-robber/) | [Java](../../src/main/java/org/chijai/day9/dp/session1/HouseRobber.java) · `rob` | Compare skipping this house with taking it plus the best result two houses back. |
| [213. House Robber II](https://leetcode.com/problems/house-robber-ii/) | [Java](../../src/main/java/org/chijai/day9/dp/session1/HouseRobber.java) · `HouseRobberII.rob` | Solve two linear ranges, each excluding one endpoint. |
| [91. Decode Ways](https://leetcode.com/problems/decode-ways/) | [Java](../../src/main/java/org/chijai/day8/graph/session3/WordBreak.java) · `numDecodings` | Use valid one-digit and 10–26 two-digit endings. Zero never stands alone. |
| [55. Jump Game](https://leetcode.com/problems/jump-game/) | [Java](../../src/main/java/org/chijai/day9/dp/session1/GasStation.java) · `canJump` | Track the farthest reachable index while each position remains reachable. |
