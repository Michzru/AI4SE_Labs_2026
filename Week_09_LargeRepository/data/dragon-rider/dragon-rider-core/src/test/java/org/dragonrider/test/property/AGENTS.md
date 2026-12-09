# property/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [test](../AGENTS.md) / **property**

> Path: `dragon-rider-core/src/test/java/org/dragonrider/test/property/` · Module: [`dragon-rider-core`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.test.property`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for property types, `PropertyFactory`, multi-valued properties, and in-memory / JDBC (`EstateLedger`) property stores incl. table-prefix and schema creation.

## Files

| File | Kind | Description |
|---|---|---|
| `AbstractPropertyStoreJunitTest.java` | test abstract class | SuperClass to test stores within core project |
| `CardinalPoint.java` | class | (extends `Property`) |
| `EstateLedgerErrorTest.java` | test class |  |
| `EstateLedgerPrefixTest.java` | class | Test for `EstateLedger`. (extends `AbstractPropertyStoreJunitTest`) |
| `EstateLedgerSchemaTest.java` | test class | Check DB and create Schema. |
| `EstateLedgerTest.java` | test class | Test for `EstateLedger`. (extends `AbstractPropertyStoreJunitTest`) |
| `InMemoryPropertiesStoreTest.java` | test class | Test for `InMemoryPropertyStore`. (extends `AbstractPropertyStoreJunitTest`) |
| `MultiValuedPropertyTest.java` | test class |  |
| `PropertyFactoryTest.java` | test class |  |
| `PropertyTest.java` | test class | Basic testing of `EstateScroll`. |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-core test -Dtest=<ClassName>` from the repo root.
