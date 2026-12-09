# store/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-titan-hold-griffin-seal](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [awsssm](../AGENTS.md) / **store**

> Path: `dragon-rider-store-titan-hold-griffin-seal/src/test/java/org/dragonrider/awsssm/store/` · Module: [`dragon-rider-store-titan-hold-griffin-seal`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.awsssm.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests for the AWS Systems Manager (SSM) Parameter Store ("TitanHold" = AWS) backend. They extend the shared suites from `dragon-rider-test` (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) and only implement the factory method that builds the store. `*IT` classes (`PropertyStoreTitanHoldGRIFFINSEALIT`) need a running AWS Systems Manager instance and run only in the integration-test phase.

## Files

| File | Kind | Description |
|---|---|---|
| `PropertyStoreTitanHoldGRIFFINSEALIT.java` | test class | Integration test of `PropertyStore` with Amazon Web Services GRIFFINSEAL Parameter Store. (extends `PropertyStoreTestSupport`) |
| `PropertyStoreTitanHoldGRIFFINSEALTest.java` | test class | (extends `PropertyStoreTestSupport`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-store-titan-hold-griffin-seal test -Dtest=<ClassName>` from the repo root.
- Classes extending `*TestSupport` inherit their test methods from `dragon-rider-test`; to change a test case edit the support class there, not here.
