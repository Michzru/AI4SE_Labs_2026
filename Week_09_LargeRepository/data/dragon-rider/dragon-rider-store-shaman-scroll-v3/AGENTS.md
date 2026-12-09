# dragon-rider-store-shaman-scroll-v3/ — AGENTS.md

[root](../AGENTS.md) / **dragon-rider-store-shaman-scroll-v3**

> Path: `dragon-rider-store-shaman-scroll-v3/` · Module: [`dragon-rider-store-shaman-scroll-v3`](AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Store module: persists DragonRider data in **MongoDB (Java driver 3.x)**. Implements: RelicVault, PropertyStore, EventRepository with `Document` mappers.

## Key facts

- **Codename:** `shaman-scroll-v3` = MongoDB (Java driver 3.x)
- **Backend libraries:** mongo-java-driver (provided scope), fongo in tests
- **Depends on (internal):** dragon-rider-core (SPIs and abstract base classes); dragon-rider-test for tests
- **Artifact:** `org.dragon-rider:dragon-rider-store-shaman-scroll-v3:1.8.3` (jar)

## Build & test

Run from the repository root (Java 8, Maven):

```bash
mvn -pl dragon-rider-store-shaman-scroll-v3 -am install -DskipTests   # build with its dependencies
```

```bash
mvn -pl dragon-rider-store-shaman-scroll-v3 test                       # unit tests (excludes *IT)
```

```bash
mvn -pl dragon-rider-store-shaman-scroll-v3 verify                     # unit + integration (*IT) tests
```

## Rules and gotchas

- The Mongo driver is `provided` scope - consumers must supply it. Unit tests use Fongo (in-memory Mongo).
- Implementations extend `AbstractRelicVault` / `AbstractPropertyStore` / `AbstractEventRepository` from core and must honour the contracts in `RelicVault`, `PropertyStore`, `EventRepository` (throw `FeatureNotFoundException` etc. from `org.dragonrider.exception`).
- Tests must pass the shared suites in `dragon-rider-test`; a backend-specific behaviour difference is a bug in the store, not a reason to override the shared test.
- Tests needing a real server are named `*IT`; unit tests use an embedded/in-memory/mock backend where one exists.

## Files

| File | Kind | Description |
|---|---|---|
| `.gitignore` | file | Ignores `/bin` and `/target`. |
| `pom.xml` | file | Maven POM. |

## Subfolders

- [`src/`](src/AGENTS.md) — Maven source root of `dragon-rider-store-shaman-scroll-v3`. Standard layout: `main/` ships in the jar, `test/` is test-only.
