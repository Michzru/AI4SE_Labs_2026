# resources/ — AGENTS.md

[root](../../../../AGENTS.md) / [dragon-rider-store-raven-roost](../../../AGENTS.md) / [src](../../AGENTS.md) / [test](../AGENTS.md) / **resources**

> Path: `dragon-rider-store-raven-roost/src/test/resources/` · Module: [`dragon-rider-store-raven-roost`](../../../AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Test classpath resources (fixtures, Spring contexts, logging) for `dragon-rider-store-raven-roost`.

## Files

| File | Kind | Description |
|---|---|---|
| `dragon-rider-properties.xml` | file | DragonRider XML feature/property dataset or config for tests. |
| `dragon-rider.xml` | file | Feature/property dataset in DragonRider XML format, loaded by tests. |
| `raven-roost.xml` | file | XML configuration/fixture. |
| `tc-config.xml` | file | XML configuration/fixture. |
| `test-raven-roostProvider.xml` | file | XML dataset/config for a specific test. |

## Working here

- Files here are loaded from the test classpath by name - renaming one means updating the test that references it (grep the module's `src/test/java`).
- XML datasets follow the `<dragon-rider>` schema in `dragon-rider-core/src/main/resources/dragon-rider-1.*.xsd`. Many still reference classes as `org.dragon-rider.*` (hyphen) while the Java packages are `org.dragonrider.*`; keep that in mind when a strategy/property class fails to load.
