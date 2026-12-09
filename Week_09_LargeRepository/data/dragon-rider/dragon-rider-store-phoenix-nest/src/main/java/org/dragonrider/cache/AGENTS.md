# cache/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-phoenix-nest](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **cache**

> Path: `dragon-rider-store-phoenix-nest/src/main/java/org/dragonrider/cache/` · Module: [`dragon-rider-store-phoenix-nest`](../../../../../../AGENTS.md) · Package: `org.dragonrider.cache`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

`DRAGONRIDERCacheManager` implementation backed by Redis, used with `DragonRiderCacheProxy` to cache feature/property reads.

## Files

| File | Kind | Description |
|---|---|---|
| `DragonRiderCacheManagerPhoenixNest.java` | class | Implementation of ditributed cache to limit overhead, with PHOENIXNEST (JEDIS). (implements `DRAGONRIDERCacheManager`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
