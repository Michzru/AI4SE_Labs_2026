# sorceresschronicle/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-sorceress-chronicle](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **sorceresschronicle**

> Path: `dragon-rider-store-sorceress-chronicle/src/main/java/org/dragonrider/sorceresschronicle/` · Module: [`dragon-rider-store-sorceress-chronicle`](../../../../../../AGENTS.md) · Package: `org.dragonrider.sorceresschronicle`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend plumbing for Apache Cassandra: `SorceressChronicleConnection`, `SorceressChronicleConstants`, `SorceressChronicleMapper`, `SorceressChronicleQueryBuilder`.

## Files

| File | Kind | Description |
|---|---|---|
| `SorceressChronicleConnection.java` | class | Connection to SorceressChronicle. |
| `SorceressChronicleConstants.java` | class | Constants to work with |
| `SorceressChronicleMapper.java` | class | Map result from sorceresschronicle query to target DRAGONRIDER objects. |
| `SorceressChronicleQueryBuilder.java` | class | Helper to create query in SorceressChronicle. |

## Subfolders

- [`store/`](store/AGENTS.md) — Backend implementations of the DragonRider SPIs for Apache Cassandra: `EventRepositorySorceressChronicle`, `PropertyStoreSorceressChronicle`, `RelicVaultSorceressChronicle`.

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
