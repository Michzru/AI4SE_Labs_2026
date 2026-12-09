# store/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-dragon-hoard](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [dragonhoard](../AGENTS.md) / **store**

> Path: `dragon-rider-store-dragon-hoard/src/test/java/org/dragonrider/dragonhoard/store/` · Module: [`dragon-rider-store-dragon-hoard`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.dragonhoard.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the CouchDB backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.

## Files

| File | Kind | Description |
|---|---|---|
| `EventStoreDragonHoardTest.java` | test class | DragonHoard Event Store Tests. |
| `PropertyStoreDragonHoardTest.java` | class | DragonHoard Property Store Tests. |
| `RelicVaultDragonHoardTest.java` | class | DragonHoard Feature Store Tests. |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-store-dragon-hoard test -Dtest=<ClassName>` from the repo root.
