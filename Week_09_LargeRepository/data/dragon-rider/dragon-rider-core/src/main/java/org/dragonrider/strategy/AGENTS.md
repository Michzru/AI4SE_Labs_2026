# strategy/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **strategy**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/strategy/` · Module: [`dragon-rider-core`](../../../../../../AGENTS.md) · Package: `org.dragonrider.strategy`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Built-in `ToggleDoctrine` implementations. `RevolvingDoctrine` is the base class to extend for new strategies; others include white/black-list by client host, server host filter, weighted random (`PonderationStrategy`) and `DarkLaunchStrategy`.

## Files

| File | Kind | Description |
|---|---|---|
| `BlackListStrategy.java` | class | BLOCK acces for defined list of Clients. (extends `ClientFilterStrategy`) |
| `ClientFilterStrategy.java` | class | This strategy will check hostName and flipped only if it's contained in expected list. (extends `RevolvingDoctrine`) |
| `DarkLaunchStrategy.java` | class | The Dark Launch devops pattern is the capacity for a system to enable a new feature for a subset of incoming requests and measure if the new... (extends `PonderationStrategy`) |
| `PonderationStrategy.java` | class | This strategy will flip feature as soon as the release date is reached. (extends `RevolvingDoctrine`; implements `Serializable`) |
| `RevolvingDoctrine.java` | abstract class | Super class for `ToggleDoctrine` implementation with utilities. (implements `ToggleDoctrine`) |
| `ServerFilterStrategy.java` | class | This strategy will check hostName and flipped only if it's contained in expected list. (extends `RevolvingDoctrine`) |
| `WhiteListStrategy.java` | class | OPEN ACCES to listed client hostname. (extends `ClientFilterStrategy`) |
| `package-info.java` | package docs | Package Javadoc. |

## Subfolders

- [`el/`](el/AGENTS.md) — Boolean-expression strategy: a feature is on when an expression over other feature ids (e.g.
- [`time/`](time/AGENTS.md) — Time-based strategies: `ReleaseDateFlipStrategy` (on after a date) and `OfficeHourStrategy` (on inside per-weekday `HourInterval`s).

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
