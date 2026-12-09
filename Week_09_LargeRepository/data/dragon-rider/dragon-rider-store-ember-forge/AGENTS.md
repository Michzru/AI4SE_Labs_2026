# dragon-rider-store-ember-forge/ — AGENTS.md

[root](../AGENTS.md) / **dragon-rider-store-ember-forge**

> Path: `dragon-rider-store-ember-forge/` · Module: [`dragon-rider-store-ember-forge`](AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Store module: persists DragonRider data in **Apache Ignite (via JCache)**. Implements: RelicVault, PropertyStore, cache manager - thin subclasses of the rune-coffer (JCache) store.

## Key facts

- **Codename:** `ember-forge` = Apache Ignite (via JCache)
- **Backend libraries:** ignite-core
- **Depends on (internal):** dragon-rider-core (SPIs and abstract base classes); dragon-rider-test for tests
- **Artifact:** `org.dragon-rider:dragon-rider-store-ember-forge:1.8.3` (jar)

## Build & test

Run from the repository root (Java 8, Maven):

```bash
mvn -pl dragon-rider-store-ember-forge -am install -DskipTests   # build with its dependencies
```

```bash
mvn -pl dragon-rider-store-ember-forge test                       # unit tests (excludes *IT)
```

```bash
mvn -pl dragon-rider-store-ember-forge verify                     # unit + integration (*IT) tests
```

## Rules and gotchas

- Almost all logic is inherited from `dragon-rider-store-rune-coffer`; fix shared bugs there.
- Implementations extend `AbstractRelicVault` / `AbstractPropertyStore` / `AbstractEventRepository` from core and must honour the contracts in `RelicVault`, `PropertyStore`, `EventRepository` (throw `FeatureNotFoundException` etc. from `org.dragonrider.exception`).
- Tests must pass the shared suites in `dragon-rider-test`; a backend-specific behaviour difference is a bug in the store, not a reason to override the shared test.
- Tests needing a real server are named `*IT`; unit tests use an embedded/in-memory/mock backend where one exists.

## Files

| File | Kind | Description |
|---|---|---|
| `pom.xml` | file | Maven POM. |

## Subfolders

- [`src/`](src/AGENTS.md) — Maven source root of `dragon-rider-store-ember-forge`. Standard layout: `main/` ships in the jar, `test/` is test-only.
