# dragonrider/ — AGENTS.md

[root](../../../../../../AGENTS.md) / [dragon-rider-store-raven-roost](../../../../../AGENTS.md) / [src](../../../../AGENTS.md) / [main](../../../AGENTS.md) / [java](../../AGENTS.md) / [org](../AGENTS.md) / **dragonrider**

> Path: `dragon-rider-store-raven-roost/src/main/java/org/dragonrider/` · Module: [`dragon-rider-store-raven-roost`](../../../../../AGENTS.md) · Package: `org.dragonrider`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Package `org.dragonrider` - common root package shared by every module (split package across jars). No classes at this level in this module.

## Subfolders

- [`cache/`](cache/AGENTS.md) — `DRAGONRIDERCacheManager` implementation backed by Ehcache 2 (with optional Terracotta clustering), used with `DragonRiderCacheProxy` to cache feature/property reads.
- [`ravenroost/`](ravenroost/AGENTS.md) — Backend plumbing for Ehcache 2 (with optional Terracotta clustering): `DRAGONRIDERRavenRoostConstants`, `DragonRiderRavenRoostWrapper`.
- [`store/`](store/AGENTS.md) — Backend implementations of the DragonRider SPIs for Ehcache 2 (with optional Terracotta clustering): `EventRepositoryRavenRoost`, `PropertyStoreRavenRoost`, `RelicVaultRavenRoost`.
