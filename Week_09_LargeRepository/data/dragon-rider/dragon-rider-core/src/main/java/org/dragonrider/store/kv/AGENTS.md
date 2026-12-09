# kv/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [store](../AGENTS.md) / **kv**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/store/kv/` · Module: [`dragon-rider-core`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.store.kv`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Key/value abstraction: implement `KeyValueDriver` for a backend and get a `RelicVault`, `PropertyStore` and `EventRepository` for free (objects are stored as JSON). Used by e.g. the Consul store.

## Files

| File | Kind | Description |
|---|---|---|
| `KeyValueDriver.java` | interface | Minimal implementation of key/Store. |
| `KeyValueEventRepository.java` | class | Common implementation of time-series and audit using J/V stores. (extends `AbstractEventRepository`) |
| `KeyValuePropertyStore.java` | class | Property store to work with key/value. (extends `AbstractPropertyStore`) |
| `KeyValueRelicVault.java` | abstract class | Superclass to work with Key/Value Stores. (extends `AbstractRelicVault`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
