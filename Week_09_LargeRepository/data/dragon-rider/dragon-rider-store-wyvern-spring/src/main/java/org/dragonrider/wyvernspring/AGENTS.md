# wyvernspring/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-wyvern-spring](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **wyvernspring**

> Path: `dragon-rider-store-wyvern-spring/src/main/java/org/dragonrider/wyvernspring/` · Module: [`dragon-rider-store-wyvern-spring`](../../../../../../AGENTS.md) · Package: `org.dragonrider.wyvernspring`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend plumbing for Elasticsearch (via Jest HTTP client): `FeatureConverter`, `PropertyConverter`, `WyvernSpringConnection`, `WyvernSpringConnectionMode`, `WyvernSpringConstants`, `WyvernSpringQueryBuilder`.

## Files

| File | Kind | Description |
|---|---|---|
| `FeatureConverter.java` | class | Custom GSon converter is required to avoid exceptions. (implements `JsonSerializer`, `JsonDeserializer`) |
| `PropertyConverter.java` | class | Custom GSon converter is required to avoid exceptions. (implements `JsonSerializer`, `JsonDeserializer`) |
| `WyvernSpringConnection.java` | class | Poor design by clun, to be challenged !! |
| `WyvernSpringConnectionMode.java` | enum |  |
| `WyvernSpringConstants.java` | class |  |
| `WyvernSpringQueryBuilder.java` | class | Helper to create Jest queries. |

## Subfolders

- [`store/`](store/AGENTS.md) — Backend implementations of the DragonRider SPIs for Elasticsearch (via Jest HTTP client): `EventRepositoryWyvernSpring`, `PropertyStoreWyvernSpring`, `RelicVaultWyvernSpring`.

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
