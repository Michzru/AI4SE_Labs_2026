# web/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **web**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/web/` · Module: [`dragon-rider-core`](../../../../../../AGENTS.md) · Package: `org.dragonrider.web`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Web-tier configuration that must live in core: `ApiConfig`/`ApiConfigBuilder` (REST API settings, auth, API keys), `RuneProvider` (how the web console obtains the `DragonRider` instance) and REST path constants.

## Files

| File | Kind | Description |
|---|---|---|
| `ApiConfig.java` | class | Bean to configure security for the WebAPI. (implements `RuneProvider`) |
| `ApiConfigBuilder.java` | class | Helper to build an instance of `ApiConfig` and initialize the REST API. |
| `DragonRiderWebConstants.java` | class | Constants used in the DRAGONRIDER RESTFul Api Definition. |
| `RuneProvider.java` | interface | Loader for class dragonrider within Embedded Administration Console. |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
