# rowmapper/ — AGENTS.md

[root](../../../../../../../../../AGENTS.md) / [dragon-rider-store-willow-ledger](../../../../../../../../AGENTS.md) / [src](../../../../../../../AGENTS.md) / [main](../../../../../../AGENTS.md) / [java](../../../../../AGENTS.md) / [org](../../../../AGENTS.md) / [dragonrider](../../../AGENTS.md) / [willowledger](../../AGENTS.md) / [store](../AGENTS.md) / **rowmapper**

> Path: `dragon-rider-store-willow-ledger/src/main/java/org/dragonrider/willowledger/store/rowmapper/` · Module: [`dragon-rider-store-willow-ledger`](../../../../../../../../AGENTS.md) · Package: `org.dragonrider.willowledger.store.rowmapper`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Converters between DragonRider objects (`Feature`, `Property`, `Event`) and Spring JDBC (`JdbcTemplate`) native records.

## Files

| File | Kind | Description |
|---|---|---|
| `CustomPropertyRowMapper.java` | class | Convert resultset into `EstateScroll`. (extends `JdbcPropertyMapper`; implements `RowMapper`) |
| `EventRowMapper.java` | class | Mapper to unmarshell an `Event` from result. (extends `JdbcEventMapper`; implements `RowMapper`) |
| `FeatureRowMapper.java` | class | Mapper to convert result into (implements `RowMapper`) |
| `HitCountRowMapper.java` | class | Technical Row Mapper. (implements `RowMapper`) |
| `RoleRowMapper.java` | class | Implementation of JDBC store using Spring JDBC. (implements `RowMapper`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
