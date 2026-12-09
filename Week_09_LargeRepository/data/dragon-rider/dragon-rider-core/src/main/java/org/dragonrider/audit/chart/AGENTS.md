# chart/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [audit](../AGENTS.md) / **chart**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/audit/chart/` · Module: [`dragon-rider-core`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.audit.chart`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Serializable chart beans (bar, pie, time series) computed from audit events for the web console and REST monitoring endpoints.

## Files

| File | Kind | Description |
|---|---|---|
| `AbstractChart.java` | abstract class | SuperClass to produce some graphics. (implements `Serializable`) |
| `BarChart.java` | class | Bean representing a histogram graph. (extends `AbstractChart`) |
| `PieChart.java` | class | Bean representing a pie chart. (extends `AbstractChart`; implements `Serializable`) |
| `Serie.java` | class | Chart item. (implements `Serializable`) |
| `TimeSeriesChart.java` | class | Information for timeSerie. (extends `AbstractChart`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
