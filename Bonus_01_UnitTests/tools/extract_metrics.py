#!/usr/bin/env python3
"""Extract Branch Coverage (JaCoCo) and Mutation Score (PIT) from generated reports.

Usage: python3 tools/extract_metrics.py [project_dir]
Prints a one-line summary plus a per-class table.
"""
import csv
import re
import sys
from pathlib import Path

project = Path(sys.argv[1] if len(sys.argv) > 1 else Path(__file__).parent.parent / "commons-csv").resolve()


def jacoco():
    path = project / "target" / "site" / "jacoco" / "jacoco.csv"
    if not path.exists():
        return None, {}
    per_class, missed_t, covered_t = {}, 0, 0
    with path.open() as f:
        for row in csv.DictReader(f):
            m, c = int(row["BRANCH_MISSED"]), int(row["BRANCH_COVERED"])
            missed_t += m
            covered_t += c
            cls = row["CLASS"].split(".")[0]
            pm, pc = per_class.get(cls, (0, 0))
            per_class[cls] = (pm + m, pc + c)
    total = missed_t + covered_t
    return (covered_t, total), per_class


def pit():
    root = project / "target" / "pit-reports"
    if not root.exists():
        return None, {}
    candidates = sorted([p for p in root.rglob("index.html")], key=lambda p: p.stat().st_mtime, reverse=True)
    # top-level index: the one directly in pit-reports or its newest timestamp dir
    top = next((p for p in candidates if p.parent == root or p.parent.parent == root), None)
    if not top:
        return None, {}
    html = top.read_text()
    # Summary table: Number of Classes | Line Coverage | Mutation Coverage | Test Strength
    fracs = re.findall(r"(\d+)/(\d+)", html)
    killed = None
    # Find the mutation coverage cell in the project summary (2nd fraction)
    if len(fracs) >= 2:
        killed = (int(fracs[1][0]), int(fracs[1][1]))
    per_class = {}
    for pkg_index in top.parent.glob("*/index.html"):
        text = pkg_index.read_text()
        for m in re.finditer(r'<a href="\./([A-Za-z0-9_$]+)\.java\.html">.*?</a>(.*?)</tr>', text, re.S):
            fr = re.findall(r"(\d+)/(\d+)", m.group(2))
            if len(fr) >= 2:
                per_class[m.group(1)] = (int(fr[1][0]), int(fr[1][1]))
    return killed, per_class


def pct(t):
    return 100.0 * t[0] / t[1] if t and t[1] else 0.0


b, b_cls = jacoco()
mu, mu_cls = pit()
print(f"Branch coverage: {b[0]}/{b[1]} = {pct(b):.2f} %" if b else "Branch coverage: n/a")
print(f"Mutation score:  {mu[0]}/{mu[1]} = {pct(mu):.2f} %" if mu else "Mutation score: n/a")
if b and mu:
    print(f"Sum (Branch % + Mutation %): {pct(b) + pct(mu):.2f}")
print()
print(f"| Class | Branch cov. | Mutation score |")
print(f"|---|---|---|")
for cls in sorted(set(b_cls) | set(mu_cls)):
    bm = b_cls.get(cls)
    bstr = f"{bm[1]}/{bm[0] + bm[1]} ({100.0 * bm[1] / (bm[0] + bm[1]):.1f} %)" if bm and (bm[0] + bm[1]) else "–"
    mm = mu_cls.get(cls)
    mstr = f"{mm[0]}/{mm[1]} ({pct(mm):.1f} %)" if mm else "–"
    print(f"| {cls} | {bstr} | {mstr} |")
