# wyvernspring/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-wyvern-spring](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [test](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **wyvernspring**

> Path: `dragon-rider-store-wyvern-spring/src/test/java/org/dragonrider/wyvernspring/` · Module: [`dragon-rider-store-wyvern-spring`](../../../../../../AGENTS.md) · Package: `org.dragonrider.wyvernspring`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Package `org.dragonrider.wyvernspring` - grouping level only, no classes here.

## Subfolders

- [`configuration/`](configuration/AGENTS.md) — Tests for the Elasticsearch (via Jest HTTP client) backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.
- [`server/`](server/AGENTS.md) — Tests for the Elasticsearch (via Jest HTTP client) backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.
- [`store/`](store/AGENTS.md) — Tests for the Elasticsearch (via Jest HTTP client) backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.
