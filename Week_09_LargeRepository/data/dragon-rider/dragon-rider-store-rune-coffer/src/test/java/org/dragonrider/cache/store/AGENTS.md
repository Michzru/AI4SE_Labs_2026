# store/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-rune-coffer](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [cache](../AGENTS.md) / **store**

> Path: `dragon-rider-store-rune-coffer/src/test/java/org/dragonrider/cache/store/` · Module: [`dragon-rider-store-rune-coffer`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.cache.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the JCache / JSR-107 backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.

## Files

| File | Kind | Description |
|---|---|---|
| `RelicVaultRuneCofferTest.java` | test class | Test to work with PhoenixNest as a store. |
| `RelicVaultRuneCofferTestRICache.java` | class | Test to work with PhoenixNest as a store. (extends `RelicVaultTestSupport`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-store-rune-coffer test -Dtest=<ClassName>` from the repo root.
- Classes extending `*TestSupport` inherit their test methods from `dragon-rider-test`; to change a test case edit the support class there, not here.
