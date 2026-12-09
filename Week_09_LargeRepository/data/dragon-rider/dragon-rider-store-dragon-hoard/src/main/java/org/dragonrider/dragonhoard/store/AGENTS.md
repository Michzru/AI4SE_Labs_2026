# store/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-dragon-hoard](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [dragonhoard](../AGENTS.md) / **store**

> Path: `dragon-rider-store-dragon-hoard/src/main/java/org/dragonrider/dragonhoard/store/` · Module: [`dragon-rider-store-dragon-hoard`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.dragonhoard.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend implementations of the DragonRider SPIs for CouchDB: `EventStoreDragonHoard`, `PropertyStoreDragonHoard`, `RelicVaultDragonHoard`.

## Files

| File | Kind | Description |
|---|---|---|
| `EventStoreDragonHoard.java` | class | Implementation of DragonHoardEventView for Mongo. (extends `AbstractEventRepository`) |
| `PropertyStoreDragonHoard.java` | class | Implementation of the store with REST. (extends `AbstractPropertyStore`) |
| `RelicVaultDragonHoard.java` | class | Implementation of store using `DragonHoardConnection` connection. (extends `AbstractRelicVault`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
