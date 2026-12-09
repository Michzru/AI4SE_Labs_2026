# dragon-rider-test/ — AGENTS.md

[root](../AGENTS.md) / **dragon-rider-test**

> Path: `dragon-rider-test/` · Module: [`dragon-rider-test`](AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Reusable, store-agnostic test harness. Abstract JUnit classes (`RelicVaultTestSupport`, `PropertyStoreTestSupport`, `EventRepositoryTestSupport`, `AbstractCacheManagerJUnitTest`) that every store module extends so all backends are verified against the same dataset.

## Key facts

- **Tech:** JUnit 4 is a *compile* dependency here (the harness lives in `src/main`). logback for test logging.
- **Depends on (internal):** dragon-rider-core
- **Start reading at:** `src/main/java/org/dragonrider/test/store/RelicVaultTestSupport.java`
- **Artifact:** `org.dragon-rider:dragon-rider-test:1.8.3` (jar)

## Build & test

Run from the repository root (Java 8, Maven):

```bash
mvn -pl dragon-rider-test -am install -DskipTests   # build with its dependencies
```

```bash
mvn -pl dragon-rider-test test                       # unit tests (excludes *IT)
```

```bash
mvn -pl dragon-rider-test verify                     # unit + integration (*IT) tests
```

## Rules and gotchas

- Store modules import this with `<scope>test</scope>`.
- The expected dataset is `src/main/resources/test-dragon-rider-features.xml` plus constants in `TestsDragonRiderConstants`; each store's `src/test/resources/dragon-rider.xml` must stay consistent with it.
- Adding a test method to a `*TestSupport` class runs it against every store - make sure all backends can satisfy it.

## Files

| File | Kind | Description |
|---|---|---|
| `.gitignore` | file | Ignores `/bin` and `/target`. |
| `pom.xml` | file | Maven POM. |

## Subfolders

- [`src/`](src/AGENTS.md) — Maven source root of `dragon-rider-test`. Standard layout: `main/` ships in the jar, `test/` is test-only.
