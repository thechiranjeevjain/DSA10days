PRAGMA foreign_keys = ON;

CREATE TABLE orders (
    id INTEGER PRIMARY KEY,
    account_id TEXT NOT NULL,
    created_at TEXT NOT NULL
);

-- This is a raw feed. Retransmissions may reuse execution_id. A duplicate is assumed
-- to repeat the same payload for these exercises. Conflicting payloads need reconciliation.
CREATE TABLE execution_events (
    ingest_id INTEGER PRIMARY KEY,
    execution_id TEXT NOT NULL,
    order_id INTEGER NOT NULL REFERENCES orders(id),
    executed_at TEXT NOT NULL,
    quantity INTEGER NOT NULL CHECK (quantity > 0),
    price_ticks INTEGER NOT NULL CHECK (price_ticks > 0)
);

CREATE INDEX orders_account_time ON orders (account_id, created_at DESC, id DESC);

INSERT INTO orders VALUES
    (12, 'A', '2026-01-03T09:00:00'),
    (11, 'A', '2026-01-03T09:00:00'),
    (13, 'A', '2026-01-03T08:59:00'),
    (21, 'B', '2026-01-03T10:00:00'),
    (31, 'C', '2026-01-03T09:01:00');

INSERT INTO execution_events VALUES
    (101, 'x1', 11, '2026-01-03T09:00:01', 4, 10),
    (102, 'x1', 11, '2026-01-03T09:00:01', 4, 10),
    (103, 'x2', 11, '2026-01-03T09:00:01', 3, 10),
    (104, 'x3', 13, '2026-01-03T08:59:05', 2, 15),
    (105, 'x4', 21, '2026-01-03T10:00:05', 2, 40);
