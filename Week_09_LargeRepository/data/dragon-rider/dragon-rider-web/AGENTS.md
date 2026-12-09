# dragon-rider-web/ — AGENTS.md

[root](../AGENTS.md) / **dragon-rider-web**

> Path: `dragon-rider-web/` · Module: [`dragon-rider-web`](AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Embedded web administration console (servlet + Thymeleaf views + static assets) and JSP taglib / Thymeleaf dialect for conditionally rendering page fragments based on feature state.

## Key facts

- **Tech:** Servlet 2.5/3, Thymeleaf, JSTL/JSP taglibs, commons-fileupload; front end is jQuery, Bootstrap, jqPlot, DataTables (vendored, minified).
- **Depends on (internal):** dragon-rider-core
- **Start reading at:** `src/main/java/org/dragonrider/web/DragonRiderDispatcherServlet.java`
- **Artifact:** `org.dragon-rider:dragon-rider-web:1.8.3` (jar)

## Build & test

Run from the repository root (Java 8, Maven):

```bash
mvn -pl dragon-rider-web -am install -DskipTests   # build with its dependencies
```

```bash
mvn -pl dragon-rider-web test                       # unit tests (excludes *IT)
```

```bash
mvn -pl dragon-rider-web verify                     # unit + integration (*IT) tests
```

## Rules and gotchas

- Static vendor files under `src/main/resources/static` are third-party minified code - do not hand-edit; replace whole files when upgrading.
- UI strings live in `dragon-rider-messages*.properties`; add a key to every locale file.

## Files

| File | Kind | Description |
|---|---|---|
| `pom.xml` | file | Maven POM. |

## Subfolders

- [`src/`](src/AGENTS.md) — Maven source root of `dragon-rider-web`. Standard layout: `main/` ships in the jar, `test/` is test-only.
