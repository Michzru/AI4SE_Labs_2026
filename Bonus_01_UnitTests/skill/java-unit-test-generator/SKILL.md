---
name: java-unit-test-generator
description: Generate a JUnit unit test suite for the Java classes of a Maven project that maximizes branch coverage (JaCoCo) and mutation score (PIT). Use when asked to write, generate or improve unit tests for Java source code.
---

# Java unit test generator

Goal: a **green, deterministic** test suite with maximal **branch coverage + mutation score**, that passes the project's **own unmodified build**.
Every branch must be executed, and every executed line must have its result **checked by an exact assertion** – coverage without assertions does not kill mutants.

## 0. Hard rules (read first)

1. **Never estimate or guess metrics.** Every coverage or mutation number you mention or use for a decision must be read from a report file produced in this session, with the command in section 6. If you have not run the report, say "not measured". Do not round up, do not extrapolate from a subset of classes.
2. **Every new file must pass the project's static checks.** Copy the header comment block (license/copyright) of an existing file in `src/main/java` **verbatim** to the top of every test file you create, above `package`. If production files have no header, add none.
3. **The final check is the unmodified build** (section 5, step 3). Skip flags are allowed only for speed while iterating.
4. Never modify production code, `pom.xml` or build configuration. Never use reflection to force a branch.

## 1. Discover the project (do not skip)

Read `pom.xml` (and its parent if relevant) and note:
- Test framework and version: JUnit 5 (`junit-jupiter`) or JUnit 4 (`junit`). Use only what is on the test classpath.
- Mocking library (e.g. `mockito-core`) – use only if declared.
- Java language level (`maven.compiler.source` / `target` / `release`). If it is 8, do **not** use `var`, text blocks, records, `List.of`, `String.repeat`, switch expressions or other newer APIs.
- Plugins that run in the `test` phase and can fail the build on new files: license header checks (`apache-rat-plugin`, `license-maven-plugin`), `checkstyle`, `spotless`, `enforcer`. Make your files conform to them.
- Whether JaCoCo and PIT (`pitest-maven`) are configured, and PIT `targetClasses` / `targetTests` – test classes must live in a package matched by `targetTests`.

List all classes in `src/main/java`. Skip only interfaces without default methods, `package-info.java` and classes with only constants and a private constructor.

## 2. Analyse each class before writing tests

For each class read the **whole source** and write down:
- Public/protected/package-private methods and constructors (tests are in the same package, so package-private members are testable). Private methods are tested through the callers – find which public call and which option values reach each private branch.
- Every decision point: `if`, `else`, `switch` cases, ternaries, loops (0, 1, many iterations), `try/catch`, early returns, thrown exceptions.
- **Compound conditions** (`a || b || c`, `a && b`): each operand is its own branch. Plan one input per operand where that operand alone decides the result.
- Every comparison boundary (`<`, `<=`, `>`, `>=`, `==`): the exact value where the outcome changes.
- Return values, state changes and side effects (fields, written output, closed resources, released locks).
- Configuration combinations: for classes with many options (builders, formats, flags), list which options each branch reads, and plan inputs combining them (e.g. multi-character delimiter + escape character + quote mode).

## 3. Write the tests

One test class per production class: `<ClassName>Test` in the **same package**, under `src/test/java`, starting with the copied header.

For every method:
1. **Happy path** – assert the exact return value with `assertEquals` (never only `assertNotNull` / `assertTrue(x != null)`).
2. **Each branch both ways** – one test that makes each condition true and one that makes it false; for compound conditions one test per operand.
3. **Boundaries** – for every comparison test the value *at* the boundary and one on each side (kills `<` ↔ `<=` mutants). Prioritise boundaries in loops and index arithmetic (`i + 1 < length`, `len - 1`).
4. **Exceptions** – `assertThrows(SpecificException.class, ...)`; also assert the message when it is built from inputs.
5. **Booleans** – assert both `true` and `false` outcomes explicitly.
6. **Void methods / setters** – assert the observable effect (getter value, produced output, state, call on a mock).
7. **Collections / strings** – assert full content and size, not just non-emptiness. For writers/printers assert the **complete** produced string.
8. **equals/hashCode/toString** – equal, unequal for **each field separately**, null, other type, same instance; equal objects have equal hash codes; `toString` contains key field values.
9. **Builders / fluent APIs** – each setter changes the built object; assert the getter afterwards; a copy/builder-from-existing keeps every field.
10. **Enums / constants** – iterate all values where behaviour differs per value.
11. **Resource cleanup** – when code closes a resource on a failure path (`close`, `closeQuietly`, try/finally), pass a `Reader`/`Writer`/stream subclass that throws on use and records `close()`; assert it was closed.
12. **Locks / synchronisation** – when a method acquires a lock, after the call use the same object from **another thread** inside `assertTimeoutPreemptively(Duration.ofSeconds(2), ...)`; a missing `unlock` then fails the test.
13. **Returned objects** – if a method returns an object it received or mutated, assert identity (`assertSame`) or full state of the returned value.

