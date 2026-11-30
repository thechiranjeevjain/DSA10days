-- Work in a scratch copy. Inputs are available in ../sql/schema.sql and ../sql/fixtures.sql.
-- SQLite: products(id,name,brand), price_history(id,product_id,price_cents,changed_at).
-- ISO YYYY-MM-DD dates, nullable cents; ties on date use ascending/descending id as appropriate.

-- query: mock1
-- TODO Return product_id, name, current_price and previous_price.

-- query: mock2
-- TODO Return brand, product_id and score.

-- query: mock3
-- TODO Use :as_of; return product_id, observation_count and average_cents.
