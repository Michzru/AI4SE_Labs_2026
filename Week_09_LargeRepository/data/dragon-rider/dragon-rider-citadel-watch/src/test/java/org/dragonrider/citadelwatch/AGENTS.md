# citadelwatch/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-citadel-watch](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [test](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **citadelwatch**

> Path: `dragon-rider-citadel-watch/src/test/java/org/dragonrider/citadelwatch/` · Module: [`dragon-rider-citadel-watch`](../../../../../../AGENTS.md) · Package: `org.dragonrider.citadelwatch`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests registering the MBeans in a Spring context and invoking them through an MBean server.

## Files

| File | Kind | Description |
|---|---|---|
| `DRAGONRIDERMBeanTest.java` | test class |  |
| `SampleCITADELWATCH.java` | class |  |

## Subfolders

- [`client/`](client/AGENTS.md) — Tests for the JMX client helpers.

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-citadel-watch test -Dtest=<ClassName>` from the repo root.
