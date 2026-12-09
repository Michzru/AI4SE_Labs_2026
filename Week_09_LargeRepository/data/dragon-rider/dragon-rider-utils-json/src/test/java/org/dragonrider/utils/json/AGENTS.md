# json/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-utils-json](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [utils](../AGENTS.md) / **json**

> Path: `dragon-rider-utils-json/src/test/java/org/dragonrider/utils/json/` · Module: [`dragon-rider-utils-json`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.utils.json`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Round-trip tests for the parsers and object mapper.

## Files

| File | Kind | Description |
|---|---|---|
| `CustomObjectMapperTest.java` | test class |  |
| `EventJsonParserTest.java` | test class |  |
| `FeatureJsonParserTest.java` | test class |  |
| `PropertyJsonParserTest.java` | test class |  |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-utils-json test -Dtest=<ClassName>` from the repo root.
