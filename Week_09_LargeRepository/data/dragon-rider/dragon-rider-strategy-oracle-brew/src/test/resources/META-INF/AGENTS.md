# META-INF/ — AGENTS.md

[root](../../../../../AGENTS.md) / [dragon-rider-strategy-oracle-brew](../../../../AGENTS.md) / [src](../../../AGENTS.md) / [test](../../AGENTS.md) / [resources](../AGENTS.md) / **META-INF**

> Path: `dragon-rider-strategy-oracle-brew/src/test/resources/META-INF/` · Module: [`dragon-rider-strategy-oracle-brew`](../../../../AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

`kmodule.xml` - Drools KIE module descriptor discovered from the classpath.

## Files

| File | Kind | Description |
|---|---|---|
| `kmodule.xml` | file | Drools KIE module descriptor. |

## Working here

- Files here are loaded from the test classpath by name - renaming one means updating the test that references it (grep the module's `src/test/java`).
- XML datasets follow the `<dragon-rider>` schema in `dragon-rider-core/src/main/resources/dragon-rider-1.*.xsd`. Many still reference classes as `org.dragon-rider.*` (hyphen) while the Java packages are `org.dragonrider.*`; keep that in mind when a strategy/property class fails to load.
