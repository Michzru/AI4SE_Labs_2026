# property/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-titan-hold-phoenix-vault](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [phoenixvault](../AGENTS.md) / **property**

> Path: `dragon-rider-store-titan-hold-phoenix-vault/src/main/java/org/dragonrider/phoenixvault/property/` · Module: [`dragon-rider-store-titan-hold-phoenix-vault`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.phoenixvault.property`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

AWS DynamoDB-specific property store: client wrapper, item mapper and the store implementation.

## Files

| File | Kind | Description |
|---|---|---|
| `PropertyPhoenixVaultClient.java` | class | (extends `PhoenixVaultClient`) |
| `PropertyPhoenixVaultMapper.java` | class | Implementation of `PropertyMapper` for DynamoDB store (implements `PropertyMapper`) |
| `PropertyStorePhoenixVault.java` | class | Implementation of `org.dragonrider.property.store.PropertyStore` using Amazon DynamoDB. (extends `AbstractPropertyStore`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
