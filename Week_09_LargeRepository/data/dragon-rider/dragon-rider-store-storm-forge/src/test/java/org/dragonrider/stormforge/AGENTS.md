# stormforge/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-storm-forge](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [test](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **stormforge**

> Path: `dragon-rider-store-storm-forge/src/test/java/org/dragonrider/stormforge/` · Module: [`dragon-rider-store-storm-forge`](../../../../../../AGENTS.md) · Package: `org.dragonrider.stormforge`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the Hazelcast (via JCache) backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.

## Files

| File | Kind | Description |
|---|---|---|
| `CacheManagerStormForgeTest.java` | class | Implementation of `CacheManager` for feautres and StormForge (extends `AbstractCacheManagerJUnitTest`) |

## Subfolders

- [`store/`](store/AGENTS.md) — Tests for the Hazelcast (via JCache) backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-store-storm-forge test -Dtest=<ClassName>` from the repo root.
