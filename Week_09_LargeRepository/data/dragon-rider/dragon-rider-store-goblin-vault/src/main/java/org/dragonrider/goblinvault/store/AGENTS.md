# store/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-goblin-vault](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [goblinvault](../AGENTS.md) / **store**

> Path: `dragon-rider-store-goblin-vault/src/main/java/org/dragonrider/goblinvault/store/` · Module: [`dragon-rider-store-goblin-vault`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.goblinvault.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend implementations of the DragonRider SPIs for Apache HBase: `EventRepositoryGoblinVault`, `PropertyStoreGoblinVault`, `RelicVaultGoblinVault`.

## Files

| File | Kind | Description |
|---|---|---|
| `EventRepositoryGoblinVault.java` | class | Implementation of audit GOBLINVAULT. (extends `AbstractEventRepository`) |
| `PropertyStoreGoblinVault.java` | class | Implements of `PropertyStore` for Store GoblinVault (extends `AbstractPropertyStore`) |
| `RelicVaultGoblinVault.java` | class | Implementation of `RelicVault` to work with GOBLINVAULT. (extends `AbstractRelicVault`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
