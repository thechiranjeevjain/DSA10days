package org.chijai.design.lld;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.IntStream;

/** Input is paired and chronological. A gap of exactly k is still inside the window. */
public final class MessageDelivery {
    private MessageDelivery() {}

    public static List<String> getMessageStatus(List<Integer> timestamps, List<String> messages, int k) {
        return statuses(timestamps, messages, k);
    }

    private static <K> List<String> statuses(List<Integer> timestamps, List<K> messages, int k) {
        Map<K, Integer> lastDelivered = new HashMap<>();
        List<String> status = new ArrayList<>(messages.size());
        var times = timestamps.iterator();
        for (K message : messages) {
            int time = times.next();
            Integer previous = lastDelivered.get(message);
            boolean deliver = previous == null || (long) time - previous > k;
            if (deliver) {
                lastDelivered.put(message, time);
            }
            status.add(Boolean.toString(deliver));
        }
        return status;
    }

    private record Delivery(int time, String text) {}

    public static List<String> bruteForce(List<Integer> timestamps, List<String> messages, int k) {
        List<Delivery> delivered = new ArrayList<>();
        List<String> status = new ArrayList<>(messages.size());
        var times = timestamps.iterator();
        for (String message : messages) {
            int time = times.next();
            boolean duplicate = false;
            for (int i = delivered.size() - 1; i >= 0; i--) {
                Delivery previous = delivered.get(i);
                if ((long) time - previous.time() > k) {
                    break;
                }
                if (previous.text().equals(message)) {
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate) {
                delivered.add(new Delivery(time, message));
            }
            status.add(Boolean.toString(!duplicate));
        }
        return status;
    }

    public static List<String> expiring(List<Integer> timestamps, List<String> messages, int k) {
        Deque<Delivery> active = new ArrayDeque<>();
        Set<String> blocked = new HashSet<>();
        List<String> status = new ArrayList<>(messages.size());
        var times = timestamps.iterator();
        for (String message : messages) {
            int time = times.next();
            while (!active.isEmpty() && (long) time - active.peekFirst().time() > k) {
                blocked.remove(active.removeFirst().text());
            }
            boolean deliver = blocked.add(message);
            if (deliver) {
                active.addLast(new Delivery(time, message));
            }
            status.add(Boolean.toString(deliver));
        }
        return status;
    }

    public record MessageKey(String tenant, String recipient, String text) {}

    public static List<String> scoped(List<Integer> timestamps, List<MessageKey> messages, int k) {
        return statuses(timestamps, messages, k);
    }

    /** Batch extension. Equal timestamps are processed in original order. */
    public static List<String> eventTimeBatch(List<Integer> timestamps, List<String> messages, int k) {
        List<Integer> time = new ArrayList<>(timestamps);
        List<String> text = new ArrayList<>(messages);
        Integer[] ids = IntStream.range(0, text.size()).boxed().toArray(Integer[]::new);
        Arrays.sort(ids, Comparator.comparingInt(time::get));
        List<Integer> orderedTimes = new ArrayList<>(ids.length);
        List<String> orderedMessages = new ArrayList<>(ids.length);
        for (int id : ids) {
            orderedTimes.add(time.get(id));
            orderedMessages.add(text.get(id));
        }
        List<String> ordered = getMessageStatus(orderedTimes, orderedMessages, k);
        String[] aligned = new String[ids.length];
        for (int i = 0; i < ids.length; i++) {
            aligned[ids[i]] = ordered.get(i);
        }
        return List.of(aligned);
    }

    /** Atomic in-process admission. A successful reservation is an in-memory decision. */
    public static final class Reservations {
        private final ConcurrentHashMap<MessageKey, Integer> last = new ConcurrentHashMap<>();
        private final int window;

        public Reservations(int window) {
            if (window < 0) {
                throw new IllegalArgumentException("negative window");
            }
            this.window = window;
        }

        public boolean tryReserve(MessageKey message, int time) {
            AtomicBoolean reserved = new AtomicBoolean();
            last.compute(message, (key, previous) -> {
                if (previous == null || (long) time - previous > window) {
                    reserved.set(true);
                    return time;
                }
                return previous;
            });
            return reserved.get();
        }
    }

    /** Separate admission policy with at most limit successes in the inclusive window. */
    public static List<String> atMost(List<Integer> timestamps, List<String> messages, int window, int limit) {
        if (window < 0 || limit < 1) {
            throw new IllegalArgumentException("invalid window or limit");
        }
        Map<String, Deque<Integer>> accepted = new HashMap<>();
        List<String> result = new ArrayList<>(messages.size());
        var times = timestamps.iterator();
        for (String message : messages) {
            int time = times.next();
            Deque<Integer> recent = accepted.computeIfAbsent(message, key -> new ArrayDeque<>());
            while (!recent.isEmpty() && (long) time - recent.peekFirst() > window) {
                recent.removeFirst();
            }
            boolean allowed = recent.size() < limit;
            if (allowed) {
                recent.addLast(time);
            }
            result.add(Boolean.toString(allowed));
        }
        return result;
    }
}
