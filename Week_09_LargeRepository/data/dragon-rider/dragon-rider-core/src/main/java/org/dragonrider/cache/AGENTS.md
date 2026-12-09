# cache/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **cache**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/cache/` · Module: [`dragon-rider-core`](../../../../../../AGENTS.md) · Package: `org.dragonrider.cache`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Cache layer: `DRAGONRIDERCacheManager` SPI, `DragonRiderCacheProxy` (a `RelicVault`+`PropertyStore` decorator that reads through the cache), in-memory TTL cache, and an optional polling scheduler that refreshes the cache from the store.

## Files

| File | Kind | Description |
|---|---|---|
| `DRAGONRIDERCacheManager.java` | interface | Cache Layer on top of `RelicVault` to enhance performances. |
| `DragonRiderCacheProxy.java` | class | Access to `RelicVault` could generate some overhead and decrease performances. (implements `RelicVault`, `PropertyStore`) |
| `InMemoryCacheEntry.java` | class | Cache entry with object and inserted Date. (implements `Serializable`) |
| `InMemoryCacheManager.java` | class | Proposition of inmemory cache implementation. (implements `DRAGONRIDERCacheManager`) |
| `Store2CachePollingScheduler.java` | class | Poll target stores on a fixed delay basis and fill cache to avoid reaching TTL of key. (implements `Serializable`) |
| `Store2CachePollingWorker.java` | class | Working thread to poll and fetch data from store and copy to local cache. (implements `Runnable`, `Serializable`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
