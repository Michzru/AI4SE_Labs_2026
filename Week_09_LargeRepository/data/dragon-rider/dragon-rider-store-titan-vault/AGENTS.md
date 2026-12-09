# dragon-rider-store-titan-vault/ — AGENTS.md

[root](../AGENTS.md) / **dragon-rider-store-titan-vault**

> Path: `dragon-rider-store-titan-vault/` · Module: [`dragon-rider-store-titan-vault`](AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Store module: persists DragonRider data in **Couchbase**. Implements: RelicVault, PropertyStore (EventRepository is a stub - see README.md).

## Key facts

- **Codename:** `titan-vault` = Couchbase
- **Backend libraries:** Couchbase java-client
- **Depends on (internal):** dragon-rider-core (SPIs and abstract base classes); dragon-rider-test for tests
- **Artifact:** `org.dragon-rider:dragon-rider-store-titan-vault:1.8.3` (jar)

## Build & test

Run from the repository root (Java 8, Maven):

```bash
mvn -pl dragon-rider-store-titan-vault -am install -DskipTests   # build with its dependencies
```

```bash
mvn -pl dragon-rider-store-titan-vault test                       # unit tests (excludes *IT)
```

```bash
mvn -pl dragon-rider-store-titan-vault verify                     # unit + integration (*IT) tests
```

## Rules and gotchas

- `README.md` documents usage/configuration; keep it in sync when changing public behaviour.
- `EventRepositoryTitanVault` is not a real `EventRepository` implementation yet (see README.md).
- Implementations extend `AbstractRelicVault` / `AbstractPropertyStore` / `AbstractEventRepository` from core and must honour the contracts in `RelicVault`, `PropertyStore`, `EventRepository` (throw `FeatureNotFoundException` etc. from `org.dragonrider.exception`).
- Tests must pass the shared suites in `dragon-rider-test`; a backend-specific behaviour difference is a bug in the store, not a reason to override the shared test.
- Tests needing a real server are named `*IT`; unit tests use an embedded/in-memory/mock backend where one exists.

## Files

| File | Kind | Description |
|---|---|---|
| `README.md` | file | Human documentation for this module - read it first. |
| `pom.xml` | file | Maven POM. |

## Subfolders

- [`src/`](src/AGENTS.md) — Maven source root of `dragon-rider-store-titan-vault`. Standard layout: `main/` ships in the jar, `test/` is test-only.
