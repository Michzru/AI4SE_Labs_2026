# dragon-rider-security-spring/ — AGENTS.md

[root](../AGENTS.md) / **dragon-rider-security-spring**

> Path: `dragon-rider-security-spring/` · Module: [`dragon-rider-security-spring`](AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

`AuthorizationsManager` implementation backed by Spring Security: user roles are read from the Spring `SecurityContextHolder` to decide whether a feature with role restrictions is granted.

## Key facts

- **Tech:** Spring Security 4.1 (core, web, config).
- **Depends on (internal):** dragon-rider-core
- **Start reading at:** `src/main/java/org/dragonrider/security/SpringSecurityAuthorisationManager.java`
- **Artifact:** `org.dragon-rider:dragon-rider-security-spring:1.8.3` (jar)

## Build & test

Run from the repository root (Java 8, Maven):

```bash
mvn -pl dragon-rider-security-spring -am install -DskipTests   # build with its dependencies
```

```bash
mvn -pl dragon-rider-security-spring test                       # unit tests (excludes *IT)
```

```bash
mvn -pl dragon-rider-security-spring verify                     # unit + integration (*IT) tests
```

## Files

| File | Kind | Description |
|---|---|---|
| `pom.xml` | file | Maven POM. |

## Subfolders

- [`src/`](src/AGENTS.md) — Maven source root of `dragon-rider-security-spring`. Standard layout: `main/` ships in the jar, `test/` is test-only.
