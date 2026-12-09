# security/ — AGENTS.md

[root](../../../../../../../../../AGENTS.md) / [dragon-rider-webapi-gryphon-codex](../../../../../../../../AGENTS.md) / [src](../../../../../../../AGENTS.md) / [main](../../../../../../AGENTS.md) / [java](../../../../../AGENTS.md) / [org](../../../../AGENTS.md) / [dragonrider](../../../AGENTS.md) / [web](../../AGENTS.md) / [api](../AGENTS.md) / **security**

> Path: `dragon-rider-webapi-gryphon-codex/src/main/java/org/dragonrider/web/api/security/` · Module: [`dragon-rider-webapi-gryphon-codex`](../../../../../../../../AGENTS.md) · Package: `org.dragonrider.web.api.security`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Basic-auth authentication filter, JSR-250 role authorization filter, and an `AuthorizationsManager` fed from the request security context.

## Files

| File | Kind | Description |
|---|---|---|
| `DRAGONRIDERSecurityContextAuthenticationManager.java` | class | Implementation of Manager to base permissions on incoming user. (extends `AbstractAuthorizationManager`) |
| `DragonRiderAuthenticationFilter.java` | class | Filter to get security. (implements `ContainerRequestFilter`) |
| `DragonRiderAuthorizationFilter.java` | class | Filter to get security. (implements `ContainerRequestFilter`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
