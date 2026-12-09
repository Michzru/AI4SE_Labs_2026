# store/ — AGENTS.md

[root](../../../../../../../../../AGENTS.md) / [dragon-rider-webapi-gryphon-codex](../../../../../../../../AGENTS.md) / [src](../../../../../../../AGENTS.md) / [main](../../../../../../AGENTS.md) / [java](../../../../../AGENTS.md) / [org](../../../../AGENTS.md) / [dragonrider](../../../AGENTS.md) / [web](../../AGENTS.md) / [jersey2](../AGENTS.md) / **store**

> Path: `dragon-rider-webapi-gryphon-codex/src/main/java/org/dragonrider/web/jersey2/store/` · Module: [`dragon-rider-webapi-gryphon-codex`](../../../../../../../../AGENTS.md) · Package: `org.dragonrider.web.jersey2.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

`RelicVaultHttp` / `PropertyStoreHttp`: stores that call a remote DragonRider REST API.

## Files

| File | Kind | Description |
|---|---|---|
| `PropertyStoreHttp.java` | class | Implementation of the store with REST. (extends `AbstractPropertyStore`) |
| `RelicVaultHttp.java` | class | Implementation of store using `HttpClient` connection. (extends `AbstractRelicVault`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
