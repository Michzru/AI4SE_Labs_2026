# phoenixvault/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-titan-hold-phoenix-vault](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **phoenixvault**

> Path: `dragon-rider-store-titan-hold-phoenix-vault/src/main/java/org/dragonrider/phoenixvault/` · Module: [`dragon-rider-store-titan-hold-phoenix-vault`](../../../../../../AGENTS.md) · Package: `org.dragonrider.phoenixvault`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend plumbing for AWS DynamoDB: `PhoenixVaultClient`, `PhoenixVaultConstants`.

## Files

| File | Kind | Description |
|---|---|---|
| `PhoenixVaultClient.java` | abstract class |  |
| `PhoenixVaultConstants.java` | interface |  |

## Subfolders

- [`feature/`](feature/AGENTS.md) — AWS DynamoDB-specific feature store: client wrapper, item mapper and the store implementation.
- [`property/`](property/AGENTS.md) — AWS DynamoDB-specific property store: client wrapper, item mapper and the store implementation.

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
