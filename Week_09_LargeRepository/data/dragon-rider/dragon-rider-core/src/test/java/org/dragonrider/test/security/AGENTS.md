# security/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [test](../AGENTS.md) / **security**

> Path: `dragon-rider-core/src/test/java/org/dragonrider/test/security/` · Module: [`dragon-rider-core`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.test.security`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for role-based feature access via `AuthorizationsManager`.

## Files

| File | Kind | Description |
|---|---|---|
| `AuthorizationManagementTest.java` | test class | Class to test component `AuthorizationsManager` (extends `AbstractDragonRiderTest`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-core test -Dtest=<ClassName>` from the repo root.
