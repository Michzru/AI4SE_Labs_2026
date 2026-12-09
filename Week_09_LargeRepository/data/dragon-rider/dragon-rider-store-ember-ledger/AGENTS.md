# dragon-rider-store-ember-ledger/ — AGENTS.md

[root](../AGENTS.md) / **dragon-rider-store-ember-ledger**

> Path: `dragon-rider-store-ember-ledger/` · Module: [`dragon-rider-store-ember-ledger`](AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Store module: persists DragonRider data in **Netflix Archaius dynamic configuration**. Implements: PropertyStore (extends the guild-charter commons-configuration store) and a `PolledConfigurationSource` exposing DragonRider properties to Archaius.

## Key facts

- **Codename:** `ember-ledger` = Netflix Archaius dynamic configuration
- **Backend libraries:** archaius-core
- **Depends on (internal):** dragon-rider-core (SPIs and abstract base classes); dragon-rider-test for tests
- **Artifact:** `org.dragon-rider:dragon-rider-store-ember-ledger:1.8.3` (jar)

## Build & test

Run from the repository root (Java 8, Maven):

```bash
mvn -pl dragon-rider-store-ember-ledger -am install -DskipTests   # build with its dependencies
```

```bash
mvn -pl dragon-rider-store-ember-ledger test                       # unit tests (excludes *IT)
```

```bash
mvn -pl dragon-rider-store-ember-ledger verify                     # unit + integration (*IT) tests
```

## Rules and gotchas

- Builds on `dragon-rider-store-guild-charter` (`PropertyStoreEmberLedger extends PropertyStoreGuildCharter`).
- Implementations extend `AbstractRelicVault` / `AbstractPropertyStore` / `AbstractEventRepository` from core and must honour the contracts in `RelicVault`, `PropertyStore`, `EventRepository` (throw `FeatureNotFoundException` etc. from `org.dragonrider.exception`).
- Tests must pass the shared suites in `dragon-rider-test`; a backend-specific behaviour difference is a bug in the store, not a reason to override the shared test.
- Tests needing a real server are named `*IT`; unit tests use an embedded/in-memory/mock backend where one exists.

## Files

| File | Kind | Description |
|---|---|---|
| `pom.xml` | file | Maven POM. |

## Subfolders

- [`src/`](src/AGENTS.md) — Maven source root of `dragon-rider-store-ember-ledger`. Standard layout: `main/` ships in the jar, `test/` is test-only.
