# commonsconf/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-guild-charter](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [test](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **commonsconf**

> Path: `dragon-rider-store-guild-charter/src/test/java/org/dragonrider/commonsconf/` · Module: [`dragon-rider-store-guild-charter`](../../../../../../AGENTS.md) · Package: `org.dragonrider.commonsconf`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the Apache Commons Configuration backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.

## Files

| File | Kind | Description |
|---|---|---|
| `DragonCharterTest.java` | test class | Test implementatiton of `Configuration` relying on DRAGONRIDER `PropertyStore`. |
| `GuildCharterWithPropertyStoreTest.java` | test class | DragonCharter could be used to inject properties into commons config. |
| `PropertyStoreGuildCharterTest.java` | test class | Initialize store for commons config. (extends `PropertyStoreTestSupport`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-store-guild-charter test -Dtest=<ClassName>` from the repo root.
- Classes extending `*TestSupport` inherit their test methods from `dragon-rider-test`; to change a test case edit the support class there, not here.
