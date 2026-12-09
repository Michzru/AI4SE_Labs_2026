# strategy/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [test](../AGENTS.md) / **strategy**

> Path: `dragon-rider-core/src/test/java/org/dragonrider/test/strategy/` · Module: [`dragon-rider-core`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.test.strategy`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for each built-in strategy, each driven by a `test-*Strategy*.xml` file in `src/test/resources`.

## Files

| File | Kind | Description |
|---|---|---|
| `ClientFilterStrategyTest.java` | test class | Test for `ClientFilterStrategy` pass if client is int the whitelist. (extends `AbstractDragonRiderTest`) |
| `OfficeHourStrategyTest.java` | test class | Test different behavior or office hour (extends `AbstractDragonRiderTest`) |
| `PonderationStrategyTest.java` | test class | Unit Testing (extends `AbstractDragonRiderTest`) |
| `ReleaseDateFlipStrategyTest.java` | test class | Testing class for `ReleaseDateFlipStrategy` class. (extends `AbstractDragonRiderTest`) |
| `ServerFilterStrategyTest.java` | test class | (extends `AbstractDragonRiderTest`) |

## Subfolders

- [`el/`](el/AGENTS.md) — Tests for the expression parser and `ExpressionFlipStrategy`.

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-core test -Dtest=<ClassName>` from the repo root.
