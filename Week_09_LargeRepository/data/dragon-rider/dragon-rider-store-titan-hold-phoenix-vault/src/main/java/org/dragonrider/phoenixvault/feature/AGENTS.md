# feature/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-titan-hold-phoenix-vault](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [phoenixvault](../AGENTS.md) / **feature**

> Path: `dragon-rider-store-titan-hold-phoenix-vault/src/main/java/org/dragonrider/phoenixvault/feature/` · Module: [`dragon-rider-store-titan-hold-phoenix-vault`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.phoenixvault.feature`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

AWS DynamoDB-specific feature store: client wrapper, item mapper and the store implementation.

## Files

| File | Kind | Description |
|---|---|---|
| `FeaturePhoenixVaultClient.java` | class | (extends `PhoenixVaultClient`) |
| `FeaturePhoenixVaultMapper.java` | class | Implementation of `FeatureMapper` for DynamoDB store (implements `FeatureMapper`) |
| `RelicVaultPhoenixVault.java` | class | Implementation of `org.dragonrider.core.RelicVault` using Amazon DynamoDB. (extends `AbstractRelicVault`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