Prefer `@ParameterizedTest` with `@CsvSource` / `@ValueSource` / `@MethodSource` for many input/output pairs (JUnit 5 only).

## 4. Rules

- Tests must **pass** against the current code. If the code's behaviour differs from what you expected, assert the **actual** behaviour (the code is the specification). Never modify production code.
- If the code looks buggy, still assert its current behaviour and mark it with `// NOTE: looks like a bug, asserting current behaviour`.
- No randomness, no `Thread.sleep`, no network, no dependency on the current time, locale, default charset or test order. Use `StringReader`/`StringWriter`/in-memory streams and `@TempDir` for files.
- Do not rely on existing test resource files; create inputs inline.
- Each test fast (< 1 s). Avoid huge loops – PIT runs the suite once per mutant.
- No disabled tests, no empty tests, no catching exceptions to hide failures.
- Do not assert exact `hashCode` values (may include identity hashes of enums/objects); assert equality/inequality relations instead.

### Hard-to-reach branches, dead code and equivalent mutants

Before giving up on a branch, try: a `Reader`/`Writer`/stream that throws on `read`/`write`/`close`; `null` / empty / whitespace inputs; empty and single-element collections; package-private constructors; every enum constant and every option combination the branch reads.
If a branch still cannot be reached through any public or package-private API (defensive `null` check after a call that never returns `null`, `default:` of a `switch` covering all enum values), treat it as **dead code** and move on.
If no input can distinguish a surviving mutant from the original (e.g. `pos > start` → `pos >= start` before appending an empty range; a removed `Arrays.fill` on a buffer that is always overwritten), treat it as an **equivalent mutant** and move on.

## 5. Compile, run, fix

Use skip flags only while iterating, e.g. `-Dcheckstyle.skip -Dspotbugs.skip -Dpmd.skip -Drat.skip -Danimal.sniffer.skip -Djapicmp.skip`.
1. `mvn -q test-compile` – fix compile errors.
2. `mvn test` (with skip flags) – fix every failing test by asserting actual behaviour. A single failing test makes PIT abort, so the suite must be fully green.
3. **Final check:** `mvn test` **without any skip flag**. If it fails because of your test files (license header, style, formatting), fix the test files and rerun until `BUILD SUCCESS`.

## 6. Measure exactly and close gaps

**Branch coverage (JaCoCo).** If the pom configures JaCoCo: `mvn test jacoco:report <skip flags>`; otherwise `mvn org.jacoco:jacoco-maven-plugin:0.8.12:prepare-agent test org.jacoco:jacoco-maven-plugin:0.8.12:report <skip flags>`. Then compute the number from `target/site/jacoco/jacoco.csv`:
```
awk -F, 'NR>1{m+=$6;c+=$7} END{printf "branches %d/%d = %.2f%%\n", c, m+c, 100*c/(m+c)}' target/site/jacoco/jacoco.csv
```
(columns: 6 = `BRANCH_MISSED`, 7 = `BRANCH_COVERED`). Per-class gaps: `awk -F, 'NR>1 && $6>0{print $6, $3}' target/site/jacoco/jacoco.csv | sort -rn`.
Exact missed lines: in `target/site/jacoco/jacoco.xml`, `<line nr=".." mb="N" ...>` with `mb > 0` are lines with missed branches.

**Mutation score (PIT)**, only if `pitest-maven` is configured in the pom: `mvn test -Djacoco.skip=true <skip flags> org.pitest:pitest-maven:mutationCoverage -DoutputFormats=XML,HTML` (it can take minutes – use a long timeout). Then:
```
f=$(find target/pit-reports -name mutations.xml | sort | tail -1)
k=$(grep -c "status='KILLED'\|status='TIMED_OUT'\|status='MEMORY_ERROR'" "$f"); t=$(grep -c "<mutation " "$f"); echo "mutation $k/$t"
grep -E "status='(SURVIVED|NO_COVERAGE)'" "$f" | sed -E "s/.*<sourceFile>([^<]*)<.*<lineNumber>([0-9]+)<.*<description>([^<]*)<.*/\1:\2 \3/" | sort | uniq
```

**Improvement loop** (repeat at most 3 times, stop earlier when a round adds nothing):
1. Take the classes with the most missed branches first, then the most surviving mutants.
2. For each missed line / surviving mutant read the source line and decide: reachable → add a test that reaches it and asserts a value that differs under the mutation; dead code / equivalent → skip.
3. Rerun section 5 step 2, then remeasure. Report the **measured** numbers before and after each round.

Done when: the unmodified `mvn test` succeeds, every non-trivial class has a test class, the last measured numbers are reported from the report files, and remaining gaps are dead code or equivalent mutants.
