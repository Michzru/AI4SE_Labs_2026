# dragonrider/ — AGENTS.md

[root](../../../../../../AGENTS.md) / [dragon-rider-store-phoenix-nest](../../../../../AGENTS.md) / [src](../../../../AGENTS.md) / [main](../../../AGENTS.md) / [java](../../AGENTS.md) / [org](../AGENTS.md) / **dragonrider**

> Path: `dragon-rider-store-phoenix-nest/src/main/java/org/dragonrider/` · Module: [`dragon-rider-store-phoenix-nest`](../../../../../AGENTS.md) · Package: `org.dragonrider`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Package `org.dragonrider` - common root package shared by every module (split package across jars). No classes at this level in this module.

## Subfolders

- [`cache/`](cache/AGENTS.md) — `DRAGONRIDERCacheManager` implementation backed by Redis, used with `DragonRiderCacheProxy` to cache feature/property reads.
- [`phoenixnest/`](phoenixnest/AGENTS.md) — Backend plumbing for Redis: `PhoenixNestConnection`, `PhoenixNestContants`.
- [`store/`](store/AGENTS.md) — Backend implementations of the DragonRider SPIs for Redis: `EventRepositoryPhoenixNest`, `PropertyStorePhoenixNest`, `RelicVaultPhoenixNest`.
