# goblinvault/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-goblin-vault](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **goblinvault**

> Path: `dragon-rider-store-goblin-vault/src/main/java/org/dragonrider/goblinvault/` · Module: [`dragon-rider-store-goblin-vault`](../../../../../../AGENTS.md) · Package: `org.dragonrider.goblinvault`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend plumbing for Apache HBase: `GoblinVaultConnection`, `GoblinVaultConstants`.

## Files

| File | Kind | Description |
|---|---|---|
| `GoblinVaultConnection.java` | class | Connection to SorceressChronicle. |
| `GoblinVaultConstants.java` | class | Constants to work with GOBLINVAULT DB. |

## Subfolders

- [`mapper/`](mapper/AGENTS.md) — Converters between DragonRider objects (`Feature`, `Property`, `Event`) and Apache HBase native records.
- [`store/`](store/AGENTS.md) — Backend implementations of the DragonRider SPIs for Apache HBase: `EventRepositoryGoblinVault`, `PropertyStoreGoblinVault`, `RelicVaultGoblinVault`.

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
