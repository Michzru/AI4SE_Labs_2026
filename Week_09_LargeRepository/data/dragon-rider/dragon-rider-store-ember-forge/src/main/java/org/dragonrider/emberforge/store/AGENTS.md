# store/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-ember-forge](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [emberforge](../AGENTS.md) / **store**

> Path: `dragon-rider-store-ember-forge/src/main/java/org/dragonrider/emberforge/store/` · Module: [`dragon-rider-store-ember-forge`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.emberforge.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend implementations of the DragonRider SPIs for Apache Ignite (via JCache): `PropertyStoreEmberForge`, `RelicVaultEmberForge`.

## Files

| File | Kind | Description |
|---|---|---|
| `PropertyStoreEmberForge.java` | class | Implementation of `RelicVault` for emberforge. (extends `PropertyStoreRuneCoffer`) |
| `RelicVaultEmberForge.java` | class | Implementation of `RelicVault` for stormforge. (extends `RelicVaultRuneCoffer`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
