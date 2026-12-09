# dragon-rider-store-spring-sky-charter/ — AGENTS.md

[root](../AGENTS.md) / **dragon-rider-store-spring-sky-charter**

> Path: `dragon-rider-store-spring-sky-charter/` · Module: [`dragon-rider-store-spring-sky-charter`](AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Store module: persists DragonRider data in **Spring Cloud Config**. Implements: PropertyStore reading from a Spring Cloud Config server, an `EnvironmentRepository` serving DragonRider properties, and a bootstrap `PropertySourceLocator`.

## Key facts

- **Codename:** `spring-sky-charter` = Spring Cloud Config
- **Backend libraries:** spring-cloud-config-server
- **Depends on (internal):** dragon-rider-core (SPIs and abstract base classes); dragon-rider-test for tests
- **Artifact:** `org.dragon-rider:dragon-rider-store-spring-sky-charter:1.8.3` (jar)

## Build & test

Run from the repository root (Java 8, Maven):

```bash
mvn -pl dragon-rider-store-spring-sky-charter -am install -DskipTests   # build with its dependencies
```

```bash
mvn -pl dragon-rider-store-spring-sky-charter test                       # unit tests (excludes *IT)
```

```bash
mvn -pl dragon-rider-store-spring-sky-charter verify                     # unit + integration (*IT) tests
```

## Rules and gotchas

- **Not built by default:** this module is not listed in the root `pom.xml` `<modules>`, depends on `dragon-rider-spring-boot-starter` which is not in this repo, and has no `src/test`. Build it on its own only if that artifact is available.
- Implementations extend `AbstractRelicVault` / `AbstractPropertyStore` / `AbstractEventRepository` from core and must honour the contracts in `RelicVault`, `PropertyStore`, `EventRepository` (throw `FeatureNotFoundException` etc. from `org.dragonrider.exception`).
- Tests must pass the shared suites in `dragon-rider-test`; a backend-specific behaviour difference is a bug in the store, not a reason to override the shared test.
- Tests needing a real server are named `*IT`; unit tests use an embedded/in-memory/mock backend where one exists.

## Files

| File | Kind | Description |
|---|---|---|
| `.springBeans` | file | Spring IDE (Eclipse) project metadata; not used by the build. |
| `pom.xml` | file | Maven POM. |

## Subfolders

- [`src/`](src/AGENTS.md) — Maven source root of `dragon-rider-store-spring-sky-charter`.
