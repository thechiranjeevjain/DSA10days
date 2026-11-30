package org.chijai.trading;

import org.junit.jupiter.api.Test;

import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.chijai.trading.ExposureReservationLedger.Admission.*;
import static org.chijai.trading.ExposureReservationLedger.Side.*;
import static org.junit.jupiter.api.Assertions.*;

class ExposureReservationLedgerTest {
    @Test
    void unfilledOppositeOrdersDoNotOffsetWorstCase() {
        var ledger = new ExposureReservationLedger(10);
        assertEquals(ACCEPTED, ledger.reserve(1, BUY, 10));
        assertEquals(ACCEPTED, ledger.reserve(2, SELL, 10));
        assertEquals(LIMIT_EXCEEDED, ledger.reserve(3, BUY, 1));
        assertEquals(-10, ledger.snapshot().minimumPossible());
        assertEquals(10, ledger.snapshot().maximumPossible());
        assertTrue(ledger.cancel(2));
        assertEquals(0, ledger.snapshot().minimumPossible());
        assertEquals(10, ledger.snapshot().maximumPossible());
    }

    @Test
    void fillMovesExposureFromOpenToFilledAndTerminalTransitionsAreIdempotent() {
        var ledger = new ExposureReservationLedger(10);
        assertEquals(ACCEPTED, ledger.reserve(1, BUY, 6));
        assertEquals(ACCEPTED, ledger.reserve(2, SELL, 10));
        assertTrue(ledger.fill(1));
        assertFalse(ledger.cancel(1));
        assertFalse(ledger.fill(1));
        assertEquals(DUPLICATE, ledger.reserve(1, BUY, 6));
        assertEquals(CONFLICT, ledger.reserve(1, SELL, 6));
        assertEquals(new ExposureReservationLedger.Snapshot(6, 0, 10), ledger.snapshot());

        assertTrue(ledger.fill(2));
        assertEquals(-4, ledger.snapshot().filled());
        assertEquals(ACCEPTED, ledger.reserve(3, SELL, 6));
        assertFalse(ledger.cancel(404));
        assertTrue(ledger.cancel(3));
        assertFalse(ledger.cancel(3));
        assertEquals(new ExposureReservationLedger.Snapshot(-4, 0, 0), ledger.snapshot());
    }

    @Test
    void invalidAndOverflowingReservationsLeaveStateIntact() {
        var ledger = new ExposureReservationLedger(Long.MAX_VALUE);
        assertThrows(IllegalArgumentException.class, () -> ledger.reserve(98, BUY, 0));
        assertEquals(ACCEPTED, ledger.reserve(1, BUY, Long.MAX_VALUE));
        var before = ledger.snapshot();
        assertEquals(ARITHMETIC_RANGE, ledger.reserve(2, BUY, 1));
        assertEquals(before, ledger.snapshot());
        assertTrue(ledger.fill(1));
        assertEquals(Long.MAX_VALUE, ledger.snapshot().filled());
        assertEquals(ARITHMETIC_RANGE, ledger.reserve(2, BUY, 1));
        assertEquals(ACCEPTED, ledger.reserve(2, SELL, Long.MAX_VALUE));
        assertTrue(ledger.fill(2));
        assertEquals(0, ledger.snapshot().filled());
    }

    @Test
    void twoThreadsCannotBothReserveTheSameRemainingCapacity() throws Exception {
        var ledger = new ExposureReservationLedger(10);
        var gate = new CyclicBarrier(2);
        var workers = Executors.newFixedThreadPool(2);
        try {
            var first = workers.submit(() -> {
                gate.await(5, TimeUnit.SECONDS);
                return ledger.reserve(1, BUY, 7);
            });
            var second = workers.submit(() -> {
                gate.await(5, TimeUnit.SECONDS);
                return ledger.reserve(2, BUY, 7);
            });
            var responses = java.util.List.of(first.get(6, TimeUnit.SECONDS), second.get(6, TimeUnit.SECONDS));
            assertTrue(responses.containsAll(java.util.List.of(ACCEPTED, LIMIT_EXCEEDED)));
            assertEquals(7, ledger.snapshot().maximumPossible());
        } finally {
            workers.shutdownNow();
        }
    }
}
