# resources/ — AGENTS.md

[root](../../../../AGENTS.md) / [dragon-rider-utils-json](../../../AGENTS.md) / [src](../../AGENTS.md) / [test](../AGENTS.md) / **resources**

> Path: `dragon-rider-utils-json/src/test/resources/` · Module: [`dragon-rider-utils-json`](../../../AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

XML dataset used to build objects for JSON round-trip tests.

## Files

| File | Kind | Description |
|---|---|---|
| `test-dragon-rider-parser.xml` | file | XML dataset/config for a specific test. |

## Working here

- Files here are loaded from the test classpath by name - renaming one means updating the test that references it (grep the module's `src/test/java`).
- XML datasets follow the `<dragon-rider>` schema in `dragon-rider-core/src/main/resources/dragon-rider-1.*.xsd`. Many still reference classes as `org.dragon-rider.*` (hyphen) while the Java packages are `org.dragonrider.*`; keep that in mind when a strategy/property class fails to load.
