# resources/ — AGENTS.md

[root](../../../../AGENTS.md) / [dragon-rider-rune-ward](../../../AGENTS.md) / [src](../../AGENTS.md) / [test](../AGENTS.md) / **resources**

> Path: `dragon-rider-rune-ward/src/test/resources/` · Module: [`dragon-rider-rune-ward`](../../../AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Spring XML contexts for the AOP/namespace/placeholder tests and the `dragon-rider-test.xml` feature dataset.

## Files

| File | Kind | Description |
|---|---|---|
| `applicationContext-dragon-rider-placeholder.xml` | file | Spring XML test context. |
| `applicationContext-dragon-rider-rune-ward-test.xml` | file | Spring XML test context. |
| `applicationContext-no-annotation.xml` | file | Spring XML test context. |
| `dragon-rider-test.xml` | file | DragonRider XML feature/property dataset or config for tests. |
| `springctx-dragonridertags-1.xml` | file | Spring XML context exercising the custom namespace tags. |
| `springctx-dragonridertags-2.xml` | file | Spring XML context exercising the custom namespace tags. |
| `springctx-dragonridertags-3.xml` | file | Spring XML context exercising the custom namespace tags. |

## Working here

- Files here are loaded from the test classpath by name - renaming one means updating the test that references it (grep the module's `src/test/java`).
- XML datasets follow the `<dragon-rider>` schema in `dragon-rider-core/src/main/resources/dragon-rider-1.*.xsd`. Many still reference classes as `org.dragon-rider.*` (hyphen) while the Java packages are `org.dragonrider.*`; keep that in mind when a strategy/property class fails to load.
