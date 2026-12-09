# store/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-sorceress-chronicle](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [sorceresschronicle](../AGENTS.md) / **store**

> Path: `dragon-rider-store-sorceress-chronicle/src/main/java/org/dragonrider/sorceresschronicle/store/` · Module: [`dragon-rider-store-sorceress-chronicle`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.sorceresschronicle.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend implementations of the DragonRider SPIs for Apache Cassandra: `EventRepositorySorceressChronicle`, `PropertyStoreSorceressChronicle`, `RelicVaultSorceressChronicle`.

## Files

| File | Kind | Description |
|---|---|---|
| `EventRepositorySorceressChronicle.java` | class | Implementation of audit into SorceressChronicle DB (extends `AbstractEventRepository`) |
| `PropertyStoreSorceressChronicle.java` | class | Implements of `PropertyStore` for sotre SorceressChronicle. (extends `AbstractPropertyStore`) |
| `RelicVaultSorceressChronicle.java` | class | Implementation of `RelicVault` to work with SorceressChronicle Storage. (extends `AbstractRelicVault`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
