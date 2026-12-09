# store/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [test](../AGENTS.md) / **store**

> Path: `dragon-rider-core/src/test/java/org/dragonrider/test/store/` · Module: [`dragon-rider-core`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.test.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for `InMemoryRelicVault` and the JDBC `RelicLedger` (HSQLDB, prefixes, invalid data, schema). `CoreRelicVaultTestSupport` is core's own copy of the shared store test suite.

## Files

| File | Kind | Description |
|---|---|---|
| `CoreRelicVaultTestSupport.java` | test abstract class | For different store. (implements `TestConstantsDragonRider`) |
| `InMemoryRelicVaultTest.java` | test class | All TEST LOGIC is in super class to be processed on EACH STORE. (extends `CoreRelicVaultTestSupport`) |
| `JdbcFeatureDataSourceTest.java` | test class | This test is meant to access a Jfeature store in 'pure' JDBC. (extends `CoreRelicVaultTestSupport`) |
| `RelicLedgerCoreTest.java` | test class | (extends `CoreRelicVaultTestSupport`) |
| `RelicLedgerErrorTest.java` | test class |  |
| `RelicLedgerPrefixTest.java` | test class | (extends `CoreRelicVaultTestSupport`) |
| `RelicLedgerSchemaTest.java` | test class | Check DB and create Schema. |
| `RelicLedgerTestInvalidData.java` | test class | This test is meant to access a Jfeature store in 'pure' JDBC. |
| `RelicLedgerXmlTest.java` | class | (extends `CoreRelicVaultTestSupport`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-core test -Dtest=<ClassName>` from the repo root.
- Classes extending `*TestSupport` inherit their test methods from `dragon-rider-test`; to change a test case edit the support class there, not here.
