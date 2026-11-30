"""Run every SQLite query against fixed cases and compare original variants with an exact oracle."""
from argparse import ArgumentParser
from collections import defaultdict
from decimal import Decimal, ROUND_HALF_UP
from pathlib import Path
import random
import re
import sqlite3

HERE = Path(__file__).resolve().parent
SEED = 51872


def queries(path):
    text = path.read_text(encoding="utf-8")
    pieces = re.split(r"(?m)^-- query: ([a-z0-9_]+)\s*$", text)
    return dict(zip(pieces[1::2], (sql.strip() for sql in pieces[2::2])))


def database():
    connection = sqlite3.connect(":memory:")
    connection.executescript((HERE / "schema.sql").read_text(encoding="utf-8"))
    return connection


def assert_equal(actual, expected, context):
    if actual != expected:
        raise AssertionError(f"{context}\nexpected: {expected}\nactual: {actual}")


def oracle(products, history):
    by_product = defaultdict(list)
    for item_id, product_id, cents, date in history:
        if cents is not None:
            by_product[product_id].append((date, item_id, cents))
    rows = []
    for product_id, name, _ in products:
        items = by_product[product_id]
        if not items:
            continue
        current = max(items)[2]
        avg = int((Decimal(sum(item[2] for item in items)) / len(items)).quantize(
            Decimal("1"), rounding=ROUND_HALF_UP
        ))
        if 2 * current > 3 * avg:
            rows.append((product_id, name, current, avg))
    return sorted(rows, key=lambda row: (-row[3], row[0]))


def fixed_cases(connection, original, variations):
    connection.executescript((HERE / "fixtures.sql").read_text(encoding="utf-8"))
    expected = [
        (101, "Mate Pro X", 350000, 226005),
        (105, "Above threshold", 16000, 10000),
        (109, "Same average", 18000, 10000),
        (110, "Missing price", 9000, 5000),
        (107, "Three observations", 9000, 4000),
        (112, "Same date", 150, 57),
        (115, "Four increases", 5, 3),
    ]
    # Product 113 is exactly at the threshold; two latest-date rows do not make it eligible.
    for name, sql in original.items():
        assert_equal(connection.execute(sql).fetchall(), expected, f"fixed {name}")
    result = {name: connection.execute(sql, {"as_of": "2023-09-20"}).fetchall()
              for name, sql in variations.items()}
    later = next(row for row in result["previous_and_next"] if row[1] == 1202)
    assert_equal(later[3:], (0, 150, None), "previous zero, next within same date")
    assert_equal(dict(result["median"])[108], 2.5, "even median")
    assert_equal(dict(((row[0], row[1]), row[2]) for row in result["seven_calendar_days"])[(115, 1504)],
                 4.0, "calendar gap excludes September 5 from September 12")
    assert_equal(result["three_increases"], [(115, 1504), (115, 1505)], "streak endpoints")
    assert_equal(result["top_three_per_brand"][:3], [("A", 101, 247990, 1),
                 ("A", 110, 8000, 2), ("A", 107, 7000, 3)], "three strongest increases")
    assert_equal([row[0] for row in result["without_recent_changes"]], [111, 114], "absence")
    assert_equal([row[1] for row in result["latest_three"] if row[0] == 115],
                 [1505, 1504, 1503], "three latest observations")
    assert_equal([row for row in result["monthly_and_running"] if row[0] == 115],
                 [(115, "2023-09", 15, 15, None)], "monthly totals")
    print("Fixed output (currency shown to two decimals)")
    for product, name, current, average in expected:
        print(f"{product:3} {name:20} {Decimal(current) / 100:10.2f} {Decimal(average) / 100:10.2f}")


def mock_cases(connection):
    mocks = queries(HERE.parent / "mocks" / "answers.sql")
    rows = connection.execute(mocks["mock1"]).fetchall()
    assert_equal([row[0] for row in rows], [101, 104, 105, 107, 108, 109, 110, 112],
                 "mock1 strictly greater than 25 percent; latest and prior")
    assert_equal(rows[0], (101, "Mate Pro X", 350000, 102010), "mock1 dates beat IDs")
    assert_equal(connection.execute(mocks["mock2"]).fetchall(),
                 [("A", 101, 247990), ("A", 107, 8000), ("A", 110, 8000),
                  ("B", 109, 16000), ("B", 105, 12000)],
                 "mock2 rises by brand")
    coverage = connection.execute(mocks["mock3"], {"as_of": "2023-09-12"}).fetchall()
    assert_equal(coverage[:2], [(115, 1, 4), (101, 0, None)], "mock3 dates and empty rows")
    assert_equal(len(coverage), 15, "mock3 includes all products")


def random_cases(original):
    randomizer = random.Random(SEED)
    for trial in range(120):
        products = [(n, f"P{n}", "A") for n in range(1, 11)]
        history = []
        for product, _, _ in products:
            for _ in range(randomizer.randrange(8)):
                cents = randomizer.choice([None, randomizer.randrange(70), randomizer.randrange(1_000_000)])
                date = f"2023-09-{randomizer.randrange(1, 6):02}"
                history.append((len(history) + 1, product, cents, date))
        expected = oracle(products, history)
        randomizer.shuffle(history)
        with database() as connection:
            connection.executemany("INSERT INTO products VALUES (?, ?, ?)", products)
            connection.executemany("INSERT INTO price_history VALUES (?, ?, ?, ?)", history)
            for name, sql in original.items():
                assert_equal(connection.execute(sql).fetchall(), expected,
                             f"{name} seed={SEED} trial={trial} history={history}")
        connection.close()


def main():
    parser = ArgumentParser(description=__doc__)
    parser.add_argument("--explain", action="store_true", help="Print local SQLite query plans")
    args = parser.parse_args()
    original = queries(HERE / "queries.sql")
    variations = queries(HERE / "variations.sql")
    with database() as connection:
        fixed_cases(connection, original, variations)
        mock_cases(connection)
        if args.explain:
            for name, sql in original.items():
                print(name, connection.execute("EXPLAIN QUERY PLAN " + sql).fetchall())
    connection.close()
    random_cases(original)
    print(f"SQLite {sqlite3.sqlite_version}: {len(original)} original forms, "
          f"{len(variations)} variations, 3 mock answers, 120 differential datasets (seed {SEED}) passed")


if __name__ == "__main__":
    main()
