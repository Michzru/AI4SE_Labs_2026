# sorceresschronicle/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-sorceress-chronicle](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [test](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **sorceresschronicle**

> Path: `dragon-rider-store-sorceress-chronicle/src/test/java/org/dragonrider/sorceresschronicle/` · Module: [`dragon-rider-store-sorceress-chronicle`](../../../../../../AGENTS.md) · Package: `org.dragonrider.sorceresschronicle`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the Apache Cassandra backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.

## Files

| File | Kind | Description |
|---|---|---|
| `EventRepositorySorceressChronicleTest.java` | test class | (extends `EventRepositoryTestSupport`) |
| `PropertyStoreSorceressChronicleTest.java` | test class | (extends `PropertyStoreTestSupport`) |
| `RelicVaultSorceressChronicleTest.java` | test class | (extends `RelicVaultTestSupport`) |
| `SorceressChronicleTest.java` | test class |  |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-store-sorceress-chronicle test -Dtest=<ClassName>` from the repo root.
- Classes extending `*TestSupport` inherit their test methods from `dragon-rider-test`; to change a test case edit the support class there, not here.
