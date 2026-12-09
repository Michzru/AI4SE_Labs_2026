# audit/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [test](../AGENTS.md) / **audit**

> Path: `dragon-rider-core/src/test/java/org/dragonrider/test/audit/` · Module: [`dragon-rider-core`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.test.audit`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for event publishing, in-memory and JDBC event repositories and the audit proxies.

## Files

| File | Kind | Description |
|---|---|---|
| `AbstractEventRepositoryTest.java` | test abstract class | Superclass to test `EventRepository`. |
| `AuditBeanTest.java` | test class | Use bean Accessors to raise test coverage. |
| `EventWorkerTest.java` | test class |  |
| `InMemoryEventRepositoryTest.java` | class | Test for publisher and InMemory Event repository. (extends `AbstractEventRepositoryTest`) |
| `PropertyStoreAuditProxyTest.java` | test class | (extends `AbstractPropertyStoreJunitTest`) |
| `RelicVaultAuditProxyTest.java` | test class | (extends `CoreRelicVaultTestSupport`) |
| `SettlementLedgerSchemaTest.java` | test class | Check DB and create Schema. |
| `SettlementLedgerTest.java` | class | Unit testing of JDBC implementation of `EventRepository`. (extends `AbstractEventRepositoryTest`) |
| `SettlementLedgerWithSchema.java` | test class |  |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-core test -Dtest=<ClassName>` from the repo root.
- Classes extending `*TestSupport` inherit their test methods from `dragon-rider-test`; to change a test case edit the support class there, not here.
