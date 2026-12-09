#!/usr/bin/env python3
"""List missed branches (JaCoCo XML) and not-killed mutants (PIT HTML) with their source lines.

Usage: python3 tools/list_gaps.py [project_dir]
Run after tools/run_reports.sh.
"""
import glob
import html
import re
import sys
import xml.etree.ElementTree as ET
from pathlib import Path

project = Path(sys.argv[1] if len(sys.argv) > 1 else Path(__file__).parent.parent / "commons-csv").resolve()
src = project / "src" / "main" / "java"


def source_lines(name):
    hits = list(src.rglob(name))
    return hits[0].read_text().splitlines() if hits else []


tree = ET.parse(project / "target" / "site" / "jacoco" / "jacoco.xml")
for sf in tree.iter("sourcefile"):
    lines = source_lines(sf.get("name"))
    for line in sf.iter("line"):
        mb = int(line.get("mb"))
        if mb:
            n = int(line.get("nr"))
            total = mb + int(line.get("cb"))
            print(f"BR {sf.get('name')}:{n} missed {mb}/{total}  {lines[n - 1].strip()[:110]}")
print()
for f in sorted(glob.glob(str(project / "target" / "pit-reports" / "**" / "*.java.html"), recursive=True)):
    name = Path(f).name.replace(".java.html", "")
    lines = source_lines(name + ".java")
    ln, seen = None, set()
    for row in open(f):
        m = re.search(r"<a name='[^']*_(\d+)'/>", row)
        if m:
            ln = int(m.group(1))
        m = re.match(r"\d+\. (.*?) &rarr; (SURVIVED|NO_COVERAGE)", row.strip())
        if m and (ln, m.group(1)) not in seen:
            seen.add((ln, m.group(1)))
            print(f"MU {name}:{ln} [{m.group(2)}] {html.unescape(m.group(1))[:90]} || {lines[ln - 1].strip()[:70]}")
