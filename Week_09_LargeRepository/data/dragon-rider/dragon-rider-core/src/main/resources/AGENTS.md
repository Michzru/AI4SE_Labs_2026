# resources/ — AGENTS.md

[root](../../../../AGENTS.md) / [dragon-rider-core](../../../AGENTS.md) / [src](../../AGENTS.md) / [main](../AGENTS.md) / **resources**

> Path: `dragon-rider-core/src/main/resources/` · Module: [`dragon-rider-core`](../../../AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Shipped resources: versioned XML Schemas for the `<dragon-rider>` configuration file and SQL DDL (`schema-ddl.sql`, DB2 variant, drop script) for the JDBC stores.

## Files

| File | Kind | Description |
|---|---|---|
| `dragon-rider-1.2.0.xsd` | file | XML Schema for the `<dragon-rider>` configuration format (one per version; newest is used by `XmlParser`). |
| `dragon-rider-1.3.0.xsd` | file | XML Schema for the `<dragon-rider>` configuration format (one per version; newest is used by `XmlParser`). |
| `dragon-rider-1.4.0.xsd` | file | XML Schema for the `<dragon-rider>` configuration format (one per version; newest is used by `XmlParser`). |
| `dragon-rider-1.5.xsd` | file | XML Schema for the `<dragon-rider>` configuration format (one per version; newest is used by `XmlParser`). |
| `dragon-rider-1.6.xsd` | file | XML Schema for the `<dragon-rider>` configuration format (one per version; newest is used by `XmlParser`). |
| `schema-ddl-db2.sql` | file | DDL variant for DB2. |
| `schema-ddl.sql` | file | DDL for the JDBC feature, property and audit tables (generic SQL). |
| `schema-drop.sql` | file | Drops the JDBC tables. |

## Working here

- Everything here ends up on the runtime classpath of consumers of `dragon-rider-core`; keep file names stable.
