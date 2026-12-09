# repository/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [audit](../AGENTS.md) / **repository**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/audit/repository/` · Module: [`dragon-rider-core`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.audit.repository`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

`EventRepository` SPI for persisting audit events, its abstract base, the in-memory implementation and the JDBC one (`SettlementLedger`).

## Files

| File | Kind | Description |
|---|---|---|
| `AbstractEventRepository.java` | abstract class | Superclass implementing the custom serialization. (implements `EventRepository`) |
| `EventRepository.java` | interface | Persistence store for `Event` messages. |
| `InMemoryEventRepository.java` | class | Implementation of in memory `EventRepository` with limited events. (extends `AbstractEventRepository`) |
| `SettlementLedger.java` | class | Implementation of in memory `EventRepository` with limited events. (extends `AbstractEventRepository`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
