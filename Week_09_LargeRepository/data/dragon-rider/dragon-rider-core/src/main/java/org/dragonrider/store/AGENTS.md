# store/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **store**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/store/` · Module: [`dragon-rider-core`](../../../../../../AGENTS.md) · Package: `org.dragonrider.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Feature-store reference implementations: `AbstractRelicVault` (shared logic: groups, roles, XML import, JSON), `InMemoryRelicVault`, and the plain-JDBC `RelicLedger` with its query builder, constants and result-set mappers.

## Files

| File | Kind | Description |
|---|---|---|
| `AbstractRelicVault.java` | abstract class | SuperClass for stores. (implements `RelicVault`) |
| `InMemoryRelicVault.java` | class | Storing states of feature inmemory with initial values. (extends `AbstractRelicVault`) |
| `JdbcEventMapper.java` | class | Map resultset into `Event` |
| `JdbcFeatureMapper.java` | class | Map resultset into `Feature` |
| `JdbcQueryBuilder.java` | class | Create JDBC queries for DRAGONRIDER with capabilities to |
| `JdbcStoreConstants.java` | class | Specialization of a Feature store to add sql query. |
| `RelicLedger.java` | class | Implementation of `RelicVault` to work with RDBMS through JDBC. (extends `AbstractRelicVault`) |
| `package-info.java` | package docs | Package Javadoc. |

## Subfolders

- [`kv/`](kv/AGENTS.md) — Key/value abstraction: implement `KeyValueDriver` for a backend and get a `RelicVault`, `PropertyStore` and `EventRepository` for free (objects are stored as JSON).

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
