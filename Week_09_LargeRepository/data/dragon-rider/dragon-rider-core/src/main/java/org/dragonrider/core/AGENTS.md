# core/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **core**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/core/` · Module: [`dragon-rider-core`](../../../../../../AGENTS.md) · Package: `org.dragonrider.core`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Domain model and main SPIs: `Feature` (uid, enable flag, group, roles, strategy, custom properties), `RelicVault` (feature store contract), `ToggleDoctrine` (strategy contract: `init`, `evaluate`), and `ToggleContext` (per-call evaluation parameters).

## Files

| File | Kind | Description |
|---|---|---|
| `Feature.java` | class | Represents a feature flag identified by an unique identifier. (implements `Serializable`) |
| `RelicVault.java` | interface | Repository to persist `Feature`(s) |
| `ToggleContext.java` | class | Pojo holding an execution context to perform `ToggleDoctrine` evaluations. |
| `ToggleDoctrine.java` | interface | Each feature should implement the flipping strategy. (extends `Serializable`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
