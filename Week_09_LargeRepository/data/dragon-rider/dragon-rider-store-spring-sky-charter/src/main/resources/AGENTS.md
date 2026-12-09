# resources/ — AGENTS.md

[root](../../../../AGENTS.md) / [dragon-rider-store-spring-sky-charter](../../../AGENTS.md) / [src](../../AGENTS.md) / [main](../AGENTS.md) / **resources**

> Path: `dragon-rider-store-spring-sky-charter/src/main/resources/` · Module: [`dragon-rider-store-spring-sky-charter`](../../../AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Spring Boot `application.properties` defaults for the config-server integration.

## Files

| File | Kind | Description |
|---|---|---|
| `application.properties` | file | Properties file used by tests/config. |

## Subfolders

- [`META-INF/`](META-INF/AGENTS.md) — `spring.factories` registering `DragonRiderBootstrapConfiguration` for Spring Cloud bootstrap.

## Working here

- Everything here ends up on the runtime classpath of consumers of `dragon-rider-store-spring-sky-charter`; keep file names stable.
