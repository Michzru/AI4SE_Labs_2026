# store/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-titan-vault](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [titanvault](../AGENTS.md) / **store**

> Path: `dragon-rider-store-titan-vault/src/main/java/org/dragonrider/titanvault/store/` · Module: [`dragon-rider-store-titan-vault`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.titanvault.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend implementations of the DragonRider SPIs for Couchbase: `EventRepositoryTitanVault`, `PropertyStoreTitanVault`, `RelicVaultTitanVault`.

## Files

| File | Kind | Description |
|---|---|---|
| `EventRepositoryTitanVault.java` | class | Query on View and not more in Bucket as advanced queries. |
| `PropertyStoreTitanVault.java` | class | (extends `AbstractPropertyStore`) |
| `RelicVaultTitanVault.java` | class | Implementation of RelicVault into TitanVault. (extends `AbstractRelicVault`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
