package com.concurrency.advanced.p35;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicMarkableReference;

/**
 * Problem 35 – Concurrent Skip List: Lock-Free Implementation
 *
 * Uses AtomicMarkableReference<Node<T>> for each forward pointer.
 * The mark bit (boolean) represents logical deletion:
 *   false = node is live
 *   true  = node is logically deleted (being removed)
 *
 * Key invariants:
 *   - A node is logically present iff its level-0 next pointer is NOT marked.
 *   - Logical deletion (marking next[0]) is the linearisation point of remove().
 *   - Insertion's linearisation point is the CAS that sets next[0] from null to newNode.
 *   - Physically unlinked nodes are cleaned up lazily during find().
 *
 * @param <T> element type; must implement Comparable
 */
public class LockFreeSkipListSet<T extends Comparable<T>> implements SkipListSet<T> {

    static final int    MAX_LEVEL   = 16;
    static final double PROBABILITY = 0.5;

    // ── Node ──────────────────────────────────────────────────────────────────

    @SuppressWarnings("unchecked")
    static final class Node<T> {
        final T key;                                       // null for sentinels
        final AtomicMarkableReference<Node<T>>[] next;    // next[i] with mark bit

        /** Regular node. */
        Node(T key, int height) {
            this.key  = key;
            this.next = new AtomicMarkableReference[height];
            for (int i = 0; i < height; i++) {
                this.next[i] = new AtomicMarkableReference<>(null, false);
            }
        }

        /** Sentinel (head / tail). */
        Node(int height) {
            this(null, height);
        }

        int height() { return next.length; }
    }

    // ── Fields ────────────────────────────────────────────────────────────────

    private final Node<T> head = new Node<>(MAX_LEVEL);
    private final Node<T> tail = new Node<>(MAX_LEVEL);
    private final AtomicInteger size = new AtomicInteger(0);

    public LockFreeSkipListSet() {
        // Connect head → tail at every level (unmarked)
        for (int i = 0; i < MAX_LEVEL; i++) {
            head.next[i].set(tail, false);
        }
    }

    // ── Public API ────────────────────────────────────────────────────────────

    /**
     * Inserts key into the set using lock-free CAS.
     *
     * Algorithm:
     *  retry:
     *    Node<T>[] preds, succs = find(key)     // also cleans up deleted nodes
     *    if succs[0].key == key && !isMarked(succs[0]) → return false (already present)
     *    newNode = new Node(key, randomLevel())
     *    link newNode.next[i] = succs[i] for all levels
     *    CAS preds[0].next[0] from succs[0] → newNode (unmarked)
     *    if CAS fails → retry (another thread modified preds[0])
     *    for levels 1..height-1: CAS preds[i].next[i] from succs[i] → newNode
     *    size++; return true
     *
     * @return true if newly inserted; false if already present
     */
    @Override
    public boolean add(T key) {
        Objects.requireNonNull(key, "key");
        int height = randomLevel();
        while (true) {
            FindResult<T> found = find(key);
            Node<T> candidate = found.succs[0];
            if (candidate != tail && candidate.key.compareTo(key) == 0
                    && !candidate.next[0].isMarked()) return false;
            Node<T> node = new Node<>(key, height);
            for (int level = 0; level < height; level++) node.next[level].set(found.succs[level], false);
            if (!found.preds[0].next[0].compareAndSet(found.succs[0], node, false, false)) continue;
            for (int level = 1; level < height; level++) {
                while (!found.preds[level].next[level]
                        .compareAndSet(found.succs[level], node, false, false)) {
                    found = find(key);
                }
            }
            size.incrementAndGet();
            return true;
        }
    }

    /**
     * Removes key from the set using lock-free two-phase deletion.
     *
     * Algorithm:
     *  find victim = succs[0] from find(key)
     *  if victim.key != key → return false (not found)
     *  Phase 1 – logical deletion:
     *    for level = victim.height-1 down to 1:
     *        CAS next[level] mark: false → true  (retry on failure)
     *    CAS next[0] mark: false → true   ← linearisation point
     *    if this CAS fails → return false (another thread deleted it first)
     *  Phase 2 – physical deletion:
     *    call find(key) which will clean up the now-marked node
     *  size--; return true
     *
     * @return true if found and removed; false if not found
     */
    @Override
    public boolean remove(T key) {
        Objects.requireNonNull(key, "key");
        FindResult<T> found = find(key);
        Node<T> victim = found.succs[0];
        if (victim == tail || victim.key.compareTo(key) != 0) return false;
        for (int level = victim.height() - 1; level >= 1; level--) {
            boolean[] marked = { false };
            Node<T> successor = victim.next[level].get(marked);
            while (!marked[0]) {
                victim.next[level].attemptMark(successor, true);
                successor = victim.next[level].get(marked);
            }
        }
        boolean[] marked = { false };
        Node<T> successor = victim.next[0].get(marked);
        while (true) {
            if (marked[0]) return false;
            if (victim.next[0].compareAndSet(successor, successor, false, true)) {
                find(key);
                size.decrementAndGet();
                return true;
            }
            successor = victim.next[0].get(marked);
        }
    }

