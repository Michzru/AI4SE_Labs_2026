# store/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [property](../AGENTS.md) / **store**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/property/store/` · Module: [`dragon-rider-core`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.property.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

`PropertyStore` SPI (CRUD on properties), `AbstractPropertyStore` base (XML import, helpers), in-memory store and the JDBC store (`EstateLedger`).

## Files

| File | Kind | Description |
|---|---|---|
| `AbstractPropertyStore.java` | abstract class | Superclass for any property store. (implements `PropertyStore`) |
| `EstateLedger.java` | class | Access information related to properties within database. (extends `AbstractPropertyStore`) |
| `InMemoryPropertyStore.java` | class | Implementation of `PropertyStore` to keep properties in memory. (extends `AbstractPropertyStore`) |
| `JdbcPropertyMapper.java` | class | Convert resultset into `EstateScroll`. |
| `PropertyStore.java` | interface | CRUD repository to perform operation on properties. |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
