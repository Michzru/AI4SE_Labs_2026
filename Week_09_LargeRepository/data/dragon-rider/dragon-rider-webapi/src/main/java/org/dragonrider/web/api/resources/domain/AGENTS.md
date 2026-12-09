# domain/ — AGENTS.md

[root](../../../../../../../../../../AGENTS.md) / [dragon-rider-webapi](../../../../../../../../../AGENTS.md) / [src](../../../../../../../../AGENTS.md) / [main](../../../../../../../AGENTS.md) / [java](../../../../../../AGENTS.md) / [org](../../../../../AGENTS.md) / [dragonrider](../../../../AGENTS.md) / [web](../../../AGENTS.md) / [api](../../AGENTS.md) / [resources](../AGENTS.md) / **domain**

> Path: `dragon-rider-webapi/src/main/java/org/dragonrider/web/api/resources/domain/` · Module: [`dragon-rider-webapi`](../../../../../../../../../AGENTS.md) · Package: `org.dragonrider.web.api.resources.domain`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

API DTOs (`*ApiBean`) serialized as JSON request/response bodies.

## Files

| File | Kind | Description |
|---|---|---|
| `AuthorizationsManagerApiBean.java` | class |  |
| `BarChartApiBean.java` | class | Representation of a barchart for the API. |
| `BarSeriesApiBean.java` | class | Target bean to display a bar series. |
| `CacheApiBean.java` | class | Information of Cache. |
| `DragonRiderStatusApiBean.java` | class | API Bean to represent dragonrider. |
| `EventRepositoryApiBean.java` | class | Bean to represent the event repository. |
| `FeatureApiBean.java` | class | Representation of a feature within Web API. |
| `FeatureMonitoringApiBean.java` | class | Bean of target monitoring. |
| `GroupApiBean.java` | class | Class representing a group. |
| `GroupDescApiBean.java` | class | Class representing a group. |
| `PieChartApiBean.java` | class | Representation of a pieChart. |
| `PieSectorApiBean.java` | class | Target bean to display a pie sector. |
| `PropertyApiBean.java` | class | Abstract representation of `Property` as webbean. |
| `PropertyStoreApiBean.java` | class | List available Properties |
| `RelicVaultApiBean.java` | class | Representation of the store. |
| `ToggleDoctrineApiBean.java` | class | Bean for flipping strategy |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
