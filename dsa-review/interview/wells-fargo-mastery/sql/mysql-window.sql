-- MySQL 8. price is DECIMAL(10,2); changed_at is DATE.
-- Policy extension for ambiguous latest rows: greatest id within the latest date;
-- missing prices are absent observations. On original unique-date data, the id clause is inert.
WITH ranked AS (
    SELECT product_id, price,
           ROUND(AVG(price) OVER (PARTITION BY product_id), 2) AS average_price,
           ROW_NUMBER() OVER (PARTITION BY product_id ORDER BY changed_at DESC, id DESC) AS rn
    FROM price_history
    WHERE price IS NOT NULL
)
SELECT p.id AS product_id, p.name,
       CAST(r.price AS DECIMAL(10,2)) AS current_price,
       CAST(r.average_price AS DECIMAL(10,2)) AS average_price
FROM ranked r JOIN products p ON p.id = r.product_id
WHERE r.rn = 1 AND r.price > r.average_price * 1.5
ORDER BY r.average_price DESC, p.id ASC;
