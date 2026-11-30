package org.chijai.java;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/** Small Java 17 exercises for overload and safe configuration publication. */
public final class ConcurrencyDrills {
    private ConcurrencyDrills() {}

    /** The caller owns shutdown. Rejected work remains the caller's responsibility. */
    public static ThreadPoolExecutor boundedPool(int workers, int queuedTasks) {
        return new ThreadPoolExecutor(
                workers,
                workers,
                0L,
                TimeUnit.MILLISECONDS,
                new ArrayBlockingQueue<>(queuedTasks),
                new ThreadPoolExecutor.AbortPolicy()
        );
    }

    public record LimitSnapshot(long version, Map<String, Long> limits) {
        public LimitSnapshot {
            limits = Map.copyOf(limits);
        }
    }

    public static final class LimitStore {
        private volatile LimitSnapshot current;

        public LimitStore(LimitSnapshot initial) {
            current = Objects.requireNonNull(initial);
        }

        /** The caller captures this once per decision. */
        public LimitSnapshot snapshot() {
            return current;
        }

        /** Serialize the version comparison and replacement to prevent stale updates. */
        public synchronized boolean install(LimitSnapshot candidate) {
            Objects.requireNonNull(candidate);
            if (candidate.version() <= current.version()) {
                return false;
            }
            current = candidate;
            return true;
        }
    }
}
