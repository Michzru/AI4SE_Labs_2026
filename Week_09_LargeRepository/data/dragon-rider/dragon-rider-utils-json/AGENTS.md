# dragon-rider-utils-json/ — AGENTS.md

[root](../AGENTS.md) / **dragon-rider-utils-json**

> Path: `dragon-rider-utils-json/` · Module: [`dragon-rider-utils-json`](AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Jackson-based JSON (un)marshalling of `Feature`, `Property` and `Event`, and `Mapper` implementations that convert them to/from JSON strings - used by key/value and document stores.

## Key facts

- **Tech:** jackson-databind 2.10.
- **Depends on (internal):** dragon-rider-core
- **Start reading at:** `src/main/java/org/dragonrider/utils/json/FeatureJsonParser.java`
- **Artifact:** `org.dragon-rider:dragon-rider-utils-json:1.8.3` (jar)

## Build & test

Run from the repository root (Java 8, Maven):

```bash
mvn -pl dragon-rider-utils-json -am install -DskipTests   # build with its dependencies
```

```bash
mvn -pl dragon-rider-utils-json test                       # unit tests (excludes *IT)
```

```bash
mvn -pl dragon-rider-utils-json verify                     # unit + integration (*IT) tests
```

## Rules and gotchas

- The JSON shape must stay compatible with `dragon-rider-core`'s `Feature.toJson()`/`JsonUtils` output.

## Files

| File | Kind | Description |
|---|---|---|
| `pom.xml` | file | Maven POM. |

## Subfolders

- [`src/`](src/AGENTS.md) — Maven source root of `dragon-rider-utils-json`. Standard layout: `main/` ships in the jar, `test/` is test-only.
