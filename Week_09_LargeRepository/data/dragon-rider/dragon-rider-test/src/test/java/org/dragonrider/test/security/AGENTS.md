# security/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-test](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [test](../AGENTS.md) / **security**

> Path: `dragon-rider-test/src/test/java/org/dragonrider/test/security/` · Module: [`dragon-rider-test`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.test.security`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Self-tests for the assertion helpers and `DefaultAuthorisationManager`.

## Files

| File | Kind | Description |
|---|---|---|
| `AssertTest.java` | test class |  |
| `DefaultAuthorisationTest.java` | test class |  |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-test test -Dtest=<ClassName>` from the repo root.
