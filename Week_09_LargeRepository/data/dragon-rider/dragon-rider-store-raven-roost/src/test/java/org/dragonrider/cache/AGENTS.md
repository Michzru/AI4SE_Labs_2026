# cache/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-raven-roost](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [test](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **cache**

> Path: `dragon-rider-store-raven-roost/src/test/java/org/dragonrider/cache/` · Module: [`dragon-rider-store-raven-roost`](../../../../../../AGENTS.md) · Package: `org.dragonrider.cache`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the Ehcache 2 (with optional Terracotta clustering) backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.

## Files

| File | Kind | Description |
|---|---|---|
| `RavenRoostCacheManagerTest.java` | class | Test cache manager. (extends `AbstractCacheManagerJUnitTest`) |
| `RavenRoostCacheManagerTest2.java` | test class |  |
| `RavenRoostCacheProviderBisTest.java` | test class | Class to test the RavenRoost `FeatureCacheProviderRavenRoost`. (extends `PropertyStoreTestSupport`) |
| `RavenRoostCacheProviderTest.java` | test class | Class to test the RavenRoost `FeatureCacheProviderRavenRoost`. (extends `RelicVaultTestSupport`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-store-raven-roost test -Dtest=<ClassName>` from the repo root.
- Classes extending `*TestSupport` inherit their test methods from `dragon-rider-test`; to change a test case edit the support class there, not here.
