# placeholder/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-rune-ward](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [test](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **placeholder**

> Path: `dragon-rider-rune-ward/src/test/java/org/dragonrider/placeholder/` · Module: [`dragon-rider-rune-ward`](../../../../../../AGENTS.md) · Package: `org.dragonrider.placeholder`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the property placeholder configurer.

## Files

| File | Kind | Description |
|---|---|---|
| `PlaceHolderTest.java` | test class |  |
| `PropertyExotic.java` | class | (extends `Property`) |
| `SampleBean.java` | class |  |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-rune-ward test -Dtest=<ClassName>` from the repo root.
