# store/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-ember-forge](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [emberforge](../AGENTS.md) / **store**

> Path: `dragon-rider-store-ember-forge/src/test/java/org/dragonrider/emberforge/store/` · Module: [`dragon-rider-store-ember-forge`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.emberforge.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the Apache Ignite (via JCache) backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.

## Files

| File | Kind | Description |
|---|---|---|
| `PropertyStoreEmberForgeTest.java` | class | Test to work with PhoenixNest as a store. (extends `PropertyStoreTestSupport`) |
| `RelicVaultEmberForgeTest.java` | class | Test to work with PhoenixNest as a store. (extends `RelicVaultTestSupport`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-store-ember-forge test -Dtest=<ClassName>` from the repo root.
- Classes extending `*TestSupport` inherit their test methods from `dragon-rider-test`; to change a test case edit the support class there, not here.
