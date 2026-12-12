package com.concurrency.beginner.p13;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Problem 13 – CountDownLatch: Service Startup Coordinator
 *
 * Coordinates a set of services that must all start before the system is "ready".
 * After calling registerService() for each service, call waitForAll() to block
 * until every service has signalled readiness via serviceReady().
 */
public class ServiceStartupCoordinator {

    private final List<String> services = new ArrayList<>();
    private final Set<String> readyServices = new HashSet<>();
    private final AtomicInteger readyCount = new AtomicInteger(0);
    private CountDownLatch latch;

    /**
     * Registers a service that must be ready before the system starts.
     * Must be called before waitForAll().
     */
    public synchronized void registerService(String name) {
        if (latch != null) {
            throw new IllegalStateException("Cannot register after waiting has started");
        }
        if (services.contains(name)) {
            throw new IllegalArgumentException("Service already registered: " + name);
        }
        services.add(name);
    }

    /**
     * Initialises the latch and blocks until all registered services have called
     * serviceReady(). Must be called after all registerService() calls.
     */
    public void waitForAll() throws InterruptedException {
        getOrCreateLatch().await();
    }

    /**
     * Same as waitForAll() but with a timeout.
     * @return true if all services became ready before the timeout; false otherwise
     */
    public boolean waitForAll(long timeoutMs) throws InterruptedException {
        return getOrCreateLatch().await(timeoutMs, TimeUnit.MILLISECONDS);
    }

    /**
     * Signals that the named service has finished starting.
     * Decrements the latch count by 1.
     */
    public synchronized void serviceReady(String name) {
        if (!services.contains(name)) {
            throw new IllegalArgumentException("Unknown service: " + name);
        }
        if (readyServices.add(name)) {
            readyCount.incrementAndGet();
            if (latch != null) {
                latch.countDown();
            }
        }
    }

    /** Returns how many services have called serviceReady() so far. */
    public int getReadyCount() {
        return readyCount.get();
    }

    /** Returns the names of all registered services. */
    public synchronized List<String> getRegisteredServices() {
        return List.copyOf(services);
    }

    private synchronized CountDownLatch getOrCreateLatch() {
        if (latch == null) {
            latch = new CountDownLatch(services.size() - readyServices.size());
        }
        return latch;
    }
}
