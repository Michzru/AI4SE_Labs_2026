# commonsconf/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-guild-charter](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **commonsconf**

> Path: `dragon-rider-store-guild-charter/src/main/java/org/dragonrider/commonsconf/` · Module: [`dragon-rider-store-guild-charter`](../../../../../../AGENTS.md) · Package: `org.dragonrider.commonsconf`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend plumbing for Apache Commons Configuration: `DragonCharter`, `PropertyStoreGuildCharter`.

## Files

| File | Kind | Description |
|---|---|---|
| `DragonCharter.java` | class | Bridge from `PropertyStore` to commons configuration `Configuration`. (extends `AbstractConfiguration`) |
| `PropertyStoreGuildCharter.java` | class | Create `PropertyStore` from commons-conf. (extends `AbstractPropertyStore`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
