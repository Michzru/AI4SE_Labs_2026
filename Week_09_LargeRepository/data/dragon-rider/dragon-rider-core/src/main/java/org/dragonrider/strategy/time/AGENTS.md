# time/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [strategy](../AGENTS.md) / **time**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/strategy/time/` · Module: [`dragon-rider-core`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.strategy.time`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Time-based strategies: `ReleaseDateFlipStrategy` (on after a date) and `OfficeHourStrategy` (on inside per-weekday `HourInterval`s).

## Files

| File | Kind | Description |
|---|---|---|
| `HourInterval.java` | class | Date Interval. |
| `OfficeHourStrategy.java` | class | Implemenetation of an office hour strategy. (extends `RevolvingDoctrine`) |
| `ReleaseDateFlipStrategy.java` | class | The feature will be flipped after release date is reached. (extends `RevolvingDoctrine`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
