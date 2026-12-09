# parser/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [test](../AGENTS.md) / **parser**

> Path: `dragon-rider-core/src/test/java/org/dragonrider/test/parser/` · Module: [`dragon-rider-core`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.test.parser`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for `XmlParser`: valid documents, every `test-feature-ko*.xml` failure case, import/export round-trip.

## Files

| File | Kind | Description |
|---|---|---|
| `FeatureXmlParserTest.java` | test class | Unit Testing |
| `ParameterUtilsTest.java` | test class |  |
| `XmlParserTest.java` | test class |  |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-core test -Dtest=<ClassName>` from the repo root.
