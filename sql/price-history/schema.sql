PRAGMA foreign_keys = ON;

CREATE TABLE products (
    id INTEGER PRIMARY KEY,
    name TEXT NOT NULL,
    brand TEXT NOT NULL
);

-- Each cent amount is exact in SQLite. A NULL observation is excluded before ranking and aggregation.
CREATE TABLE price_history (
    id INTEGER PRIMARY KEY,
    product_id INTEGER NOT NULL REFERENCES products(id),
    price_cents INTEGER CHECK (
        price_cents IS NULL OR (typeof(price_cents) = 'integer' AND price_cents BETWEEN 0 AND 9999999999)
    ),
    changed_at TEXT NOT NULL
);

CREATE INDEX price_product_date ON price_history(product_id, changed_at DESC, id DESC);
