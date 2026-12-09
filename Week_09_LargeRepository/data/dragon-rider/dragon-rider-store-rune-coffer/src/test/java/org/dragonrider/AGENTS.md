# dragonrider/ — AGENTS.md

[root](../../../../../../AGENTS.md) / [dragon-rider-store-rune-coffer](../../../../../AGENTS.md) / [src](../../../../AGENTS.md) / [test](../../../AGENTS.md) / [java](../../AGENTS.md) / [org](../AGENTS.md) / **dragonrider**

> Path: `dragon-rider-store-rune-coffer/src/test/java/org/dragonrider/` · Module: [`dragon-rider-store-rune-coffer`](../../../../../AGENTS.md) · Package: `org.dragonrider`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Package `org.dragonrider` - common root package shared by every module (split package across jars). No classes at this level in this module.

## Subfolders

- [`cache/`](cache/AGENTS.md) — Tests for the JCache / JSR-107 backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.
- [`propertystore/`](propertystore/AGENTS.md) — Tests for the JCache / JSR-107 backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.
