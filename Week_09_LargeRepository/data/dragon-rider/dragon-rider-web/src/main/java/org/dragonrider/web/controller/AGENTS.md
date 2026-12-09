# controller/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-web](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [web](../AGENTS.md) / **controller**

> Path: `dragon-rider-web/src/main/java/org/dragonrider/web/controller/` · Module: [`dragon-rider-web`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.web.controller`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

One controller per console page (home, features, properties, audit, time series, usage, settings, infos), an AJAX JSON `OperationsController`, static resources and 404.

## Files

| File | Kind | Description |
|---|---|---|
| `AbstractController.java` | abstract class | Display view. |
| `AdminConsoleController.java` | interface | Display view. |
| `AuditController.java` | class | Audit Controller to display audit information (extends `AbstractController`) |
| `FeatureUsageController.java` | class | Controller for main class (extends `AbstractController`) |
| `FeaturesController.java` | class | Controller for main class (extends `AbstractController`) |
| `HomeController.java` | class | Controller for main class (extends `AbstractController`) |
| `InfosController.java` | class | Controller for main class (extends `AbstractController`) |
| `NotFoundController.java` | class | Redirecto to 404 page (extends `AbstractController`) |
| `OperationsController.java` | class | Mini API to get informations through AJAX in JSON. (extends `AbstractController`) |
| `PropertiesController.java` | class | Controller for main class (extends `AbstractController`) |
| `SettingsController.java` | class | Controller for main class (extends `AbstractController`) |
| `StaticResourceController.java` | class | Load static resource and create response, overriding content type. (extends `AbstractController`) |
| `TimeSeriesController.java` | class | Display features metaData. (extends `AbstractController`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
