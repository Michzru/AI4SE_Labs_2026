# goblinvault/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-goblin-vault](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [test](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **goblinvault**

> Path: `dragon-rider-store-goblin-vault/src/test/java/org/dragonrider/goblinvault/` · Module: [`dragon-rider-store-goblin-vault`](../../../../../../AGENTS.md) · Package: `org.dragonrider.goblinvault`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the Apache HBase backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.

## Files

| File | Kind | Description |
|---|---|---|
| `EventRepositoryGoblinVaultTest.java` | class | Unit testing of implementation of `EventRepository` for GOBLINVAULT Technology. (extends `EventRepositoryTestSupport`) |
| `PropertyStoreGoblinVaultTest.java` | test class | List of properties. (extends `PropertyStoreTestSupport`) |
| `RelicVaultGoblinVaultTest.java` | class | Unit test of `RelicVault` for GOBLINVAULT. (extends `RelicVaultTestSupport`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-store-goblin-vault test -Dtest=<ClassName>` from the repo root.
- Classes extending `*TestSupport` inherit their test methods from `dragon-rider-test`; to change a test case edit the support class there, not here.
