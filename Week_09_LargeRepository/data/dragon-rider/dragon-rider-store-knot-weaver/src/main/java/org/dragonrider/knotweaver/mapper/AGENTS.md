# mapper/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-knot-weaver](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [knotweaver](../AGENTS.md) / **mapper**

> Path: `dragon-rider-store-knot-weaver/src/main/java/org/dragonrider/knotweaver/mapper/` · Module: [`dragon-rider-store-knot-weaver`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.knotweaver.mapper`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Converters between DragonRider objects (`Feature`, `Property`, `Event`) and Neo4j graph database native records.

## Files

| File | Kind | Description |
|---|---|---|
| `KnotWeaverMapper.java` | class | Map KnotWeaver node from and to `Feature` bean. |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
