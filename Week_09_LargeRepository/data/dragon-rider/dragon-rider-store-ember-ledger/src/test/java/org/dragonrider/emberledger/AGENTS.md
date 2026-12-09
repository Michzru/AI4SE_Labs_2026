# emberledger/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-ember-ledger](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [test](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **emberledger**

> Path: `dragon-rider-store-ember-ledger/src/test/java/org/dragonrider/emberledger/` · Module: [`dragon-rider-store-ember-ledger`](../../../../../../AGENTS.md) · Package: `org.dragonrider.emberledger`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the Netflix Archaius dynamic configuration backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.

## Files

| File | Kind | Description |
|---|---|---|
| `PropertyStoreAsEmberLedgerInputTest.java` | test class | Initialization of Archiaus with DRAGONRIDER as a Source. |
| `PropertyStoreEmberLedgerCommonsConfTest.java` | test class | Initialized EmberLedger with a commons config (no dynamic config) (extends `PropertyStoreTestSupport`) |
| `PropertyStoreEmberLedgerPolledSourceTest.java` | test class | Test Archiaus property store (with DragonCharterSource) (extends `PropertyStoreTestSupport`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-store-ember-ledger test -Dtest=<ClassName>` from the repo root.
- Classes extending `*TestSupport` inherit their test methods from `dragon-rider-test`; to change a test case edit the support class there, not here.
