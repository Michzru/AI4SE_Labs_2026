# dragonrider/ — AGENTS.md

[root](../../../../../../AGENTS.md) / [dragon-rider-store-knot-weaver](../../../../../AGENTS.md) / [src](../../../../AGENTS.md) / [test](../../../AGENTS.md) / [java](../../AGENTS.md) / [org](../AGENTS.md) / **dragonrider**

> Path: `dragon-rider-store-knot-weaver/src/test/java/org/dragonrider/` · Module: [`dragon-rider-store-knot-weaver`](../../../../../AGENTS.md) · Package: `org.dragonrider`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Package `org.dragonrider` - common root package shared by every module (split package across jars). No classes at this level in this module.

## Subfolders

- [`knotweaver/`](knotweaver/AGENTS.md) — Tests for the Neo4j graph database backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.
