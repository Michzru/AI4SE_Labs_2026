# api/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-webapi-gryphon-codex](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [web](../AGENTS.md) / **api**

> Path: `dragon-rider-webapi-gryphon-codex/src/main/java/org/dragonrider/web/api/` · Module: [`dragon-rider-webapi-gryphon-codex`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.web.api`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Jersey 2 `ResourceConfig` registering resources, Jackson, Swagger and security filters based on `ApiConfig`. Subclass it in an application.

## Files

| File | Kind | Description |
|---|---|---|
| `DragonRiderApiApplicationGryphonCodex.java` | abstract class | Parent class to provide DRAGONRIDER REST API using GryphonCodex. (extends `ResourceConfig`) |
| `package-info.java` | package docs | Package Javadoc. |

## Subfolders

- [`filter/`](filter/AGENTS.md) — Request filter validating API keys, plus Jersey application/request event listeners for logging.
- [`security/`](security/AGENTS.md) — Basic-auth authentication filter, JSR-250 role authorization filter, and an `AuthorizationsManager` fed from the request security context.
- [`utils/`](utils/AGENTS.md) — HTTP helpers shared by the client stores.

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
