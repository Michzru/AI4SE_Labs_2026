# test/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [test](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **test**

> Path: `dragon-rider-core/src/test/java/org/dragonrider/test/` · Module: [`dragon-rider-core`](../../../../../../AGENTS.md) · Package: `org.dragonrider.test`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Core unit tests. `AbstractDragonRiderTest` loads an XML dataset into an in-memory `DragonRider`; `TestConstantsDragonRider` holds expected ids.

## Files

| File | Kind | Description |
|---|---|---|
| `AbstractDragonRiderTest.java` | test abstract class | Abstract Internal Class to Test DRAGONRIDER. (implements `TestConstantsDragonRider`) |
| `AssertDragonRider.java` | class | Give utilities method for tests. |
| `DefinedPermissionSecurityManager.java` | class | (extends `AbstractAuthorizationManager`) |
| `DragonRiderInitializationTest.java` | test class | Test class for `DragonRider` initializations. |
| `DragonRiderTest.java` | test class | Test operations over `DragonRider` (extends `AbstractDragonRiderTest`) |
| `DragonRider_autocreate_multithreaded_Test.java` | test class | Test parallel operations with autocreate=true over `DragonRider` (extends `AbstractDragonRiderTest`) |
| `FeatureTest.java` | test class | Testing Bean `Feature` initialization. |
| `TestConstantsDragonRider.java` | interface | For coherence, each store implementation will be tested with same dataset. |

## Subfolders

- [`audit/`](audit/AGENTS.md) — Tests for event publishing, in-memory and JDBC event repositories and the audit proxies.
- [`cache/`](cache/AGENTS.md) — Tests for the in-memory cache manager and `DragonRiderCacheProxy` (with and without polling).
- [`parser/`](parser/AGENTS.md) — Tests for `XmlParser`: valid documents, every `test-feature-ko*.xml` failure case, import/export round-trip.
- [`property/`](property/AGENTS.md) — Tests for property types, `PropertyFactory`, multi-valued properties, and in-memory / JDBC (`EstateLedger`) property stores incl.
- [`security/`](security/AGENTS.md) — Tests for role-based feature access via `AuthorizationsManager`.
- [`store/`](store/AGENTS.md) — Tests for `InMemoryRelicVault` and the JDBC `RelicLedger` (HSQLDB, prefixes, invalid data, schema).
- [`strategy/`](strategy/AGENTS.md) — Tests for each built-in strategy, each driven by a `test-*Strategy*.xml` file in `src/test/resources`.
- [`utils/`](utils/AGENTS.md) — Tests for utility classes and exceptions, plus test helpers (`JdbcTestHelper`, `SqlScriptRunner`).
- [`web/`](web/AGENTS.md) — Tests for `ApiConfig`.

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-core test -Dtest=<ClassName>` from the repo root.
