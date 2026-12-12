package org.chijai.concurrency;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

@Timeout(10)
class ConcurrencySolutionsTest {

    @Test
    void printInOrderHonorsDependenciesRegardlessOfStartOrder() throws Exception {
        Foo foo = new Foo();
        StringBuffer output = new StringBuffer();

        runConcurrently(List.of(
                () -> foo.third(() -> output.append("third")),
                () -> foo.second(() -> output.append("second")),
                () -> foo.first(() -> output.append("first"))));

        assertEquals("firstsecondthird", output.toString());
    }

    @Test
    void fooBarAlternates() throws Exception {
        FooBar fooBar = new FooBar(100);
        StringBuffer output = new StringBuffer();

        runConcurrently(List.of(
                () -> fooBar.bar(() -> output.append("bar")),
                () -> fooBar.foo(() -> output.append("foo"))));

        assertEquals("foobar".repeat(100), output.toString());
    }

    @Test
    void zeroEvenOddProducesRequiredSequence() throws Exception {
        int n = 50;
        ZeroEvenOdd zeroEvenOdd = new ZeroEvenOdd(n);
        List<Integer> output = Collections.synchronizedList(new ArrayList<>());

        runConcurrently(List.of(
                () -> zeroEvenOdd.even(output::add),
                () -> zeroEvenOdd.odd(output::add),
                () -> zeroEvenOdd.zero(output::add)));

        List<Integer> expected = new ArrayList<>();
        for (int value = 1; value <= n; value++) {
            expected.add(0);
            expected.add(value);
        }
        assertEquals(expected, output);
    }

    @Test
    void oddEvenPrinterAlternatesFromOneThroughN() throws Exception {
        int n = 1_000;
        List<Integer> expected = new ArrayList<>(n);
        for (int value = 1; value <= n; value++) {
            expected.add(value);
        }

        for (int run = 0; run < 25; run++) {
            OddEvenPrinter printer = new OddEvenPrinter(n);
            List<Integer> output = Collections.synchronizedList(new ArrayList<>());

            runConcurrently(List.of(
                    () -> printer.even(output::add),
                    () -> printer.odd(output::add)));

            assertEquals(expected, output, "failed on stress run " + run);
        }
    }

    @Test
    void mThreadsPrintOneThroughNInRoundRobinOrder() throws Exception {
        int n = 1_000;
        int threadCount = 7;
        PrintNumbersWithMThreads printer = new PrintNumbersWithMThreads(n, threadCount);
        List<String> output = Collections.synchronizedList(new ArrayList<>());
        List<CheckedRunnable> workers = new ArrayList<>();

        for (int workerId = 0; workerId < threadCount; workerId++) {
            int capturedWorkerId = workerId;
            workers.add(() -> printer.print(capturedWorkerId,
                    number -> output.add(capturedWorkerId + ":" + number)));
        }
        Collections.shuffle(workers);
        runConcurrently(workers);

        List<String> expected = new ArrayList<>(n);
        for (int number = 1; number <= n; number++) {
            expected.add(((number - 1) % threadCount) + ":" + number);
        }
        assertEquals(expected, output);
    }

    @Test
    void mThreadPrinterTerminatesWhenThereAreMoreWorkersThanNumbers() throws Exception {
        int threadCount = 8;
        PrintNumbersWithMThreads printer = new PrintNumbersWithMThreads(3, threadCount);
        List<Integer> output = Collections.synchronizedList(new ArrayList<>());
        List<CheckedRunnable> workers = new ArrayList<>();

        for (int workerId = 0; workerId < threadCount; workerId++) {
            int capturedWorkerId = workerId;
            workers.add(() -> printer.print(capturedWorkerId, output::add));
        }
        Collections.shuffle(workers);
        runConcurrently(workers);

        assertEquals(List.of(1, 2, 3), output);
        assertThrows(IllegalArgumentException.class,
                () -> new PrintNumbersWithMThreads(10, 0));
    }

