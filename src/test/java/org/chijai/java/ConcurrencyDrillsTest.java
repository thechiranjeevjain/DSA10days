package org.chijai.java;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class ConcurrencyDrillsTest {
    @Test
    void oneActiveOneQueuedAndThirdRejected() throws Exception {
        var pool = ConcurrencyDrills.boundedPool(1, 1);
        var started = new CountDownLatch(1);
        var release = new CountDownLatch(1);
        try {
            var first = pool.submit(() -> {
                started.countDown();
                if (!release.await(5, TimeUnit.SECONDS)) {
                    throw new IllegalStateException("test did not release first task");
                }
                return 11;
            });

            assertTrue(started.await(5, TimeUnit.SECONDS));
            var second = pool.submit(() -> 22);
            assertEquals(1, pool.getQueue().size());
            assertThrows(RejectedExecutionException.class, () -> pool.submit(() -> 33));

            release.countDown();
            assertEquals(11, first.get(5, TimeUnit.SECONDS));
            assertEquals(22, second.get(5, TimeUnit.SECONDS));
        } finally {
            release.countDown();
            pool.shutdownNow();
            assertTrue(pool.awaitTermination(5, TimeUnit.SECONDS));
        }
    }

    @Test
    void oneDecisionKeepsItsSnapshotAndLaterDecisionsSeeNewVersion() {
        var limits = new HashMap<>(Map.of("quantity", 10L, "notional", 50L));
        var store = new ConcurrencyDrills.LimitStore(new ConcurrencyDrills.LimitSnapshot(1, limits));
        var captured = store.snapshot();

        limits.put("quantity", 30L);
        assertTrue(store.install(new ConcurrencyDrills.LimitSnapshot(2,
                Map.of("quantity", 5L, "notional", 25L))));
        assertFalse(store.install(new ConcurrencyDrills.LimitSnapshot(1, limits)));
        assertEquals(10L, captured.limits().get("quantity"));
        assertEquals(50L, captured.limits().get("notional"));
        assertEquals(2, store.snapshot().version());
        assertEquals(5L, store.snapshot().limits().get("quantity"));
        assertThrows(UnsupportedOperationException.class, () -> captured.limits().put("quantity", 99L));
    }
}
