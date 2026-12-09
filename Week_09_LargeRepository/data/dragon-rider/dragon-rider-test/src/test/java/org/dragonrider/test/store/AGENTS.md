# store/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-test](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [test](../AGENTS.md) / **store**

> Path: `dragon-rider-test/src/test/java/org/dragonrider/test/store/` · Module: [`dragon-rider-test`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.test.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Self-tests: runs the support suites against the in-memory stores; `MockRelicVault`/`MockPropertyStore` are minimal stubs.

## Files

| File | Kind | Description |
|---|---|---|
| `AbstractCacheManagerTest.java` | test class | Enhance code coverage in limit use cases. |
| `InMemoryEventStoreTest.java` | class | Sample test to illustrate usage of event repository (extends `EventRepositoryTestSupport`) |
| `InMemoryFeatureCache.java` | class | Test for cache manager in memory. (extends `AbstractCacheManagerJUnitTest`) |
| `InMemoryPropertyStoreTest.java` | test class | (extends `PropertyStoreTestSupport`) |
| `InMemoryRelicVaultTest.java` | test class | All TEST LOGIC is in super class to be processed on EACH STORE. (extends `RelicVaultTestSupport`) |
| `MockPropertyStore.java` | class | Mock implementation of `PropertyStore` (implements `PropertyStore`) |
| `MockRelicVault.java` | class | Mock implementation of `RelicVault` to make tests. (implements `RelicVault`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-test test -Dtest=<ClassName>` from the repo root.
- Classes extending `*TestSupport` inherit their test methods from `dragon-rider-test`; to change a test case edit the support class there, not here.
