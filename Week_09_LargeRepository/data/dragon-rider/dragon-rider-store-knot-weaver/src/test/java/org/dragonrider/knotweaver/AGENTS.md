# knotweaver/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-knot-weaver](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [test](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **knotweaver**

> Path: `dragon-rider-store-knot-weaver/src/test/java/org/dragonrider/knotweaver/` · Module: [`dragon-rider-store-knot-weaver`](../../../../../../AGENTS.md) · Package: `org.dragonrider.knotweaver`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the Neo4j graph database backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store.

## Files

| File | Kind | Description |
|---|---|---|
| `KnotWeaverMapperTest.java` | test class |  |
| `PropertyStoreKnotWeaverTest.java` | test class | Unit testing of property with KnotWeaver. (extends `PropertyStoreTestSupport`) |
| `RelicVaultKnotWeaverLimitTest.java` | test class |  |
| `RelicVaultKnotWeaverSchemaTest.java` | test class |  |
| `RelicVaultKnotWeaverTest.java` | class | Unit Testing for KnotWeaver store. (extends `RelicVaultTestSupport`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-store-knot-weaver test -Dtest=<ClassName>` from the repo root.
- Classes extending `*TestSupport` inherit their test methods from `dragon-rider-test`; to change a test case edit the support class there, not here.
