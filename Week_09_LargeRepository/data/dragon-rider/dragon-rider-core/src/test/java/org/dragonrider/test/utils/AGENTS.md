# utils/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [test](../AGENTS.md) / **utils**

> Path: `dragon-rider-core/src/test/java/org/dragonrider/test/utils/` · Module: [`dragon-rider-core`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.test.utils`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for utility classes and exceptions, plus test helpers (`JdbcTestHelper`, `SqlScriptRunner`).

## Files

| File | Kind | Description |
|---|---|---|
| `ExceptionsTest.java` | test class | Enhance test coverage by raising exceptions used in other modules. |
| `FeatureJsonMarshallTest.java` | test class | Test class for JSON producer and consumer : `FeatureJsonMarshaller` (implements `TestConstantsDragonRider`) |
| `GenerationUtilTest.java` | test class |  |
| `IOUtilsTest.java` | test class |  |
| `JdbcTestHelper.java` | class | Mutualize some JDBC operation (DataSource initialization for instance) Class to TODO |
| `MappingUtilsTest.java` | test class |  |
| `SqlScriptRunner.java` | class |  |
| `UtilTest.java` | test class |  |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-core test -Dtest=<ClassName>` from the repo root.
