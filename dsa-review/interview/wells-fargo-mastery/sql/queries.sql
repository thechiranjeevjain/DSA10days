-- query: self_join
WITH grouped AS (
    SELECT p.id product_id, p.name, latest.price_cents current_price,
           (2 * SUM(history.price_cents) + COUNT(*)) / (2 * COUNT(*)) average_price
    FROM products p
    JOIN price_history latest ON latest.product_id = p.id AND latest.price_cents IS NOT NULL
    JOIN price_history history ON history.product_id = p.id AND history.price_cents IS NOT NULL
    WHERE latest.id = (
        SELECT id FROM price_history
        WHERE product_id = p.id AND price_cents IS NOT NULL
        ORDER BY changed_at DESC, id DESC LIMIT 1
    )
    GROUP BY p.id, p.name, latest.price_cents
)
SELECT * FROM grouped WHERE 2 * current_price > 3 * average_price
ORDER BY average_price DESC, product_id ASC;

-- query: aggregate_join
WITH aggregate AS (
    SELECT product_id, MAX(changed_at) recent_date,
           (2 * SUM(price_cents) + COUNT(*)) / (2 * COUNT(*)) average_price
    FROM price_history WHERE price_cents IS NOT NULL GROUP BY product_id
), latest_id AS (
    SELECT a.product_id, a.average_price, MAX(h.id) id
    FROM aggregate a JOIN price_history h
      ON h.product_id = a.product_id AND h.changed_at = a.recent_date
     AND h.price_cents IS NOT NULL
    GROUP BY a.product_id, a.average_price
)
SELECT p.id product_id, p.name, h.price_cents current_price, a.average_price
FROM latest_id a JOIN products p ON a.product_id = p.id
JOIN price_history h ON h.id = a.id
WHERE 2 * h.price_cents > 3 * a.average_price
ORDER BY a.average_price DESC, p.id ASC;

-- query: scalar_subqueries
WITH prices AS (
    SELECT p.id product_id, p.name,
           (SELECT price_cents FROM price_history WHERE product_id = p.id AND price_cents IS NOT NULL
            ORDER BY changed_at DESC, id DESC LIMIT 1) current_price,
           (SELECT (2 * SUM(price_cents) + COUNT(*)) / (2 * COUNT(*))
            FROM price_history WHERE product_id = p.id AND price_cents IS NOT NULL) average_price
    FROM products p
)
SELECT * FROM prices WHERE 2 * current_price > 3 * average_price
ORDER BY average_price DESC, product_id ASC;

-- query: window
WITH ranked AS (
    SELECT product_id, price_cents current_price,
           (2 * SUM(price_cents) OVER per_product + COUNT(*) OVER per_product)
               / (2 * COUNT(*) OVER per_product) average_price,
           ROW_NUMBER() OVER (PARTITION BY product_id ORDER BY changed_at DESC, id DESC) rn
    FROM price_history WHERE price_cents IS NOT NULL
    WINDOW per_product AS (PARTITION BY product_id)
)
SELECT p.id product_id, p.name, r.current_price, r.average_price
FROM ranked r JOIN products p ON p.id = r.product_id
WHERE r.rn = 1 AND 2 * r.current_price > 3 * r.average_price
ORDER BY r.average_price DESC, p.id ASC;

-- query: conditional_aggregate
WITH latest AS (
    SELECT product_id, id, price_cents,
           ROW_NUMBER() OVER (PARTITION BY product_id ORDER BY changed_at DESC, id DESC) rn
    FROM price_history WHERE price_cents IS NOT NULL
), aggregated AS (
    SELECT product_id, MAX(CASE WHEN rn = 1 THEN price_cents END) current_price,
           (2 * SUM(price_cents) + COUNT(*)) / (2 * COUNT(*)) average_price
    FROM latest GROUP BY product_id
)
SELECT p.id product_id, p.name, a.current_price, a.average_price
FROM aggregated a JOIN products p ON p.id = a.product_id
WHERE 2 * a.current_price > 3 * a.average_price
ORDER BY a.average_price DESC, p.id ASC;
