# audit/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **audit**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/audit/` · Module: [`dragon-rider-core`](../../../../../../AGENTS.md) · Package: `org.dragonrider.audit`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Audit trail: the `Event` model, `EventBuilder`, and the asynchronous publisher (`EventPublisher` -> thread pool -> `EventWorker` -> `EventRepository`). Used when `DragonRider.audit(true)`.

## Files

| File | Kind | Description |
|---|---|---|
| `Event.java` | class | Audit information relevant to features. (implements `Serializable`, `Comparable`) |
| `EventBuilder.java` | class |  |
| `EventConstants.java` | class | Constant for Events. |
| `EventPublisher.java` | class | Default implementation of repository. |
| `EventQueryDefinition.java` | class | Sample Query into Event Repository. (implements `Serializable`) |
| `EventRejectedExecutionHandler.java` | class | Handle Rejects when publishing event. (implements `RejectedExecutionHandler`) |
| `EventSeries.java` | class | Proposal of data structure to store a set of events. (extends `TreeSet`) |
| `EventWorker.java` | class | Worker to save `Event` into `EventRepository` asynchronously. (implements `Callable`) |
| `MutableHitCount.java` | class | Utility class to perform some computation. |
| `PublisherThreadFactory.java` | class | Proposition of creation of new theards to enforce thread names.* (implements `ThreadFactory`) |
| `package-info.java` | package docs | Package Javadoc. |

## Subfolders

- [`chart/`](chart/AGENTS.md) — Serializable chart beans (bar, pie, time series) computed from audit events for the web console and REST monitoring endpoints.
- [`proxy/`](proxy/AGENTS.md) — Decorators that wrap a `RelicVault` / `PropertyStore` and publish an audit `Event` for each write operation.
- [`repository/`](repository/AGENTS.md) — `EventRepository` SPI for persisting audit events, its abstract base, the in-memory implementation and the JDBC one (`SettlementLedger`).

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
