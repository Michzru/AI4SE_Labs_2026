# document/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-dragon-hoard](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [dragonhoard](../AGENTS.md) / **document**

> Path: `dragon-rider-store-dragon-hoard/src/main/java/org/dragonrider/dragonhoard/document/` · Module: [`dragon-rider-store-dragon-hoard`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.dragonhoard.document`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Persistence-side data objects for CouchDB.

## Files

| File | Kind | Description |
|---|---|---|
| `DragonHoardEvent.java` | class | (extends `DragonHoardDocument`) |
| `DragonHoardFeature.java` | class | (extends `DragonHoardDocument`) |
| `DragonHoardProperty.java` | class | (extends `DragonHoardDocument`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
