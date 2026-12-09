# mapper/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-titan-vault](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [titanvault](../AGENTS.md) / **mapper**

> Path: `dragon-rider-store-titan-vault/src/main/java/org/dragonrider/titanvault/mapper/` · Module: [`dragon-rider-store-titan-vault`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.titanvault.mapper`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Converters between DragonRider objects (`Feature`, `Property`, `Event`) and Couchbase native records.

## Files

| File | Kind | Description |
|---|---|---|
| `FeatureTitanVaultMapper.java` | class | CRUD operation with couch base API. (implements `FeatureMapper`) |
| `PropertyTitanVaultMapper.java` | class | CRUD operation with couch base API. (implements `PropertyMapper`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
