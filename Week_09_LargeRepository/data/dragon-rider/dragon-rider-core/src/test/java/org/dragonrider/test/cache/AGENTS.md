# cache/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [test](../AGENTS.md) / **cache**

> Path: `dragon-rider-core/src/test/java/org/dragonrider/test/cache/` · Module: [`dragon-rider-core`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.test.cache`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the in-memory cache manager and `DragonRiderCacheProxy` (with and without polling).

## Files

| File | Kind | Description |
|---|---|---|
| `CacheProxyTest.java` | test class |  |
| `CacheProxyWithPollingTest.java` | test class |  |
| `InMemoryCacheTest.java` | test class | Testing class of `InMemoryCacheManager` class. (extends `CoreRelicVaultTestSupport`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-core test -Dtest=<ClassName>` from the repo root.
- Classes extending `*TestSupport` inherit their test methods from `dragon-rider-test`; to change a test case edit the support class there, not here.
