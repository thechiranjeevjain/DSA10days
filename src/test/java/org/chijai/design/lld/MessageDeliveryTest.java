package org.chijai.design.lld;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;

class MessageDeliveryTest {
    @Test
    void originalSamples() {
        assertEquals(List.of("true", "true", "false", "false", "true", "true"),
                MessageDelivery.getMessageStatus(List.of(1, 4, 5, 9, 10, 14),
                        List.of("hello", "bye", "bye", "bye", "bye", "hello"), 5));
        assertEquals(List.of("true", "false", "true", "true"),
                MessageDelivery.getMessageStatus(List.of(1, 1, 1, 11),
                        List.of("message-2", "message-2", "message-3", "message-2"), 5));
    }

    @Test
    void strictBoundaryRejectedArrivalsAndExtendedIntegerRange() {
        assertEquals(List.of("true", "false", "false", "true"),
                MessageDelivery.getMessageStatus(List.of(1, 3, 6, 7), List.of("a", "a", "a", "a"), 5));
        assertEquals(List.of("true", "false", "true"),
                MessageDelivery.getMessageStatus(List.of(1, 1, 2), List.of("a", "a", "a"), 0));
        assertEquals(List.of("true", "true"),
                MessageDelivery.expiring(List.of(Integer.MIN_VALUE, Integer.MAX_VALUE), List.of("x", "x"), 1));
        assertEquals(List.of("true", "true", "false", "true"),
                MessageDelivery.atMost(List.of(0, 1, 5, 6), List.of("x", "x", "x", "x"), 5, 2));
    }

    @Test
    void differentialAgainstDeliveredHistory() {
        long seed = 722;
        Random random = new Random(seed);
        for (int trial = 0; trial < 800; trial++) {
            List<Integer> times = new ArrayList<>();
            List<String> messages = new ArrayList<>();
            int time = 0;
            for (int n = random.nextInt(1, 101); n > 0; n--) {
                time += random.nextInt(0, 4);
                times.add(time);
                messages.add("m" + random.nextInt(0, 8));
            }
            int window = random.nextInt(0, 40);
            String context = "seed=" + seed + " trial=" + trial + " times=" + times + " texts=" + messages
                    + " k=" + window;
            List<String> expected = MessageDelivery.bruteForce(times, messages, window);
            assertEquals(expected, MessageDelivery.getMessageStatus(times, messages, window), context);
            assertEquals(expected, MessageDelivery.expiring(times, messages, window), context);
            assertEquals(expected, MessageDelivery.atMost(times, messages, window, 1), context);
        }
    }

    @Test
    void oneReservationForConcurrentSameKey() throws Exception {
        var reservations = new MessageDelivery.Reservations(5);
        var key = new MessageDelivery.MessageKey("tenant", "recipient", "text");
        var barrier = new CyclicBarrier(2);
        var workers = Executors.newFixedThreadPool(2);
        try {
            var first = workers.submit(() -> {
                barrier.await(5, TimeUnit.SECONDS);
                return reservations.tryReserve(key, 10);
            });
            var second = workers.submit(() -> {
                barrier.await(5, TimeUnit.SECONDS);
                return reservations.tryReserve(key, 10);
            });
            assertNotEquals(first.get(6, TimeUnit.SECONDS), second.get(6, TimeUnit.SECONDS));
            assertTrue(reservations.tryReserve(new MessageDelivery.MessageKey("other", "recipient", "text"), 10));
            assertFalse(reservations.tryReserve(key, 15));
            assertTrue(reservations.tryReserve(key, 16));
        } finally {
            workers.shutdownNow();
        }
    }

    @Test
    @EnabledIfSystemProperty(named = "mastery.perf", matches = "true")
    void fullSizeDeliverySequence() {
        int n = 100_000;
        List<Integer> times = IntStream.rangeClosed(1, n).boxed().toList();
        List<String> texts = IntStream.range(0, n).mapToObj(i -> "m" + (i % 128)).toList();
        long start = System.nanoTime();
        List<String> result = MessageDelivery.expiring(times, texts, 127);
        assertEquals(n, result.size());
        assertTrue(result.stream().allMatch("true"::equals));
        System.out.printf("100,000 deliveries: %.1f ms%n", (System.nanoTime() - start) / 1e6);
    }
}
