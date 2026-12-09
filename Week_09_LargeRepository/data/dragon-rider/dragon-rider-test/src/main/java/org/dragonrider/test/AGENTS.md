# test/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-test](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **test**

> Path: `dragon-rider-test/src/main/java/org/dragonrider/test/` · Module: [`dragon-rider-test`](../../../../../../AGENTS.md) · Package: `org.dragonrider.test`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Shared test harness root: `AssertDragonRider` fluent assertions and `TestsDragonRiderConstants` (ids/values expected in the shared dataset).

## Files

| File | Kind | Description |
|---|---|---|
| `AssertDragonRider.java` | class | Give utilities method for tests. |
| `TestsDragonRiderConstants.java` | class | For coherence, each store implementation will be tested with same dataset. |
| `package-info.java` | package docs | Package Javadoc. |

## Subfolders

- [`audit/`](audit/AGENTS.md) — `EventRepositoryTestSupport` - extend and implement `initRepository()` to test an `EventRepository` backend.
- [`cache/`](cache/AGENTS.md) — `AbstractCacheManagerJUnitTest` - extend and implement `getCacheManager()` to test a `DRAGONRIDERCacheManager` implementation.
- [`propertystore/`](propertystore/AGENTS.md) — `PropertyStoreTestSupport` - extend and implement `initPropertyStore()` to test a `PropertyStore` backend.
- [`security/`](security/AGENTS.md) — `DefaultAuthorisationManager`, a fixed-roles `AuthorizationsManager` for tests.
- [`store/`](store/AGENTS.md) — `RelicVaultTestSupport` - extend and implement `initStore()` to run the full feature-store contract suite against a backend.

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
