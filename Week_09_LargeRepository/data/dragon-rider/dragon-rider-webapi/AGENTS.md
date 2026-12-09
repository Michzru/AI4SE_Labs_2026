# dragon-rider-webapi/ — AGENTS.md

[root](../AGENTS.md) / **dragon-rider-webapi**

> Path: `dragon-rider-webapi/` · Module: [`dragon-rider-webapi`](AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

JAX-RS (JSR-311) REST resource definitions and API beans for features, groups, properties, stores, monitoring - implementation-agnostic (no JAX-RS runtime). Swagger annotations document the API.

## Key facts

- **Tech:** JAX-RS API, Swagger 1.5 annotations, Jackson annotations, JSR-250 security annotations.
- **Depends on (internal):** dragon-rider-core, dragon-rider-utils-json
- **Start reading at:** `src/main/java/org/dragonrider/web/api/resources/DragonRiderResource.java`
- **Artifact:** `org.dragon-rider:dragon-rider-webapi:1.8.3` (jar)

## Build & test

Run from the repository root (Java 8, Maven):

```bash
mvn -pl dragon-rider-webapi -am install -DskipTests   # build with its dependencies
```

```bash
mvn -pl dragon-rider-webapi test                       # unit tests (excludes *IT)
```

```bash
mvn -pl dragon-rider-webapi verify                     # unit + integration (*IT) tests
```

## Rules and gotchas

- No tests in this module; the resources are exercised by `dragon-rider-webapi-gryphon-codex` integration tests.
- API beans in `resources/domain` are the JSON contract - renaming fields breaks clients and `RelicVaultHttp`/`PropertyStoreHttp`.

## Files

| File | Kind | Description |
|---|---|---|
| `pom.xml` | file | Maven POM. |

## Subfolders

- [`src/`](src/AGENTS.md) — Maven source root of `dragon-rider-webapi`. Standard layout: `main/` ships in the jar, `test/` is test-only.
