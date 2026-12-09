# resources/ — AGENTS.md

[root](../../../../AGENTS.md) / [dragon-rider-store-willow-ledger](../../../AGENTS.md) / [src](../../AGENTS.md) / [test](../AGENTS.md) / **resources**

> Path: `dragon-rider-store-willow-ledger/src/test/resources/` · Module: [`dragon-rider-store-willow-ledger`](../../../AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Test classpath resources (fixtures, Spring contexts, logging) for `dragon-rider-store-willow-ledger`.

## Files

| File | Kind | Description |
|---|---|---|
| `applicationContext-jdbc-test.xml` | file | Spring XML test context. |
| `ddl-prefix-data.sql` | file | Data for the prefixed-table tests. |
| `ddl-prefix-schema.sql` | file | Schema with table-name prefix (prefix tests). |
| `ff-store.sql` | file | HSQLDB schema + data for JDBC store tests. |
| `schemanamed-ff-store.sql` | file | Same as ff-store.sql but in a named schema. |

## Working here

- Files here are loaded from the test classpath by name - renaming one means updating the test that references it (grep the module's `src/test/java`).
- XML datasets follow the `<dragon-rider>` schema in `dragon-rider-core/src/main/resources/dragon-rider-1.*.xsd`. Many still reference classes as `org.dragon-rider.*` (hyphen) while the Java packages are `org.dragonrider.*`; keep that in mind when a strategy/property class fails to load.
