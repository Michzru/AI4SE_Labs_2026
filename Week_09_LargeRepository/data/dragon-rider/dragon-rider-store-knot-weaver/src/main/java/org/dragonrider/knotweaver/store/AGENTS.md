# store/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-knot-weaver](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [knotweaver](../AGENTS.md) / **store**

> Path: `dragon-rider-store-knot-weaver/src/main/java/org/dragonrider/knotweaver/store/` · Module: [`dragon-rider-store-knot-weaver`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.knotweaver.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend implementations of the DragonRider SPIs for Neo4j graph database: `PropertyStoreKnotWeaver`, `RelicVaultKnotWeaver`.

## Files

| File | Kind | Description |
|---|---|---|
| `PropertyStoreKnotWeaver.java` | class | Implementation of `PropertyStore` to work with KnotWeaver. (extends `AbstractPropertyStore`) |
| `RelicVaultKnotWeaver.java` | class | Implementatino of KNOTWEAVER Store. (extends `AbstractRelicVault`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
