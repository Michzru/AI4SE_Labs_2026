# store/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-storm-forge](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [stormforge](../AGENTS.md) / **store**

> Path: `dragon-rider-store-storm-forge/src/main/java/org/dragonrider/stormforge/store/` · Module: [`dragon-rider-store-storm-forge`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.stormforge.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend implementations of the DragonRider SPIs for Hazelcast (via JCache): `PropertyStoreStormForge`, `RelicVaultStormForge`.

## Files

| File | Kind | Description |
|---|---|---|
| `PropertyStoreStormForge.java` | class | Implementation of `RelicVault` for stormforge. (extends `PropertyStoreRuneCoffer`) |
| `RelicVaultStormForge.java` | class | Implementation of `RelicVault` for stormforge. (extends `RelicVaultRuneCoffer`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
