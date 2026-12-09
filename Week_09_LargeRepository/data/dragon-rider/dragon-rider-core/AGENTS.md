# dragon-rider-core/ — AGENTS.md

[root](../AGENTS.md) / **dragon-rider-core**

> Path: `dragon-rider-core/` · Module: [`dragon-rider-core`](AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

The library itself: the `DragonRider` facade, the `Feature`/`Property` model, the store SPI (`RelicVault`, `PropertyStore`, `EventRepository`), in-memory and JDBC reference stores, toggle strategies, audit, cache proxy and XML configuration parser.

## Key facts

- **Tech:** Plain Java 8, no runtime dependencies (JSON is hand-written in `utils/JsonUtils`). Tests use JUnit 4, HSQLDB, commons-dbcp, Mockito, spring-jdbc.
- **Depends on (internal):** none (every other module depends on this one)
- **Start reading at:** `src/main/java/org/dragonrider/DragonRider.java`
- **Artifact:** `org.dragon-rider:dragon-rider-core:1.8.3` (jar)

## Build & test

Run from the repository root (Java 8, Maven):

```bash
mvn -pl dragon-rider-core -am install -DskipTests   # build with its dependencies
```

```bash
mvn -pl dragon-rider-core test                       # unit tests (excludes *IT)
```

```bash
mvn -pl dragon-rider-core verify                     # unit + integration (*IT) tests
```

## Rules and gotchas

- Keep core free of third-party runtime dependencies; anything needing a library belongs in its own module.
- Changing an SPI interface (`RelicVault`, `PropertyStore`, `EventRepository`, `ToggleDoctrine`, `DRAGONRIDERCacheManager`) breaks every store module - grep for implementors before editing.
- XSDs in `src/main/resources` define the XML config format; add a new versioned XSD rather than editing an old one.

## Files

| File | Kind | Description |
|---|---|---|
| `.gitignore` | file | Ignores `/bin` and `/target`. |
| `pom.xml` | file | Maven POM. |

## Subfolders

- [`src/`](src/AGENTS.md) — Maven source root of `dragon-rider-core`. Standard layout: `main/` ships in the jar, `test/` is test-only.
