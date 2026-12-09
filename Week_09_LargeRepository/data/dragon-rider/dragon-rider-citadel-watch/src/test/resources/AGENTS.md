# resources/ — AGENTS.md

[root](../../../../AGENTS.md) / [dragon-rider-citadel-watch](../../../AGENTS.md) / [src](../../AGENTS.md) / [test](../AGENTS.md) / **resources**

> Path: `dragon-rider-citadel-watch/src/test/resources/` · Module: [`dragon-rider-citadel-watch`](../../../AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Spring JMX export context and feature dataset for tests.

## Files

| File | Kind | Description |
|---|---|---|
| `applicationContext-dragon-rider-citadel-watch-test.xml` | file | Spring XML test context. |
| `test-dragon-rider-citadel-watch.xml` | file | XML dataset/config for a specific test. |

## Working here

- Files here are loaded from the test classpath by name - renaming one means updating the test that references it (grep the module's `src/test/java`).
- XML datasets follow the `<dragon-rider>` schema in `dragon-rider-core/src/main/resources/dragon-rider-1.*.xsd`. Many still reference classes as `org.dragon-rider.*` (hyphen) while the Java packages are `org.dragonrider.*`; keep that in mind when a strategy/property class fails to load.
