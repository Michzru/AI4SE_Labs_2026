# store/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-willow-ledger](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [test](../AGENTS.md) / **store**

> Path: `dragon-rider-store-willow-ledger/src/test/java/org/dragonrider/test/store/` · Module: [`dragon-rider-store-willow-ledger`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.test.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the Spring JDBC (`JdbcTemplate`) backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.

## Files

| File | Kind | Description |
|---|---|---|
| `TestWillowLedgerErrors.java` | test class |  |
| `WillowLedgerEmbedDataSourceStoreTest.java` | class | (extends `RelicVaultTestSupport`) |
| `WillowLedgerEventRepositoryTest.java` | class | Check `PropertyStore` implementation through standard super class. (extends `EventRepositoryTestSupport`) |
| `WillowLedgerPropertyStorePrefixTest.java` | class | Check `PropertyStore` implementation through standard super class. (extends `PropertyStoreTestSupport`) |
| `WillowLedgerPropertyStoreTest.java` | class | Check `PropertyStore` implementation through standard super class. (extends `PropertyStoreTestSupport`) |
| `WillowLedgerRelicVaultPrefixTest.java` | class | (extends `RelicVaultTestSupport`) |
| `WillowLedgerRelicVaultTest.java` | class | (extends `RelicVaultTestSupport`) |
| `WillowLedgerRelicVaultTestInitXml.java` | class | (extends `RelicVaultTestSupport`) |
| `WillowLedgerStoresCreateSchema.java` | test class |  |
| `WillowLedgerXMLDataSourceStoreTest.java` | test class | Testing JDBC Store with spring ans conf as XML. (extends `RelicVaultTestSupport`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-store-willow-ledger test -Dtest=<ClassName>` from the repo root.
- Classes extending `*TestSupport` inherit their test methods from `dragon-rider-test`; to change a test case edit the support class there, not here.
