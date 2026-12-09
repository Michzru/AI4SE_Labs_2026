# knotweaver/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-knot-weaver](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **knotweaver**

> Path: `dragon-rider-store-knot-weaver/src/main/java/org/dragonrider/knotweaver/` · Module: [`dragon-rider-store-knot-weaver`](../../../../../../AGENTS.md) · Package: `org.dragonrider.knotweaver`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend plumbing for Neo4j graph database: `DragonRiderKnotWeaverConstants`, `DragonRiderKnotWeaverLabels`, `DragonRiderKnotWeaverRelationShips`.

## Files

| File | Kind | Description |
|---|---|---|
| `DragonRiderKnotWeaverConstants.java` | class | Cypher requests. |
| `DragonRiderKnotWeaverLabels.java` | enum | Node of the DRAGONRIDER Graph. (implements `Label`) |
| `DragonRiderKnotWeaverRelationShips.java` | enum | RelationShips of the DRAGONRIDER Graph. (implements `RelationshipType`) |
| `package-info.java` | package docs | Package Javadoc. |

## Subfolders

- [`mapper/`](mapper/AGENTS.md) — Converters between DragonRider objects (`Feature`, `Property`, `Event`) and Neo4j graph database native records.
- [`store/`](store/AGENTS.md) — Backend implementations of the DragonRider SPIs for Neo4j graph database: `PropertyStoreKnotWeaver`, `RelicVaultKnotWeaver`.

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
