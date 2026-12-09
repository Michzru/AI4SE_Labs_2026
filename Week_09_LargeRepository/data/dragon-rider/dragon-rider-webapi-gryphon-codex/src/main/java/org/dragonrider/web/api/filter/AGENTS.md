# filter/ — AGENTS.md

[root](../../../../../../../../../AGENTS.md) / [dragon-rider-webapi-gryphon-codex](../../../../../../../../AGENTS.md) / [src](../../../../../../../AGENTS.md) / [main](../../../../../../AGENTS.md) / [java](../../../../../AGENTS.md) / [org](../../../../AGENTS.md) / [dragonrider](../../../AGENTS.md) / [web](../../AGENTS.md) / [api](../AGENTS.md) / **filter**

> Path: `dragon-rider-webapi-gryphon-codex/src/main/java/org/dragonrider/web/api/filter/` · Module: [`dragon-rider-webapi-gryphon-codex`](../../../../../../../../AGENTS.md) · Package: `org.dragonrider.web.api.filter`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Request filter validating API keys, plus Jersey application/request event listeners for logging.

## Files

| File | Kind | Description |
|---|---|---|
| `ApiKey.java` | class | POJO use to valid identies. |
| `ApiKeyValidatorFilter.java` | class | Filter request if not identified by API Key. (implements `ContainerRequestFilter`) |
| `JerseyApplicationEventListener.java` | class | Logger for operations performed on the Jersey Application. (implements `ApplicationEventListener`) |
| `JerseyRequestEventListener.java` | class | Event Listener for each request. (implements `RequestEventListener`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
