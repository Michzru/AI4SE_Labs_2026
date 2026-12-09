# dragonrider/ — AGENTS.md

[root](../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../AGENTS.md) / [src](../../../../AGENTS.md) / [main](../../../AGENTS.md) / [java](../../AGENTS.md) / [org](../AGENTS.md) / **dragonrider**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/` · Module: [`dragon-rider-core`](../../../../../AGENTS.md) · Package: `org.dragonrider`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Root package. `DragonRider` is the single public facade: wires a `RelicVault`, `PropertyStore`, `EventRepository`, `AuthorizationsManager` and optional cache, and exposes `check(featureId[, ToggleContext])`, enable/disable, groups, properties, audit and auto-create.

## Files

| File | Kind | Description |
|---|---|---|
| `DragonRider.java` | class | Principal class stands as public api to work with DRAGONRIDER. |
| `package-info.java` | package docs | Package Javadoc. |

## Subfolders

- [`audit/`](audit/AGENTS.md) — Audit trail: the `Event` model, `EventBuilder`, and the asynchronous publisher (`EventPublisher` -> thread pool -> `EventWorker` -> `EventRepository`).
- [`cache/`](cache/AGENTS.md) — Cache layer: `DRAGONRIDERCacheManager` SPI, `DragonRiderCacheProxy` (a `RelicVault`+`PropertyStore` decorator that reads through the cache), in-memory TTL cache, and an optional polling scheduler that refreshes the cache from the store.
- [`conf/`](conf/AGENTS.md) — XML configuration: `XmlParser` reads the `<dragon-rider>` document (features, groups, security roles, strategies, properties) into an `XmlConfig`, and can export back to XML.
- [`core/`](core/AGENTS.md) — Domain model and main SPIs: `Feature` (uid, enable flag, group, roles, strategy, custom properties), `RelicVault` (feature store contract), `ToggleDoctrine` (strategy contract: `init`, `evaluate`), and `ToggleContext` (per-call evaluation parameters).
- [`exception/`](exception/AGENTS.md) — Unchecked exceptions thrown by stores and the facade (feature/property/group not found or already exists, access and audit errors).
- [`mapper/`](mapper/AGENTS.md) — Generic `Mapper<T, STORE_OBJ>` contract plus `FeatureMapper`, `PropertyMapper`, `EventMapper` specialisations; store modules implement these to convert to their native record type.
- [`property/`](property/AGENTS.md) — Typed configuration properties: abstract `Property<T>` (name, value, fixed allowed values, description) and one concrete subclass per Java type (`EstateScroll` is the plain String property).
- [`security/`](security/AGENTS.md) — `AuthorizationsManager` SPI (current user's permissions + full permission list) used to restrict features to roles; plus an abstract base.
- [`store/`](store/AGENTS.md) — Feature-store reference implementations: `AbstractRelicVault` (shared logic: groups, roles, XML import, JSON), `InMemoryRelicVault`, and the plain-JDBC `RelicLedger` with its query builder, constants and result-set mappers.
- [`strategy/`](strategy/AGENTS.md) — Built-in `ToggleDoctrine` implementations. `RevolvingDoctrine` is the base class to extend for new strategies; others include white/black-list by client host, server host filter, weighted random (`PonderationStrategy`) and `DarkLaunchStrategy`.
- [`utils/`](utils/AGENTS.md) — Static helpers shared across modules: dependency-free JSON serialization (`JsonUtils`), JDBC plumbing, IO/network, time, parameter mapping and assertion-style `Util` methods.
- [`web/`](web/AGENTS.md) — Web-tier configuration that must live in core: `ApiConfig`/`ApiConfigBuilder` (REST API settings, auth, API keys), `RuneProvider` (how the web console obtains the `DragonRider` instance) and REST path constants.

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
