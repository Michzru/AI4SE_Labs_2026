# oraclebrew/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-strategy-oracle-brew](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [test](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **oraclebrew**

> Path: `dragon-rider-strategy-oracle-brew/src/test/java/org/dragonrider/oraclebrew/` · Module: [`dragon-rider-strategy-oracle-brew`](../../../../../../AGENTS.md) · Package: `org.dragonrider.oraclebrew`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests configuring the strategy programmatically and via XML, with DRL files and with a KIE base.

## Files

| File | Kind | Description |
|---|---|---|
| `DragonRiderOracleBrewDRLFilesProgrammatic.java` | test class | Externalize the flipping strategy into |
| `DragonRiderOracleBrewDRLFilesXml.java` | test class | Externalize the flipping strategy into |
| `DragonRiderOracleBrewKBaseProgrammatic.java` | test class | Externalize the flipping strategy into |
| `DragonRiderOracleBrewKBaseXml.java` | test class | Externalize the flipping strategy into |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-strategy-oracle-brew test -Dtest=<ClassName>` from the repo root.
