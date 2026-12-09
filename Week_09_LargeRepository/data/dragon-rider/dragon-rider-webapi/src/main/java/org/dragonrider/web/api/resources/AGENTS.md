# resources/ — AGENTS.md

[root](../../../../../../../../../AGENTS.md) / [dragon-rider-webapi](../../../../../../../../AGENTS.md) / [src](../../../../../../../AGENTS.md) / [main](../../../../../../AGENTS.md) / [java](../../../../../AGENTS.md) / [org](../../../../AGENTS.md) / [dragonrider](../../../AGENTS.md) / [web](../../AGENTS.md) / [api](../AGENTS.md) / **resources**

> Path: `dragon-rider-webapi/src/main/java/org/dragonrider/web/api/resources/` · Module: [`dragon-rider-webapi`](../../../../../../../../AGENTS.md) · Package: `org.dragonrider.web.api.resources`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

JAX-RS resources: `/dragonrider` root, `RelicVaultResource` -> `FeatureResource` (per-feature CRUD, enable/disable, roles, groups), `GroupResource`, `PropertyStoreResource` -> `PropertyResource`, `MonitoringResource`, and `RuntimeExceptionMapper` (maps core exceptions to HTTP codes).

## Files

| File | Kind | Description |
|---|---|---|
| `AbstractResource.java` | abstract class | SuperClass for common injections. |
| `DragonRiderResource.java` | class | This is the parent class for DRAGONRIDER the REST API. (extends `AbstractResource`) |
| `FeatureResource.java` | class | Represent a feature as WebResource. (extends `AbstractResource`) |
| `GroupResource.java` | class | WebResource representing a group of features. (extends `AbstractResource`) |
| `MonitoringResource.java` | class | Monitoring Resource. (extends `AbstractResource`) |
| `PropertyResource.java` | class | WebResource representing the store. (extends `AbstractResource`) |
| `PropertyStoreResource.java` | class | (extends `AbstractResource`) |
| `RelicVaultResource.java` | class | WebResource representing the store. (extends `AbstractResource`) |
| `RuntimeExceptionMapper.java` | class | Encapsulation of exception during `FeatureWebService` accesses. (implements `ExceptionMapper`) |
| `package-info.java` | package docs | Package Javadoc. |

## Subfolders

- [`domain/`](domain/AGENTS.md) — API DTOs (`*ApiBean`) serialized as JSON request/response bodies.

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
