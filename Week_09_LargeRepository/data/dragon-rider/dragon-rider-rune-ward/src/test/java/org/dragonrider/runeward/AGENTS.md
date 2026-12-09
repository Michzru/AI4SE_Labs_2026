# runeward/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-rune-ward](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [test](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **runeward**

> Path: `dragon-rider-rune-ward/src/test/java/org/dragonrider/runeward/` · Module: [`dragon-rider-rune-ward`](../../../../../../AGENTS.md) · Package: `org.dragonrider.runeward`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for `FeatureAdvisor` (JDK proxies).

## Files

| File | Kind | Description |
|---|---|---|
| `FeatureAdvisorBisTest.java` | test class |  |
| `FeatureAdvisorTest.java` | test class |  |

## Subfolders

- [`cglib/`](cglib/AGENTS.md) — Tests for `@Flip` on class-based (CGLIB) proxies with an AspectJ-style config.
- [`tag/`](tag/AGENTS.md) — Tests for the autowire bean post-processor.
- [`test/`](test/AGENTS.md) — Fixture services used by the AOP tests: each sub-package has an interface with English/French (etc.) implementations switched by `@Flip`.

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-rune-ward test -Dtest=<ClassName>` from the repo root.
