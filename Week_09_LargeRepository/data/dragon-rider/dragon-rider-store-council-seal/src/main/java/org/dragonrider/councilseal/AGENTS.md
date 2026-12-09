# councilseal/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-council-seal](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **councilseal**

> Path: `dragon-rider-store-council-seal/src/main/java/org/dragonrider/councilseal/` · Module: [`dragon-rider-store-council-seal`](../../../../../../AGENTS.md) · Package: `org.dragonrider.councilseal`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend plumbing for Consul key/value store: `CouncilSealConnection`, `CouncilSealConstants`.

## Files

| File | Kind | Description |
|---|---|---|
| `CouncilSealConnection.java` | class | Wrapping connection to councilseal to use it in different classes. (implements `KeyValueDriver`) |
| `CouncilSealConstants.java` | class | Set of keys to register dragonrider into Consul registry. |
| `package-info.java` | package docs | Package Javadoc. |

## Subfolders

- [`store/`](store/AGENTS.md) — Backend implementations of the DragonRider SPIs for Consul key/value store: `PropertyStoreCouncilSeal`, `RelicVaultCouncilSeal`.

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
