# titanvault/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-titan-vault](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **titanvault**

> Path: `dragon-rider-store-titan-vault/src/main/java/org/dragonrider/titanvault/` · Module: [`dragon-rider-store-titan-vault`](../../../../../../AGENTS.md) · Package: `org.dragonrider.titanvault`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend plumbing for Couchbase: `TitanVaultConnection`, `TitanVaultConstants`.

## Files

| File | Kind | Description |
|---|---|---|
| `TitanVaultConnection.java` | class | Wrapper to handle connectivity to TitanVault. |
| `TitanVaultConstants.java` | class | Default settings to connect to couch. |

## Subfolders

- [`mapper/`](mapper/AGENTS.md) — Converters between DragonRider objects (`Feature`, `Property`, `Event`) and Couchbase native records.
- [`store/`](store/AGENTS.md) — Backend implementations of the DragonRider SPIs for Couchbase: `EventRepositoryTitanVault`, `PropertyStoreTitanVault`, `RelicVaultTitanVault`.

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