    @Test
    void pingPongAlternatesUsingSemaphores() throws Exception {
        PingPongSemaphore printer = new PingPongSemaphore(500);
        StringBuffer output = new StringBuffer();

        runConcurrently(List.of(
                () -> printer.pong(() -> output.append("pong")),
                () -> printer.ping(() -> output.append("ping"))));

        assertEquals("pingpong".repeat(500), output.toString());
    }

    @Test
    void abcPrinterMaintainsOrderUsingSemaphores() throws Exception {
        ABCSemaphorePrinter printer = new ABCSemaphorePrinter(500);
        StringBuffer output = new StringBuffer();

        runConcurrently(List.of(
                () -> printer.printC(() -> output.append('C')),
                () -> printer.printB(() -> output.append('B')),
                () -> printer.printA(() -> output.append('A'))));

        assertEquals("ABC".repeat(500), output.toString());
    }

    @Test
    void h2oKeepsEveryMoleculeTogether() throws Exception {
        int moleculeCount = 12;
        H2O h2o = new H2O();
        StringBuffer output = new StringBuffer();
        List<CheckedRunnable> atoms = new ArrayList<>();

        for (int molecule = 0; molecule < moleculeCount; molecule++) {
            atoms.add(() -> h2o.oxygen(() -> output.append('O')));
            atoms.add(() -> h2o.hydrogen(() -> output.append('H')));
            atoms.add(() -> h2o.hydrogen(() -> output.append('H')));
        }
        Collections.shuffle(atoms);
        runConcurrently(atoms);

        assertEquals(moleculeCount * 3, output.length());
        for (int start = 0; start < output.length(); start += 3) {
            String molecule = output.substring(start, start + 3);
            assertEquals(2, molecule.chars().filter(atom -> atom == 'H').count());
            assertEquals(1, molecule.chars().filter(atom -> atom == 'O').count());
        }
    }

    @Test
    void boundedQueueBlocksWhenFullAndRemainsFifo() throws Exception {
        BoundedBlockingQueue queue = new BoundedBlockingQueue(2);
        queue.enqueue(10);
        queue.enqueue(20);

        ExecutorService worker = Executors.newSingleThreadExecutor();
        try {
            CountDownLatch attempted = new CountDownLatch(1);
            Future<?> blockedEnqueue = worker.submit(() -> {
                attempted.countDown();
                queue.enqueue(30);
                return null;
            });

            assertTrue(attempted.await(1, TimeUnit.SECONDS));
            assertFalse(blockedEnqueue.isDone());
            assertEquals(10, queue.dequeue());
            blockedEnqueue.get(2, TimeUnit.SECONDS);
            assertEquals(20, queue.dequeue());
            assertEquals(30, queue.dequeue());
            assertEquals(0, queue.size());
        } finally {
            worker.shutdownNow();
        }
    }

    @Test
    void multithreadedFizzBuzzMatchesSequentialDefinition() throws Exception {
        int n = 60;
        FizzBuzz fizzBuzz = new FizzBuzz(n);
        List<String> output = Collections.synchronizedList(new ArrayList<>());

        runConcurrently(List.of(
                () -> fizzBuzz.fizz(() -> output.add("fizz")),
                () -> fizzBuzz.buzz(() -> output.add("buzz")),
                () -> fizzBuzz.fizzbuzz(() -> output.add("fizzbuzz")),
                () -> fizzBuzz.number(value -> output.add(Integer.toString(value)))));

        List<String> expected = new ArrayList<>();
        for (int value = 1; value <= n; value++) {
            if (value % 15 == 0) {
                expected.add("fizzbuzz");
            } else if (value % 3 == 0) {
                expected.add("fizz");
            } else if (value % 5 == 0) {
                expected.add("buzz");
            } else {
                expected.add(Integer.toString(value));
            }
        }
        assertEquals(expected, output);
    }

