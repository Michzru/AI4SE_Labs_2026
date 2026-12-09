# filter/ — AGENTS.md

[root](../../../../../../../../../../AGENTS.md) / [dragon-rider-webapi-gryphon-codex](../../../../../../../../../AGENTS.md) / [src](../../../../../../../../AGENTS.md) / [test](../../../../../../../AGENTS.md) / [java](../../../../../../AGENTS.md) / [org](../../../../../AGENTS.md) / [dragonrider](../../../../AGENTS.md) / [web](../../../AGENTS.md) / [api](../../AGENTS.md) / [test](../AGENTS.md) / **filter**

> Path: `dragon-rider-webapi-gryphon-codex/src/test/java/org/dragonrider/web/api/test/filter/` · Module: [`dragon-rider-webapi-gryphon-codex`](../../../../../../../../../AGENTS.md) · Package: `org.dragonrider.web.api.test.filter`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Unit tests for the API-key, authentication and authorization filters.

## Files

| File | Kind | Description |
|---|---|---|
| `ApiKeyValidatorFilterTest.java` | test class |  |
| `MockResourceClass.java` | class | Sample Resource to test JSR 250. |
| `SecurityAuthenticationFilterTest.java` | test class |  |
| `SecurityAuthorizationFilterTest.java` | test class |  |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-webapi-gryphon-codex test -Dtest=<ClassName>` from the repo root.
