# client/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-citadel-watch](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [citadelwatch](../AGENTS.md) / **client**

> Path: `dragon-rider-citadel-watch/src/test/java/org/dragonrider/citadelwatch/client/` · Module: [`dragon-rider-citadel-watch`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.citadelwatch.client`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the JMX client helpers.

## Files

| File | Kind | Description |
|---|---|---|
| `EventRepositoryCitadelWatchClientTest.java` | test class |  |
| `PropertyStoreCitadelWatchClientTest.java` | test class |  |
| `RelicVaultCitadelWatchClientTest.java` | test class |  |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-citadel-watch test -Dtest=<ClassName>` from the repo root.
