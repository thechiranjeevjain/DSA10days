-- query: mock1
WITH sequence AS (
    SELECT product_id, price_cents, LAG(price_cents) OVER chronological AS previous_price,
           ROW_NUMBER() OVER (PARTITION BY product_id ORDER BY changed_at DESC,id DESC) rn
    FROM price_history WHERE price_cents IS NOT NULL
    WINDOW chronological AS (PARTITION BY product_id ORDER BY changed_at,id)
)
SELECT p.id product_id,p.name,s.price_cents current_price,s.previous_price
FROM sequence s JOIN products p ON p.id=s.product_id
WHERE s.rn=1 AND s.previous_price>0 AND 4*s.price_cents>5*s.previous_price
ORDER BY product_id;

-- query: mock2
WITH changes AS (
    SELECT product_id, price_cents-LAG(price_cents) OVER (
        PARTITION BY product_id ORDER BY changed_at,id
    ) delta
    FROM price_history WHERE price_cents IS NOT NULL
), scores AS (
    SELECT product_id,SUM(delta) score FROM changes WHERE delta>0 GROUP BY product_id
), ranking AS (
    SELECT p.brand,s.product_id,s.score,DENSE_RANK() OVER (PARTITION BY p.brand ORDER BY s.score DESC) cohort
    FROM scores s JOIN products p ON p.id=s.product_id
)
SELECT brand,product_id,score FROM ranking WHERE cohort<=2 ORDER BY brand,score DESC,product_id;

-- query: mock3
SELECT p.id product_id,COUNT(h.id) observation_count,
       (2*SUM(h.price_cents)+COUNT(h.id))/(2*NULLIF(COUNT(h.id),0)) average_cents
FROM products p LEFT JOIN price_history h
    ON h.product_id=p.id AND h.price_cents IS NOT NULL
   AND h.changed_at BETWEEN DATE(:as_of,'-6 days') AND :as_of
GROUP BY p.id ORDER BY observation_count DESC,product_id ASC;
