# resources/ — AGENTS.md

[root](../../../../AGENTS.md) / [dragon-rider-webapi-gryphon-codex](../../../AGENTS.md) / [src](../../AGENTS.md) / [test](../AGENTS.md) / **resources**

> Path: `dragon-rider-webapi-gryphon-codex/src/test/resources/` · Module: [`dragon-rider-webapi-gryphon-codex`](../../../AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Feature dataset and Spring contexts for the API tests.

## Files

| File | Kind | Description |
|---|---|---|
| `dragon-rider.xml` | file | Feature/property dataset in DragonRider XML format, loaded by tests. |
| `spring-context.xml` | file | XML configuration/fixture. |
| `test-WebApi-context.xml` | file | XML dataset/config for a specific test. |

## Working here

- Files here are loaded from the test classpath by name - renaming one means updating the test that references it (grep the module's `src/test/java`).
- XML datasets follow the `<dragon-rider>` schema in `dragon-rider-core/src/main/resources/dragon-rider-1.*.xsd`. Many still reference classes as `org.dragon-rider.*` (hyphen) while the Java packages are `org.dragonrider.*`; keep that in mind when a strategy/property class fails to load.
