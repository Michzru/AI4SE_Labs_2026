# dragonhoard/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-dragon-hoard](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [test](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **dragonhoard**

> Path: `dragon-rider-store-dragon-hoard/src/test/java/org/dragonrider/dragonhoard/` · Module: [`dragon-rider-store-dragon-hoard`](../../../../../../AGENTS.md) · Package: `org.dragonrider.dragonhoard`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Package `org.dragonrider.dragonhoard` - grouping level only, no classes here.

## Subfolders

- [`store/`](store/AGENTS.md) — Tests for the CouchDB backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.
