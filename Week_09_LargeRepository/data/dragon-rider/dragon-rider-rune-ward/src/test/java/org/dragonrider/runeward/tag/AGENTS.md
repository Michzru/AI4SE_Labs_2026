# tag/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-rune-ward](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [runeward](../AGENTS.md) / **tag**

> Path: `dragon-rider-rune-ward/src/test/java/org/dragonrider/runeward/tag/` · Module: [`dragon-rider-rune-ward`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.runeward.tag`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the autowire bean post-processor.

## Files

| File | Kind | Description |
|---|---|---|
| `DRAGONRIDERBeanPostProcessorTest.java` | test class |  |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-rune-ward test -Dtest=<ClassName>` from the repo root.
