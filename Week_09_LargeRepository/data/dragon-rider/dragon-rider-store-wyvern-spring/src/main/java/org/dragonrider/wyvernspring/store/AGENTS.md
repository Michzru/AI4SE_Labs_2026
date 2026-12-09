# store/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-wyvern-spring](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [wyvernspring](../AGENTS.md) / **store**

> Path: `dragon-rider-store-wyvern-spring/src/main/java/org/dragonrider/wyvernspring/store/` · Module: [`dragon-rider-store-wyvern-spring`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.wyvernspring.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend implementations of the DragonRider SPIs for Elasticsearch (via Jest HTTP client): `EventRepositoryWyvernSpring`, `PropertyStoreWyvernSpring`, `RelicVaultWyvernSpring`.

## Files

| File | Kind | Description |
|---|---|---|
| `EventRepositoryWyvernSpring.java` | class | (extends `AbstractEventRepository`) |
| `PropertyStoreWyvernSpring.java` | class | (extends `AbstractPropertyStore`) |
| `RelicVaultWyvernSpring.java` | class | Implementation of the `RelicVault` to work WyvernSpringSearch storage DB. (extends `AbstractRelicVault`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
