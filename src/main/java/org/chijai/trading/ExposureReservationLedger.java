package org.chijai.trading;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Interview model for one account/instrument. Quantities are integer units. */
public final class ExposureReservationLedger {
    public enum Side { BUY, SELL }
    public enum Admission { ACCEPTED, DUPLICATE, CONFLICT, LIMIT_EXCEEDED, ARITHMETIC_RANGE }
    public enum Status { OPEN, FILLED, CANCELED }

    public record Snapshot(long filled, long openBuys, long openSells) {
        public long minimumPossible() {
            return filled - openSells;
        }

        public long maximumPossible() {
            return filled + openBuys;
        }
    }

    private record Order(Side side, long quantity, Status status) {
        Order withStatus(Status next) {
            return new Order(side, quantity, next);
        }
    }

    private final long limit;
    private final Map<Long, Order> orders = new HashMap<>();
    private long filled;
    private long openBuys;
    private long openSells;

    public ExposureReservationLedger(long limit) {
        if (limit < 0) {
            throw new IllegalArgumentException("limit must be nonnegative");
        }
        this.limit = limit;
    }

    /** A retry of an admitted ID is a duplicate, including after fill or cancel. */
    public synchronized Admission reserve(long id, Side side, long quantity) {
        Objects.requireNonNull(side, "side");
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be positive");
        }
        Order previous = orders.get(id);
        if (previous != null) {
            return previous.side() == side && previous.quantity() == quantity
                    ? Admission.DUPLICATE : Admission.CONFLICT;
        }

        long nextBuys = openBuys;
        long nextSells = openSells;
        try {
            if (side == Side.BUY) {
                nextBuys = Math.addExact(openBuys, quantity);
            } else {
                nextSells = Math.addExact(openSells, quantity);
            }
            long maximum = Math.addExact(filled, nextBuys);
            long minimum = Math.subtractExact(filled, nextSells);
            if (maximum > limit || minimum < -limit) {
                return Admission.LIMIT_EXCEEDED;
            }
        } catch (ArithmeticException outOfRange) {
            return Admission.ARITHMETIC_RANGE;
        }
        orders.put(id, new Order(side, quantity, Status.OPEN));
        openBuys = nextBuys;
        openSells = nextSells;
        return Admission.ACCEPTED;
    }

    /** Full fill only. The caller confirms the terminal transition before applying it. */
    public synchronized boolean fill(long id) {
        return finish(id, Status.FILLED);
    }

    /** Call following a confirmed terminal cancellation. */
    public synchronized boolean cancel(long id) {
        return finish(id, Status.CANCELED);
    }

    private boolean finish(long id, Status status) {
        Order order = orders.get(id);
        if (order == null || order.status() != Status.OPEN) {
            return false;
        }
        long quantity = order.quantity();
        if (order.side() == Side.BUY) {
            if (status == Status.FILLED) {
                filled += quantity;
            }
            openBuys -= quantity;
        } else {
            if (status == Status.FILLED) {
                filled -= quantity;
            }
            openSells -= quantity;
        }
        orders.put(id, order.withStatus(status));
        return true;
    }

    public synchronized Snapshot snapshot() {
        return new Snapshot(filled, openBuys, openSells);
    }
}
