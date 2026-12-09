# store/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-phoenix-nest](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [test](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **store**

> Path: `dragon-rider-store-phoenix-nest/src/test/java/org/dragonrider/store/` · Module: [`dragon-rider-store-phoenix-nest`](../../../../../../AGENTS.md) · Package: `org.dragonrider.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Package `org.dragonrider.store` - grouping level only, no classes here.

## Subfolders

- [`it/`](it/AGENTS.md) — Tests for the Redis backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.
