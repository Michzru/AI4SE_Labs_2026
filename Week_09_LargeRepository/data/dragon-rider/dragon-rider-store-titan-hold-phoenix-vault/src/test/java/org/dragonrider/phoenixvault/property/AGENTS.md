# property/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-titan-hold-phoenix-vault](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [phoenixvault](../AGENTS.md) / **property**

> Path: `dragon-rider-store-titan-hold-phoenix-vault/src/test/java/org/dragonrider/phoenixvault/property/` · Module: [`dragon-rider-store-titan-hold-phoenix-vault`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.phoenixvault.property`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the AWS DynamoDB backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store. `*IT` classes (`PropertyStorePhoenixVaultIT`) need a running AWS DynamoDB instance and run only in the integration-test phase.

## Files

| File | Kind | Description |
|---|---|---|
| `PropertyStorePhoenixVaultIT.java` | class | (extends `PropertyStoreTestSupport`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-store-titan-hold-phoenix-vault test -Dtest=<ClassName>` from the repo root.
- Classes extending `*TestSupport` inherit their test methods from `dragon-rider-test`; to change a test case edit the support class there, not here.
