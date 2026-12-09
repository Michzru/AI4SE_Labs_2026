# Bonus 01 – Generate unit tests

> **Report: [REPORT.md](REPORT.md)**: results, what changed between versions, findings.

The goal is a **skill** that makes a coding assistant generate JUnit tests with the highest **Branch Coverage (JaCoCo) + Mutation Score (PIT)**. The skill was developed on `commons-csv`.

| Assignment output | File |
|---|---|
| The skill (current version, v1) | [skill/java-unit-test-generator/SKILL.md](skill/java-unit-test-generator/SKILL.md) |
| Full text of each skill version | [skill_versions/v0/SKILL.md](skill_versions/v0/SKILL.md), [skill_versions/v1/SKILL.md](skill_versions/v1/SKILL.md) |
| Version record with metrics | [SKILL_VERSIONS.md](SKILL_VERSIONS.md) |
| Report | [REPORT.md](REPORT.md) |

**Result:** skill v1 with Sonnet scored **99.34 % branch + 97.62 % mutation = 196.96**, above the original hand-written suite (193.69). The same skill with Haiku scored 190.49.

## Supporting files

| What | File |
|---|---|
| Measurement: the lecturer's `generate_reports.py` on JDK 21, then metric extraction | [tools/run_reports.sh](tools/run_reports.sh), [tools/extract_metrics.py](tools/extract_metrics.py) |
| List of missed branches and surviving mutants, with their source lines | [tools/list_gaps.py](tools/list_gaps.py) |
| Metrics of every run | `results/*_metrics.txt` |
| Gaps of every run | `results/*_gaps.txt` |
| Generated test suites | `results/v0_tests/`, `results/v1_tests/`, `results/v1_haiku_tests/` |
| Test suite currently in the repo | `commons-csv/src/test/java`, a copy of the v1 (Sonnet) suite |

The original tests were deleted from `commons-csv/src/test/java`. They can be restored from git (commit `bf32b89`).

## How to measure

Prerequisites: Maven and JDK 21 (`brew install maven openjdk@21`). PIT 1.15.8 does not run on JDK 25 or newer (`Unsupported class file major version 69`).

```bash
tools/run_reports.sh > results/<version>_run.log 2>&1
```

```bash
python3 tools/list_gaps.py
```

A full run (JaCoCo + PIT) takes about 1.5 to 2.5 minutes.
