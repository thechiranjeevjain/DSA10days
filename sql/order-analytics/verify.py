"""Validate synthetic order analytics against fixed expected rows using SQLite."""
from pathlib import Path
import re
import sqlite3


def main():
    folder = Path(__file__).resolve().parent
    expected = {
        "latest_order": [("A", 12), ("B", 21), ("C", 31)],
        "accounts_above_threshold": [("A", 100)],
        "orders_without_fills": [(12,), (31,)],
        "duplicate_execution_ids": [("x1", 2)],
        "running_executed_quantity": [(11, "x1", 4), (11, "x2", 7), (13, "x3", 2), (21, "x4", 2)],
    }
    sql = (folder / "queries.sql").read_text(encoding="utf-8")
    queries = re.split(r"(?m)^-- query: (\w+)\s*$", sql)
    named_queries = dict(zip(queries[1::2], queries[2::2]))
    if set(named_queries) != set(expected):
        raise AssertionError(f"Unexpected query names: {list(named_queries)}")
    db = sqlite3.connect(":memory:")
    try:
        db.executescript((folder / "fixtures.sql").read_text(encoding="utf-8"))
        for name, statement in named_queries.items():
            rows = db.execute(statement, {"limit_ticks": 80}).fetchall()
            if rows != expected[name]:
                raise AssertionError(f"{name}: expected {expected[name]}, got {rows}")
            print(name, rows)
    finally:
        db.close()
    print(f"SQLite {sqlite3.sqlite_version}: {len(named_queries)} order queries passed")


if __name__ == "__main__":
    main()
