# dragonhoard/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-dragon-hoard](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **dragonhoard**

> Path: `dragon-rider-store-dragon-hoard/src/main/java/org/dragonrider/dragonhoard/` · Module: [`dragon-rider-store-dragon-hoard`](../../../../../../AGENTS.md) · Package: `org.dragonrider.dragonhoard`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend plumbing for CouchDB: `DragonHoardConnection`, `DragonHoardConstants`, `DragonHoardEventView`, `DragonHoardFeatureView`, `DragonHoardPropertyView`.

## Files

| File | Kind | Description |
|---|---|---|
| `DragonHoardConnection.java` | class | Wrapper to handle connectivity to DragonHoard. |
| `DragonHoardConstants.java` | class | Default settings to connect to dragonhoard. |
| `DragonHoardEventView.java` | class | (extends `DragonHoardRepositorySupport`) |
| `DragonHoardFeatureView.java` | class | (extends `DragonHoardRepositorySupport`) |
| `DragonHoardPropertyView.java` | class | (extends `DragonHoardRepositorySupport`) |

## Subfolders

- [`document/`](document/AGENTS.md) — Persistence-side data objects for CouchDB.
- [`store/`](store/AGENTS.md) — Backend implementations of the DragonRider SPIs for CouchDB: `EventStoreDragonHoard`, `PropertyStoreDragonHoard`, `RelicVaultDragonHoard`.

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
