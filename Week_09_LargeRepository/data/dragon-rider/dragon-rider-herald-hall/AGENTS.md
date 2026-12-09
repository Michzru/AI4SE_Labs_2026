# dragon-rider-herald-hall/ — AGENTS.md

[root](../AGENTS.md) / **dragon-rider-herald-hall**

> Path: `dragon-rider-herald-hall/` · Module: [`dragon-rider-herald-hall`](AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Interactive command-line shell ("HeraldHall" = CLI) to connect to a configured DragonRider environment and list/enable/disable features and properties. README.md shows `mvn clean compile exec:java` and the `connect` command.

## Key facts

- **Tech:** commons-cli for argument parsing, jansi for ANSI colours, logback.
- **Depends on (internal):** dragon-rider-core
- **Start reading at:** `src/main/java/org/dragonrider/heraldhall/MainHeraldHall.java`
- **Artifact:** `org.dragon-rider:dragon-rider-herald-hall:1.8.3` (jar)

## Build & test

Run from the repository root (Java 8, Maven):

```bash
mvn -pl dragon-rider-herald-hall -am install -DskipTests   # build with its dependencies
```

```bash
mvn -pl dragon-rider-herald-hall test                       # unit tests (excludes *IT)
```

```bash
mvn -pl dragon-rider-herald-hall verify                     # unit + integration (*IT) tests
```

## Rules and gotchas

- `README.md` documents usage/configuration; keep it in sync when changing public behaviour.
- Environments are declared in `src/test/resources/dragon-rider-herald-hall-config.xml` for tests.

## Files

| File | Kind | Description |
|---|---|---|
| `README.md` | file | Human documentation for this module - read it first. |
| `pom.xml` | file | Maven POM. |

## Subfolders

- [`src/`](src/AGENTS.md) — Maven source root of `dragon-rider-herald-hall`. Standard layout: `main/` ships in the jar, `test/` is test-only.
