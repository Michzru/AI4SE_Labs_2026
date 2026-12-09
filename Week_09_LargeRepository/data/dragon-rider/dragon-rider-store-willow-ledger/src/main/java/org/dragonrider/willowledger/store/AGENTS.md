# store/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-willow-ledger](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [willowledger](../AGENTS.md) / **store**

> Path: `dragon-rider-store-willow-ledger/src/main/java/org/dragonrider/willowledger/store/` · Module: [`dragon-rider-store-willow-ledger`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.willowledger.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend implementations of the DragonRider SPIs for Spring JDBC (`JdbcTemplate`): `AuditLedger`, `CustodyLedger`, `TreasuryLedger`.

## Files

| File | Kind | Description |
|---|---|---|
| `AuditLedger.java` | class | Implementation of `EventRepository` to leverage on Spring Security. (extends `AbstractEventRepository`) |
| `CustodyLedger.java` | class | Implementation of `PropertyStore` with WillowLedger. (extends `AbstractPropertyStore`) |
| `TreasuryLedger.java` | class | Implementation of `RelicVault` to work with RDBMS through JDBC. (extends `AbstractRelicVault`) |
| `package-info.java` | package docs | Package Javadoc. |

## Subfolders

- [`dto/`](dto/AGENTS.md) — Persistence-side data objects for Spring JDBC (`JdbcTemplate`).
- [`rowmapper/`](rowmapper/AGENTS.md) — Converters between DragonRider objects (`Feature`, `Property`, `Event`) and Spring JDBC (`JdbcTemplate`) native records.

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
