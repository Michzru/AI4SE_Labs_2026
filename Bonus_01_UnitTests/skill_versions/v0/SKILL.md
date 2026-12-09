---
name: java-unit-test-generator
description: Generate a JUnit unit test suite for the Java classes of a Maven project that maximizes branch coverage (JaCoCo) and mutation score (PIT). Use when asked to write, generate or improve unit tests for Java source code.
---

# Java unit test generator

Goal: a **green, deterministic** test suite with maximal **branch coverage + mutation score**.
Every branch must be executed, and every executed line must have its result **checked by an exact assertion** – coverage without assertions does not kill mutants.

## 1. Discover the project (do not skip)

Read `pom.xml` (and its parent if relevant) and note:
- Test framework and version: JUnit 5 (`junit-jupiter`) or JUnit 4 (`junit`). Use only what is on the test classpath.
- Mocking library (e.g. `mockito-core`) – use only if declared.
- Java language level (`maven.compiler.source` / `release`). If it is 8, do **not** use `var`, text blocks, records, `List.of`, switch expressions or other newer APIs.
- PIT `targetClasses` / `targetTests` – test classes must live in a package matched by `targetTests`.

List all classes in `src/main/java`. Skip only interfaces without default methods and `package-info.java`.

## 2. Analyse each class before writing tests

For each class read the **whole source** and write down (in your head or a scratch note):
- Public/protected/package-private methods and constructors (tests are in the same package, so package-private members are testable).
- Every decision point: `if`, `else`, `switch` cases, ternaries, `&&`/`||` operands, loops (0, 1, many iterations), `try/catch`, early returns, thrown exceptions.
- Every comparison boundary (`<`, `<=`, `>`, `>=`, `==`): the exact value where the outcome changes.
- Return values, state changes and side effects (fields, written output, closed resources).

## 3. Write the tests

One test class per production class: `<ClassName>Test` in the **same package**, under `src/test/java`.

For every method:
1. **Happy path** – assert the exact return value with `assertEquals` (never only `assertNotNull` / `assertTrue(x != null)`).
2. **Each branch both ways** – one test that makes each condition true and one that makes it false.
3. **Boundaries** – for every comparison test the value *at* the boundary and one on each side (kills `<` ↔ `<=` mutants).
4. **Exceptions** – `assertThrows(SpecificException.class, ...)`; also assert the message when it is built from inputs.
5. **Booleans** – assert both `true` and `false` outcomes explicitly.
6. **Void methods / setters** – assert the observable effect (getter value, produced output, state, call on a mock).
7. **Collections / strings** – assert full content and size, not just non-emptiness.
8. **equals/hashCode/toString** – equal, unequal (each field differing), null, other type; `toString` contains key field values.
9. **Builders / fluent APIs** – each setter changes the built object; assert the getter afterwards.
10. **Enums / constants** – iterate all values where behaviour differs per value.

Prefer `@ParameterizedTest` with `@CsvSource` / `@ValueSource` / `@MethodSource` for many input/output pairs (JUnit 5 only).

## 4. Rules

- Tests must **pass** against the current code. If the code's behaviour differs from what you expected, assert the **actual** behaviour (the code is the specification). Never modify production code.
- No randomness, no `Thread.sleep`, no network, no dependency on the current time, locale or test order. Use `StringReader`/`StringWriter`/in-memory streams and `@TempDir` for files.
- Do not rely on existing test resource files; create inputs inline.
- Each test fast (< 1 s). Avoid huge loops – PIT runs the suite once per mutant.
- No disabled tests, no empty tests, no catching exceptions to hide failures.
- If the code looks buggy, still assert its current behaviour and mark it with a comment `// NOTE: looks like a bug, asserting current behaviour`. Do not fix it.

## 4a. Hard-to-reach branches, dead code and equivalent mutants

Not every branch or mutant can be reached. Before giving up, try:
- `catch (IOException ...)` / error paths: pass a `Reader`/`Writer`/`InputStream` subclass (or a mock) that throws on `read`/`write`/`close`.
- `null` / empty / whitespace inputs, empty collections, single-element collections.
- Package-private constructors and methods (tests are in the same package).
- Every enum constant and every option/flag combination that a branch reads.

If a branch still cannot be reached through any public or package-private API (e.g. a defensive `null` check after a call that never returns `null`, a `default:` of a `switch` covering all enum values), treat it as **dead code** and move on.
If no input can distinguish a surviving mutant from the original (e.g. `x < 0` → `x <= 0` in `abs`, where `-0 == 0`), treat it as an **equivalent mutant** and move on.
Never modify production code and never use reflection to force a branch.

## 5. Compile, run, fix

1. `mvn -q test-compile` – fix compile errors.
2. `mvn test` – fix or correct every failing test (assert actual behaviour). A single failing test makes PIT abort, so the suite must be fully green.

## 6. Close coverage gaps

1. Run `mvn test jacoco:report` and open `target/site/jacoco/jacoco.csv` (columns `BRANCH_MISSED`, `BRANCH_COVERED`) – find classes with missed branches.
2. Open `target/site/jacoco/<package>/<Class>.java.html` – lines marked red/yellow show missed branches. Add tests for them.
3. If time allows, run PIT (`mvn org.pitest:pitest-maven:mutationCoverage`) and open `target/pit-reports/**/index.html`; for each **SURVIVED** mutant add an assertion that distinguishes the mutated behaviour. Repeat once or twice.

Done when: all tests pass, every class has a test class, and no cheap uncovered branches remain.
