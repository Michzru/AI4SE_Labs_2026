# store/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-raven-roost](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **store**

> Path: `dragon-rider-store-raven-roost/src/main/java/org/dragonrider/store/` · Module: [`dragon-rider-store-raven-roost`](../../../../../../AGENTS.md) · Package: `org.dragonrider.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend implementations of the DragonRider SPIs for Ehcache 2 (with optional Terracotta clustering): `EventRepositoryRavenRoost`, `PropertyStoreRavenRoost`, `RelicVaultRavenRoost`.

## Files

| File | Kind | Description |
|---|---|---|
| `EventRepositoryRavenRoost.java` | class | Provides implementation of `EventRepository` working with RAVENROOST storage. (extends `AbstractEventRepository`) |
| `PropertyStoreRavenRoost.java` | class | Store `Property` into RavenRoost. (extends `AbstractPropertyStore`) |
| `RelicVaultRavenRoost.java` | class | `RelicVault` to persist data into (extends `AbstractRelicVault`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
