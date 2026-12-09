# test/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-shaman-scroll-v3](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [test](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **test**

> Path: `dragon-rider-store-shaman-scroll-v3/src/test/java/org/dragonrider/test/` · Module: [`dragon-rider-store-shaman-scroll-v3`](../../../../../../AGENTS.md) · Package: `org.dragonrider.test`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Package `org.dragonrider.test` - grouping level only, no classes here.

## Subfolders

- [`store/`](store/AGENTS.md) — Tests for the MongoDB (Java driver 3.x) backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.
