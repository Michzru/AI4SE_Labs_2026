# api/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-webapi](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [web](../AGENTS.md) / **api**

> Path: `dragon-rider-webapi/src/main/java/org/dragonrider/web/api/` · Module: [`dragon-rider-webapi`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.web.api`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Shared REST configuration: customised Jackson mapper (`ContextResolver`) and Swagger setup.

## Files

| File | Kind | Description |
|---|---|---|
| `DragonRiderJacksonMapper.java` | class | Customize serializer. (extends `DragonRiderCustomObjectMapper`; implements `ContextResolver`) |
| `DragonRiderSwaggerConfiguration.java` | class | Swagger configuration is shared between different JAXRS implementations. |
| `package-info.java` | package docs | Package Javadoc. |

## Subfolders

- [`resources/`](resources/AGENTS.md) — JAX-RS resources: `/dragonrider` root, `RelicVaultResource` -> `FeatureResource` (per-feature CRUD, enable/disable, roles, groups), `GroupResource`, `PropertyStoreResource` -> `PropertyResource`, `MonitoringResource`, and `RuntimeExceptionMapper` (maps core exceptions to HTTP codes).
- [`security/`](security/AGENTS.md) — JAX-RS `SecurityContext` implementation and holder used by the authentication filters.

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
