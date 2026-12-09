# dragon-rider-webapi-gryphon-codex/ — AGENTS.md

[root](../AGENTS.md) / **dragon-rider-webapi-gryphon-codex**

> Path: `dragon-rider-webapi-gryphon-codex/` · Module: [`dragon-rider-webapi-gryphon-codex`](AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Jersey 2 ("GryphonCodex" = Jersey) runtime for the REST API: a `ResourceConfig` application, API-key and role-based security filters, and HTTP client stores (`RelicVaultHttp`, `PropertyStoreHttp`) that let one application use a remote DragonRider over REST.

## Key facts

- **Tech:** Jersey 2.22, Grizzly (tests), Jackson JAX-RS provider, Swagger-jersey2.
- **Depends on (internal):** dragon-rider-webapi
- **Start reading at:** `src/main/java/org/dragonrider/web/api/DragonRiderApiApplicationGryphonCodex.java`
- **Artifact:** `org.dragon-rider:dragon-rider-webapi-gryphon-codex:1.8.3` (jar)

## Build & test

Run from the repository root (Java 8, Maven):

```bash
mvn -pl dragon-rider-webapi-gryphon-codex -am install -DskipTests   # build with its dependencies
```

```bash
mvn -pl dragon-rider-webapi-gryphon-codex test                       # unit tests (excludes *IT)
```

```bash
mvn -pl dragon-rider-webapi-gryphon-codex verify                     # unit + integration (*IT) tests
```

## Rules and gotchas

- `*TestIT` classes start embedded Grizzly/JerseyTest servers; they run only in the integration-test phase.

## Files

| File | Kind | Description |
|---|---|---|
| `pom.xml` | file | Maven POM. |

## Subfolders

- [`src/`](src/AGENTS.md) — Maven source root of `dragon-rider-webapi-gryphon-codex`. Standard layout: `main/` ships in the jar, `test/` is test-only.
