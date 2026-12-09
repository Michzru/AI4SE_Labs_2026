# dragon-rider-strategy-oracle-brew/ — AGENTS.md

[root](../AGENTS.md) / **dragon-rider-strategy-oracle-brew**

> Path: `dragon-rider-strategy-oracle-brew/` · Module: [`dragon-rider-strategy-oracle-brew`](AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

`ToggleDoctrine` that delegates the toggle decision to a Drools ("OracleBrew" = Drools) rule session; rules are supplied as DRL files or a KIE base.

## Key facts

- **Tech:** drools-core, drools-compiler.
- **Depends on (internal):** dragon-rider-core
- **Start reading at:** `src/main/java/org/dragonrider/oraclebrew/DragonRiderOracleBrewToggleDoctrine.java`
- **Artifact:** `org.dragon-rider:dragon-rider-strategy-oracle-brew:1.8.3` (jar)

## Build & test

Run from the repository root (Java 8, Maven):

```bash
mvn -pl dragon-rider-strategy-oracle-brew -am install -DskipTests   # build with its dependencies
```

```bash
mvn -pl dragon-rider-strategy-oracle-brew test                       # unit tests (excludes *IT)
```

```bash
mvn -pl dragon-rider-strategy-oracle-brew verify                     # unit + integration (*IT) tests
```

## Files

| File | Kind | Description |
|---|---|---|
| `pom.xml` | file | Maven POM. |

## Subfolders

- [`src/`](src/AGENTS.md) — Maven source root of `dragon-rider-strategy-oracle-brew`. Standard layout: `main/` ships in the jar, `test/` is test-only.
