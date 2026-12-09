# el/ — AGENTS.md

[root](../../../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../../../AGENTS.md) / [src](../../../../../../../AGENTS.md) / [test](../../../../../../AGENTS.md) / [java](../../../../../AGENTS.md) / [org](../../../../AGENTS.md) / [dragonrider](../../../AGENTS.md) / [test](../../AGENTS.md) / [strategy](../AGENTS.md) / **el**

> Path: `dragon-rider-core/src/test/java/org/dragonrider/test/strategy/el/` · Module: [`dragon-rider-core`](../../../../../../../../AGENTS.md) · Package: `org.dragonrider.test.strategy.el`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the expression parser and `ExpressionFlipStrategy`.

## Files

| File | Kind | Description |
|---|---|---|
| `ExpressionFlipStategyTest.java` | test class | Tests for `ExpressionFlipStrategy` class. |
| `ExpressionParserTest.java` | test class | Unit Testing (extends `TestCase`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-core test -Dtest=<ClassName>` from the repo root.
