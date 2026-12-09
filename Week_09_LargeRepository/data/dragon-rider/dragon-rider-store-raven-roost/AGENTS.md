# dragon-rider-store-raven-roost/ — AGENTS.md

[root](../AGENTS.md) / **dragon-rider-store-raven-roost**

> Path: `dragon-rider-store-raven-roost/` · Module: [`dragon-rider-store-raven-roost`](AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Store module: persists DragonRider data in **Ehcache 2 (with optional Terracotta clustering)**. Implements: RelicVault, PropertyStore, EventRepository, and a cache-aside `DRAGONRIDERCacheManager`.

## Key facts

- **Codename:** `raven-roost` = Ehcache 2 (with optional Terracotta clustering)
- **Backend libraries:** ehcache; terracotta-toolkit in tests
- **Depends on (internal):** dragon-rider-core (SPIs and abstract base classes); dragon-rider-test for tests
- **Artifact:** `org.dragon-rider:dragon-rider-store-raven-roost:1.8.3` (jar)

## Build & test

Run from the repository root (Java 8, Maven):

```bash
mvn -pl dragon-rider-store-raven-roost -am install -DskipTests   # build with its dependencies
```

```bash
mvn -pl dragon-rider-store-raven-roost test                       # unit tests (excludes *IT)
```

```bash
mvn -pl dragon-rider-store-raven-roost verify                     # unit + integration (*IT) tests
```

## Rules and gotchas

- Implementations extend `AbstractRelicVault` / `AbstractPropertyStore` / `AbstractEventRepository` from core and must honour the contracts in `RelicVault`, `PropertyStore`, `EventRepository` (throw `FeatureNotFoundException` etc. from `org.dragonrider.exception`).
- Tests must pass the shared suites in `dragon-rider-test`; a backend-specific behaviour difference is a bug in the store, not a reason to override the shared test.
- Tests needing a real server are named `*IT`; unit tests use an embedded/in-memory/mock backend where one exists.

## Files

| File | Kind | Description |
|---|---|---|
| `.gitignore` | file | Ignores `/bin` and `/target`. |
| `pom.xml` | file | Maven POM. |

## Subfolders

- [`src/`](src/AGENTS.md) — Maven source root of `dragon-rider-store-raven-roost`. Standard layout: `main/` ships in the jar, `test/` is test-only.
