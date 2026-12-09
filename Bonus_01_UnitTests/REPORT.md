# Bonus 01 – Unit test generation skill: report

## Results

The metric is the sum of Branch Coverage (JaCoCo) and Mutation Score (PIT 1.15.8) for `commons-csv`, package `org.apache.commons.csv.*`. It has 906 branches and 925 mutants. Every number comes from the lecturer's `generate_reports.py`, read from the generated reports. Every suite was generated from scratch by a subagent that followed only the skill.

| Suite | Model | Tests | Branch cov. | Mutation score | **Sum** |
|---|---|---|---|---|---|
| Original hand-written suite (baseline) | – | 1626 runs | 98.12 % | 95.57 % | 193.69 |
| Skill v0 | Sonnet | 350 | build failed | – | **0** |
| Skill v0, license headers added by hand (diagnostic) | Sonnet | 350 | 96.69 % | 95.03 % | 191.72 |
| **Skill v1** | **Sonnet** | 307 | **99.34 %** | **97.62 %** | **196.96** |
| Skill v1 | Haiku | 286 | 94.92 % | 95.57 % | 190.49 |

- **Skill v1 with Sonnet beats the hand-written suite by 3.3 points.** It uses a fifth of the test runs and about a third of the lines (4.0 k against 13.2 k).
- **The same skill with Haiku loses 6.5 points against Sonnet.** It still matches the baseline's mutation score.
- **v0 scored 0.** The project runs an Apache RAT license-header check in the `test` phase, and that check rejected every generated file without a header.
- In v1, the agents' **own numbers matched the official run exactly** with both models. In v0, the agent had reported 99.1 % branch coverage; the real figure was 96.69 %.

Cost per generation run:

| Run | Duration | Tool calls | Tokens | Improvement rounds |
|---|---|---|---|---|
| v0 Sonnet | 10 min | 31 | 182 k | 1 JaCoCo + 1 PIT |
| v1 Sonnet | 15 min | 26 | 230 k | 1 |
| v1 Haiku | 18 min | 50 | 303 k | 3 (the cap) |

## Per class

| Class | Baseline | v1 Sonnet branch / mutation | v1 Haiku branch / mutation |
|---|---|---|---|
| CSVFormat (3.9 k lines) | 98.3 / 96.2 | 99.8 / 97.5 | 95.9 / 96.4 |
| CSVParser | 97.5 / 100 | 98.3 / 99.1 | 89.8 / 93.1 |
| CSVPrinter | 100 / 93.8 | 100 / 100 | 94.1 / 98.8 |
| CSVRecord | 100 / 95.7 | 100 / 100 | 100 / 100 |
| ExtendedBufferedReader | 95.3 / 94.7 | 98.8 / 96.8 | 97.7 / 96.8 |
| Lexer | 98.7 / 90.9 | 98.7 / 94.7 | 93.5 / 90.2 |

## What changed between versions and why

| Problem found | Evidence | Fix in v1 |
|---|---|---|
| Generated files broke the build's static checks | RAT: `UNAPPROVED Count: 11`, so the whole build failed | Hard rule: copy the header of an existing source file verbatim into every new file. Discovery also lists RAT, license, checkstyle, spotless and enforcer plugins. The final check is `mvn test` with no skip flags. |
| The agent estimated metrics | It reported 99.1 %; the official figure was 96.69 % | Hard rule: never estimate; report "not measured" instead. The skill gives exact commands: `awk` over `jacoco.csv`, and `grep` over PIT's `mutations.xml`. Both were checked against the official numbers. |
| Compound conditions half covered | `ch == 'r' \|\| 'n' \|\| 't' \|\| 'b' \|\| 'f'`: 5 of 10 branches missed | One test per operand |
| Multi-character delimiter and escape printing | 13 missed branches and 12 surviving mutants in `printWithEscapes` | Plan option combinations for branches inside private methods |
| `lock.unlock()` removed, and nothing noticed | 4 surviving mutants in `CSVPrinter` | After the call, use the object from another thread inside `assertTimeoutPreemptively` |
| `closeSuppressing` removed, and nothing noticed | 3 surviving mutants | Use a stream that throws on use and records `close()` |
| Effort spent on unkillable mutants | About 15 equivalent mutants and dead branches | Rules for dead code and equivalent mutants. Never assert exact `hashCode` values. |

Effect: CSVPrinter's mutation score went from 91.4 % to 100 %, and CSVFormat's branch coverage from 95.4 % to 99.8 %.

## Findings

1. **Sonnet reached the practical ceiling on commons-csv.** Of the 6 missed branches, 5 are dead code: `default` cases of switches over enums and unreachable EOF checks. Of the 22 surviving mutants, about 17 are equivalent:
   - `hashCode` arithmetic;
   - `pos > start` changed to `>=` before an empty append;
   - return values that every caller ignores.
2. **Weaker models depend on the improvement loop.** Haiku's first green suite scored 87.4 % and 86.7 %. Three rounds added 68 branches and 82 kills, and Haiku was still improving when it hit the 3-round cap. Its 46 remaining missed branches are mostly reachable: single operands of compound conditions, and options of the `CSVParser` builder.
3. **Measurement must be part of the skill.** Without exact commands, the model's self-assessment was wrong by 2.4 points. With them, it was exact for both models.
4. **The environment matters.** PIT 1.15.8 does not run on JDK 25 or newer. The measurements used JDK 21.

## Next version (v2), proposal

The aim is to get weaker models closer to Sonnet, which matters for the held-out evaluation with diverse LLMs.
- Replace the fixed 3-round cap with "continue while a round adds 2 or more branches or kills, at most 6 rounds".
- Close gaps line by line from `jacoco.xml` (`mb > 0`), not class by class.
- Add an explicit list of equivalent-mutant patterns, so weaker models stop spending effort on them.
- For very large classes, build a method index first, then analyse one method at a time.
- Check that v2 does not depend on commons-csv by running it on a second Java repository.

## Safety

The skill contains no external links. It does not spawn subagents, run git commands, or touch anything outside `src/test/java`. It never modifies production code or the build configuration.
