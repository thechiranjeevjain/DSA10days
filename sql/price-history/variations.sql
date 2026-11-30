-- query: previous_and_next
SELECT product_id, id, price_cents, previous_price, next_price,
       100.0 * (price_cents - previous_price) / NULLIF(previous_price, 0) AS pct_change
FROM (
    SELECT product_id, id, price_cents,
           LAG(price_cents) OVER chronological AS previous_price,
           LEAD(price_cents) OVER chronological AS next_price
    FROM price_history WHERE price_cents IS NOT NULL
    WINDOW chronological AS (PARTITION BY product_id ORDER BY changed_at, id)
)
ORDER BY product_id, id;

-- query: median
WITH ranked AS (
    SELECT product_id, price_cents,
           ROW_NUMBER() OVER (PARTITION BY product_id ORDER BY price_cents, id) rn,
           COUNT(*) OVER (PARTITION BY product_id) n
    FROM price_history WHERE price_cents IS NOT NULL
)
SELECT product_id, AVG(price_cents) median_cents
FROM ranked WHERE rn IN ((n + 1) / 2, (n + 2) / 2)
GROUP BY product_id ORDER BY product_id;

-- query: seven_calendar_days
SELECT p.product_id, p.id, AVG(h.price_cents) AS average_cents
FROM price_history p JOIN price_history h
  ON h.product_id = p.product_id AND h.price_cents IS NOT NULL
 AND h.changed_at BETWEEN DATE(p.changed_at, '-6 days') AND p.changed_at
WHERE p.price_cents IS NOT NULL
GROUP BY p.product_id, p.id ORDER BY p.product_id, p.id;

-- query: three_increases
WITH previous AS (
    SELECT product_id, id, changed_at, price_cents,
           LAG(price_cents) OVER (PARTITION BY product_id ORDER BY changed_at,id) previous_price
    FROM price_history WHERE price_cents IS NOT NULL
), flags AS (
    SELECT *, CASE WHEN price_cents > previous_price THEN 1 ELSE 0 END AS increased
    FROM previous
), streaks AS (
    SELECT *, SUM(increased) OVER (PARTITION BY product_id ORDER BY changed_at,id
                                  ROWS BETWEEN 2 PRECEDING AND CURRENT ROW) AS run_count
    FROM flags
)
SELECT product_id,id FROM streaks WHERE run_count = 3 ORDER BY product_id, changed_at,id;

-- query: top_three_per_brand
WITH changes AS (
    SELECT product_id, price_cents - LAG(price_cents) OVER (
        PARTITION BY product_id ORDER BY changed_at,id
    ) AS increase
    FROM price_history WHERE price_cents IS NOT NULL
), best_per_product AS (
    SELECT product_id, MAX(increase) AS increase
    FROM changes WHERE increase > 0 GROUP BY product_id
), ranked AS (
    SELECT p.brand,p.id,b.increase,
           ROW_NUMBER() OVER (PARTITION BY p.brand ORDER BY b.increase DESC,p.id) rank
    FROM best_per_product b JOIN products p ON p.id = b.product_id
)
SELECT brand,id,increase,rank FROM ranked WHERE rank <= 3 ORDER BY brand,rank;

-- query: without_recent_changes
SELECT id,name FROM products p
WHERE NOT EXISTS (
    SELECT 1 FROM price_history h
    WHERE h.product_id = p.id AND h.price_cents IS NOT NULL
      AND h.changed_at BETWEEN DATE(:as_of,'-29 days') AND :as_of
)
ORDER BY id;

-- query: latest_three
SELECT product_id,id,price_cents,rn FROM (
    SELECT product_id,id,price_cents,
           ROW_NUMBER() OVER (PARTITION BY product_id ORDER BY changed_at DESC,id DESC) rn
    FROM price_history WHERE price_cents IS NOT NULL
) WHERE rn <= 3 ORDER BY product_id,rn;

-- query: monthly_and_running
WITH monthly AS (
    SELECT product_id, SUBSTR(changed_at,1,7) month, SUM(price_cents) cents
    FROM price_history WHERE price_cents IS NOT NULL GROUP BY product_id,month
), metrics AS (
    SELECT *, SUM(cents) OVER (
               PARTITION BY product_id ORDER BY month ROWS UNBOUNDED PRECEDING
           ) running_cents,
           LAG(cents) OVER (PARTITION BY product_id ORDER BY month) previous_month_cents
    FROM monthly
)
SELECT product_id,month,cents,running_cents,
       100.0*(cents-previous_month_cents)/NULLIF(previous_month_cents,0) AS pct_change
FROM metrics ORDER BY product_id,month;
