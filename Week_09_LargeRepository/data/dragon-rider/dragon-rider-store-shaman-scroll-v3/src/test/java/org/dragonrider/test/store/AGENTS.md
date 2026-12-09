# store/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-shaman-scroll-v3](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [test](../AGENTS.md) / **store**

> Path: `dragon-rider-store-shaman-scroll-v3/src/test/java/org/dragonrider/test/store/` · Module: [`dragon-rider-store-shaman-scroll-v3`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.test.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the MongoDB (Java driver 3.x) backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.

## Files

| File | Kind | Description |
|---|---|---|
| `DBObjectBuilderTest.java` | test class |  |
| `PropertyStoreMongoCollectionCore1Test.java` | test class | Unit testing of ShamanScroll Store. (extends `PropertyStoreTestSupport`) |
| `RelicVaultMongoCollectionCore1Test.java` | test class | Unit testing of ShamanScroll Store. (extends `RelicVaultTestSupport`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-store-shaman-scroll-v3 test -Dtest=<ClassName>` from the repo root.
- Classes extending `*TestSupport` inherit their test methods from `dragon-rider-test`; to change a test case edit the support class there, not here.