    /**
     * Returns true if key is present.
     * Wait-free: no CAS, no marks set — pure traversal.
     *
     * Algorithm:
     *  curr = head
     *  for level = MAX_LEVEL-1 down to 0:
     *    while true:
     *      succ = curr.next[level].get(marked)
     *      while succ.key != null && compare(succ.key, key) < 0:
     *          curr = succ; succ = curr.next[level].get(marked)
     *      break
     *  // curr.next[0] is the candidate; check key and not marked
     *  boolean[] marked = {false};
     *  Node<T> succ = curr.next[0].get(marked);
     *  return !marked[0] && succ.key != null && succ.key.compareTo(key) == 0
     */
    @Override
    public boolean contains(T key) {
        Objects.requireNonNull(key, "key");
        Node<T> current = head;
        for (int level = MAX_LEVEL - 1; level >= 0; level--) {
            Node<T> next = current.next[level].getReference();
            while (next != tail && next.key.compareTo(key) < 0) {
                current = next;
                next = current.next[level].getReference();
            }
        }
        Node<T> candidate = current.next[0].getReference();
        return candidate != tail && candidate.key.compareTo(key) == 0
                && !candidate.next[0].isMarked();
    }

    /** Returns approximate size (AtomicInteger; may lag slightly). */
    @Override
    public int size() {
        return size.get();
    }

    /**
     * Level-0 traversal collecting all live (unmarked) nodes.
     * Skips logically deleted nodes.
     */
    @Override
    public List<T> toSortedList() {
        // TODO:
        //   List<T> result = new ArrayList<>();
        //   boolean[] marked = {false};
        //   Node<T> curr = head.next[0].get(marked);
        //   while (curr != tail) {
        //       if (!marked[0]) result.add(curr.key);
        //       curr = curr.next[0].get(marked);
        //   }
        //   return result;
        List<T> result = new ArrayList<>();
        Node<T> current = head.next[0].getReference();
        while (current != tail) {
            if (!current.next[0].isMarked()) result.add(current.key);
            current = current.next[0].getReference();
        }
        return result;
    }

    /** Returns the smallest live element, or throws NoSuchElementException. */
    @Override
    public T first() {
        // TODO:
        //   boolean[] marked = {false};
        //   Node<T> candidate = head.next[0].get(marked);
        //   while (candidate != tail && marked[0])
        //       candidate = candidate.next[0].get(marked);
        //   if (candidate == tail) throw new NoSuchElementException();
        //   return candidate.key;
        Node<T> current = head.next[0].getReference();
        while (current != tail && current.next[0].isMarked()) current = current.next[0].getReference();
        if (current == tail) throw new NoSuchElementException("Set is empty");
        return current.key;
    }

    /** Returns the largest live element, or throws NoSuchElementException. */
    @Override
    public T last() {
        Node<T> current = head.next[0].getReference();
        Node<T> last = null;
        while (current != tail) {
            if (!current.next[0].isMarked()) last = current;
            current = current.next[0].getReference();
        }
        if (last == null) throw new NoSuchElementException("Set is empty");
        return last.key;
    }

    // ── Internal helpers ──────────────────────────────────────────────────────

    /**
     * The core find() helper: traverses the skip list searching for key,
     * physically removing any logically deleted (marked) nodes encountered.
     *
     * Returns a {@link FindResult} containing:
     *   preds[i] = predecessor node at level i (last node whose key < key)
     *   succs[i] = successor  node at level i (first node whose key >= key)
     *
     * After find() returns, preds[0].next[0] == succs[0] (unmarked CAS invariant).
     *
     * This method is called by add(), remove(), and implicitly by contains().
     */
    FindResult<T> find(T key) {
        // Full traversal with physical deletion of marked nodes. The outer retry
        // loop restarts from head if a CAS during cleanup loses a race:
        //   retry:
        //   pred = head
        //   for level = MAX_LEVEL-1 down to 0:
        //     curr = pred.next[level].getReference()
        //     while true:
        //       boolean[] marked = {false}
        //       succ = curr.next[level].get(marked)
        //       while marked[0]:                 // curr is deleted — physically remove it
        //         boolean snip = pred.next[level].CAS(curr, succ, false, false)
        //         if !snip: goto retry           // someone else changed pred; restart
        //         curr = succ
        //         succ = curr.next[level].get(marked)
        //       if curr.key != null && curr.key.compareTo(key) < 0:
        //         pred = curr; curr = succ
        //       else: break
        //     preds[level] = pred
        //     succs[level] = curr
        //   return new FindResult<>(preds, succs)
        Node<T>[] predecessors = new Node[MAX_LEVEL];
        Node<T>[] successors = new Node[MAX_LEVEL];
        retry:
        while (true) {
            Node<T> predecessor = head;
            for (int level = MAX_LEVEL - 1; level >= 0; level--) {
                Node<T> current = predecessor.next[level].getReference();
                while (true) {
                    boolean[] marked = { false };
                    Node<T> successor = current.next[level].get(marked);
                    while (marked[0]) {
                        if (!predecessor.next[level]
                                .compareAndSet(current, successor, false, false)) continue retry;
                        current = successor;
                        successor = current.next[level].get(marked);
                    }
                    if (current != tail && current.key.compareTo(key) < 0) {
                        predecessor = current;
                        current = successor;
                    } else {
                        predecessors[level] = predecessor;
                        successors[level] = current;
                        break;
                    }
                }
            }
            return new FindResult<>(predecessors, successors);
        }
    }

    /** Holds the predecessor and successor arrays returned by find(). */
    @SuppressWarnings("unchecked")
    static final class FindResult<T> {
        final Node<T>[] preds = new Node[MAX_LEVEL];
        final Node<T>[] succs = new Node[MAX_LEVEL];

        FindResult(Node<T>[] preds, Node<T>[] succs) {
            System.arraycopy(preds, 0, this.preds, 0, preds.length);
            System.arraycopy(succs, 0, this.succs, 0, succs.length);
        }
    }

    /** Generates a random node height capped at MAX_LEVEL. */
    private int randomLevel() {
        int level = 1;
        while (level < MAX_LEVEL && ThreadLocalRandom.current().nextDouble() < PROBABILITY) {
            level++;
        }
        return level;
    }
}
