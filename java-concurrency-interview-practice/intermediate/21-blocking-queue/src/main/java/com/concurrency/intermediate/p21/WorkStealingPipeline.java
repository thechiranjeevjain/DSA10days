package com.concurrency.intermediate.p21;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Problem 21 – BlockingQueue: Two-Stage Processing Pipeline
 *
 * Items flow through two transformation stages, each backed by a
 * LinkedBlockingQueue and served by stageWorkers threads.
 *
 * Stage 1: item.toUpperCase()
 * Stage 2: item + "!"
 *
 * Shutdown uses the poison-pill pattern.
 */
public class WorkStealingPipeline {

    // Sentinel value — a worker that reads this must forward it and stop
    static final String POISON = "__POISON__";

    private final int stageWorkers;
    private final LinkedBlockingQueue<String> stage1Queue = new LinkedBlockingQueue<>();
    private final LinkedBlockingQueue<String> stage2Queue = new LinkedBlockingQueue<>();

    private final AtomicInteger processedCount = new AtomicInteger(0);
    private final List<Thread> allWorkers = new ArrayList<>();

    public WorkStealingPipeline(int stageWorkers) {
        if (stageWorkers <= 0) throw new IllegalArgumentException("stageWorkers must be positive");
        this.stageWorkers = stageWorkers;
    }

    /**
     * Starts stageWorkers threads for stage 1 and stageWorkers threads for stage 2.
     *
     * Stage-1 worker loop:
     *   item = stage1Queue.take()
     *   if POISON → forward POISON to stage2Queue; stop
     *   stage2Queue.put(item.toUpperCase())
     *
     * Stage-2 worker loop:
     *   item = stage2Queue.take()
     *   if POISON → forward POISON to stage1Queue (so other s1 workers keep draining)
     *              Actually just stop — stage1 workers are already stopped by now.
     *              Increment processedCount and stop.
     *   processedCount.incrementAndGet(); (count the sink arrival)
     *   // (In a real pipeline you'd hand off to a sink here)
     */
    public synchronized void start() {
        if (!allWorkers.isEmpty()) return;
        for (int i = 0; i < stageWorkers; i++) {
            Thread stage1 = new Thread(() -> {
                try {
                    while (true) {
                        String item = stage1Queue.take();
                        if (POISON.equals(item)) {
                            stage2Queue.put(POISON);
                            return;
                        }
                        stage2Queue.put(item.toUpperCase());
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, "pipeline-stage-1-" + i);
            Thread stage2 = new Thread(() -> {
                try {
                    while (true) {
                        String item = stage2Queue.take();
                        if (POISON.equals(item)) return;
                        String ignoredSinkValue = item + "!";
                        processedCount.incrementAndGet();
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, "pipeline-stage-2-" + i);
            allWorkers.add(stage1);
            allWorkers.add(stage2);
        }
        allWorkers.forEach(Thread::start);
    }

    /**
     * Enqueues an item for stage-1 processing.
     */
    public void submit(String item) throws InterruptedException {
        if (item == null || POISON.equals(item)) throw new IllegalArgumentException("invalid item");
        stage1Queue.put(item);
    }

    /**
     * Gracefully shuts down the pipeline:
     * 1. Put stageWorkers POISON pills into stage1Queue
     * 2. Join all worker threads
     */
    public void shutdown() throws InterruptedException {
        for (int i = 0; i < stageWorkers; i++) stage1Queue.put(POISON);
        for (Thread worker : allWorkers) worker.join();
    }

    /** Returns the number of items that completed both stages. */
    public int getProcessedCount() {
        return processedCount.get();
    }
}
