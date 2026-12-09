# store/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-council-seal](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [cache](../AGENTS.md) / **store**

> Path: `dragon-rider-store-council-seal/src/test/java/org/dragonrider/cache/store/` · Module: [`dragon-rider-store-council-seal`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.cache.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the Consul key/value store backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.

## Files

| File | Kind | Description |
|---|---|---|
| `PropertyStoreCouncilSealEmbeddedTest.java` | class | Test to work with PhoenixNest as a store. (extends `PropertyStoreTestSupport`) |
| `RelicVaultCouncilSealEmbeddedTest.java` | class | Test to work with Consul as a store. (extends `RelicVaultTestSupport`) |

## Subfolders

- [`it/`](it/AGENTS.md) — Tests for the Consul key/value store backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-store-council-seal test -Dtest=<ClassName>` from the repo root.
- Classes extending `*TestSupport` inherit their test methods from `dragon-rider-test`; to change a test case edit the support class there, not here.
