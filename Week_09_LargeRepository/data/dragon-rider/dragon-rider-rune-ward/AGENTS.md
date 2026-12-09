# dragon-rider-rune-ward/ — AGENTS.md

[root](../AGENTS.md) / **dragon-rider-rune-ward**

> Path: `dragon-rider-rune-ward/` · Module: [`dragon-rider-rune-ward`](AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Spring AOP integration: the `@Flip` annotation and `FeatureAdvisor` interceptor that route a method call to an alternative bean when a feature is on, `@DRAGONRIDERFeature`/`@DRAGONRIDERProperty` field injection, a custom Spring XML namespace and a property placeholder configurer.

## Key facts

- **Tech:** Spring 4.3 (context, AOP), aopalliance, cglib for class proxies.
- **Depends on (internal):** dragon-rider-core
- **Start reading at:** `src/main/java/org/dragonrider/runeward/FeatureAdvisor.java`
- **Artifact:** `org.dragon-rider:dragon-rider-rune-ward:1.8.3` (jar)

## Build & test

Run from the repository root (Java 8, Maven):

```bash
mvn -pl dragon-rider-rune-ward -am install -DskipTests   # build with its dependencies
```

```bash
mvn -pl dragon-rider-rune-ward test                       # unit tests (excludes *IT)
```

```bash
mvn -pl dragon-rider-rune-ward verify                     # unit + integration (*IT) tests
```

## Rules and gotchas

- `META-INF/spring.handlers` still maps the namespace to `org.dragon-rider.spring.namespace.DragonRiderNameSpaceHandler` (hyphenated, not a valid Java package); the real class is `org.dragonrider.spring.namespace.DragonRiderNameSpaceHandler`.

## Files

| File | Kind | Description |
|---|---|---|
| `.gitignore` | file | Ignores `/bin` and `/target`. |
| `pom.xml` | file | Maven POM. |

## Subfolders

- [`src/`](src/AGENTS.md) — Maven source root of `dragon-rider-rune-ward`. Standard layout: `main/` ships in the jar, `test/` is test-only.