    @Test
    void diningPhilosophersNeverSharesAForkOrDeadlocks() throws Exception {
        DiningPhilosophers table = new DiningPhilosophers();
        AtomicIntegerArray forkUsers = new AtomicIntegerArray(5);
        AtomicInteger meals = new AtomicInteger();
        List<CheckedRunnable> requests = new ArrayList<>();

        for (int round = 0; round < 8; round++) {
            for (int philosopher = 0; philosopher < 5; philosopher++) {
                int diner = philosopher;
                int left = diner;
                int right = (diner + 1) % 5;
                requests.add(() -> table.wantsToEat(
                        diner,
                        () -> assertEquals(1, forkUsers.incrementAndGet(left)),
                        () -> assertEquals(1, forkUsers.incrementAndGet(right)),
                        meals::incrementAndGet,
                        () -> assertEquals(0, forkUsers.decrementAndGet(left)),
                        () -> assertEquals(0, forkUsers.decrementAndGet(right))));
            }
        }
        Collections.shuffle(requests);
        runConcurrently(requests);

        assertEquals(40, meals.get());
        for (int fork = 0; fork < 5; fork++) {
            assertEquals(0, forkUsers.get(fork));
        }
    }

    @Test
    void crawlerVisitsSameHostOnceAndRejectsOtherHosts() {
        String root = "https://example.com/root";
        Map<String, List<String>> graph = new HashMap<>();
        graph.put(root, List.of(
                "https://example.com/a",
                "https://example.com/b",
                "https://other.example.com/excluded"));
        graph.put("https://example.com/a", List.of(
                "https://example.com/c",
                root));
        graph.put("https://example.com/b", List.of(
                "https://example.com/c",
                "https://example.com/d"));
        graph.put("https://example.com/c", List.of());
        graph.put("https://example.com/d", List.of("https://example.com/a"));

        Set<String> crawled = new HashSet<>(new WebCrawlerMultithreaded().crawl(
                root,
                url -> graph.getOrDefault(url, List.of())));

        assertEquals(Set.of(
                root,
                "https://example.com/a",
                "https://example.com/b",
                "https://example.com/c",
                "https://example.com/d"), crawled);
    }

    @Test
    void trafficLightTurnsOnlyWhenTheRoadChanges() throws Exception {
        TrafficLight trafficLight = new TrafficLight();
        List<String> events = new ArrayList<>();

        trafficLight.carArrived(1, 1, 1,
                () -> events.add("turn-1"),
                () -> events.add("cross-1"));
        trafficLight.carArrived(2, 2, 3,
                () -> events.add("turn-2"),
                () -> events.add("cross-2"));
        trafficLight.carArrived(3, 2, 4,
                () -> events.add("turn-2-again"),
                () -> events.add("cross-3"));

        assertEquals(List.of("cross-1", "turn-2", "cross-2", "cross-3"), events);
    }

    private static void runConcurrently(List<CheckedRunnable> tasks) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(tasks.size());
        CountDownLatch ready = new CountDownLatch(tasks.size());
        CountDownLatch start = new CountDownLatch(1);
        List<Future<?>> futures = new ArrayList<>();

        try {
            for (CheckedRunnable task : tasks) {
                futures.add(executor.submit(() -> {
                    ready.countDown();
                    start.await();
                    task.run();
                    return null;
                }));
            }

            if (!ready.await(2, TimeUnit.SECONDS)) {
                fail("Workers did not become ready");
            }
            start.countDown();
            for (Future<?> future : futures) {
                future.get(5, TimeUnit.SECONDS);
            }
        } finally {
            start.countDown();
            executor.shutdownNow();
            assertTrue(executor.awaitTermination(2, TimeUnit.SECONDS));
        }
    }

    @FunctionalInterface
    private interface CheckedRunnable {
        void run() throws Exception;
    }
}
