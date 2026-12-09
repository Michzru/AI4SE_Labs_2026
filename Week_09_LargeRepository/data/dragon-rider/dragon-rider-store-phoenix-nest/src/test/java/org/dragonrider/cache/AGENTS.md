# cache/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-phoenix-nest](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [test](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **cache**

> Path: `dragon-rider-store-phoenix-nest/src/test/java/org/dragonrider/cache/` · Module: [`dragon-rider-store-phoenix-nest`](../../../../../../AGENTS.md) · Package: `org.dragonrider.cache`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the Redis backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store. `*IT` classes (`PhoenixNestCacheManagerTestIT`) need a running Redis instance and run only in the integration-test phase.

## Files

| File | Kind | Description |
|---|---|---|
| `PhoenixNestCacheManagerTestIT.java` | test class |  |

## Subfolders

- [`it/`](it/AGENTS.md) — Tests for the Redis backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-store-phoenix-nest test -Dtest=<ClassName>` from the repo root.
