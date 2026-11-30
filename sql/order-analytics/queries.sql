-- query: latest_order
WITH ranked AS (
    SELECT *, ROW_NUMBER() OVER (PARTITION BY account_id ORDER BY created_at DESC, id DESC) AS rn
    FROM orders
)
SELECT account_id, id FROM ranked WHERE rn = 1 ORDER BY account_id;

-- query: accounts_above_threshold
WITH ordered AS (
    SELECT *, ROW_NUMBER() OVER (PARTITION BY execution_id ORDER BY ingest_id) AS seen
    FROM execution_events
)
SELECT orders.account_id, SUM(ordered.quantity * ordered.price_ticks) AS notional_ticks
FROM ordered JOIN orders ON orders.id = ordered.order_id
WHERE ordered.seen = 1
GROUP BY orders.account_id
HAVING SUM(ordered.quantity * ordered.price_ticks) > :limit_ticks
ORDER BY orders.account_id;

-- query: orders_without_fills
SELECT id FROM orders
WHERE NOT EXISTS (SELECT 1 FROM execution_events WHERE execution_events.order_id = orders.id)
ORDER BY id;

-- query: duplicate_execution_ids
SELECT execution_id, COUNT(*) AS copies FROM execution_events
GROUP BY execution_id HAVING COUNT(*) > 1 ORDER BY execution_id;

-- query: running_executed_quantity
WITH ordered AS (
    SELECT *, ROW_NUMBER() OVER (PARTITION BY execution_id ORDER BY ingest_id) AS seen
    FROM execution_events
)
SELECT order_id, execution_id,
       SUM(quantity) OVER (PARTITION BY order_id ORDER BY executed_at, ingest_id
                           ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW) AS cumulative
FROM ordered WHERE seen = 1
ORDER BY order_id, executed_at, ingest_id;
