# test/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-titan-vault](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [titanvault](../AGENTS.md) / **test**

> Path: `dragon-rider-store-titan-vault/src/test/java/org/dragonrider/titanvault/test/` · Module: [`dragon-rider-store-titan-vault`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.titanvault.test`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the Couchbase backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.

## Files

| File | Kind | Description |
|---|---|---|
| `PropertyStoreTitanVaultTest.java` | class | (extends `PropertyStoreTestSupport`) |
| `RelicVaultTitanVaultTest.java` | class | TitanVault Tests. (extends `RelicVaultTestSupport`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-store-titan-vault test -Dtest=<ClassName>` from the repo root.
- Classes extending `*TestSupport` inherit their test methods from `dragon-rider-test`; to change a test case edit the support class there, not here.
