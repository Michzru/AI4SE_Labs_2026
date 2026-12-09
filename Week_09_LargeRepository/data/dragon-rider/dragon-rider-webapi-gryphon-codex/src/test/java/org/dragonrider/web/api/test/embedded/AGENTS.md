# embedded/ — AGENTS.md

[root](../../../../../../../../../../AGENTS.md) / [dragon-rider-webapi-gryphon-codex](../../../../../../../../../AGENTS.md) / [src](../../../../../../../../AGENTS.md) / [test](../../../../../../../AGENTS.md) / [java](../../../../../../AGENTS.md) / [org](../../../../../AGENTS.md) / [dragonrider](../../../../AGENTS.md) / [web](../../../AGENTS.md) / [api](../../AGENTS.md) / [test](../AGENTS.md) / **embedded**

> Path: `dragon-rider-webapi-gryphon-codex/src/test/java/org/dragonrider/web/api/test/embedded/` · Module: [`dragon-rider-webapi-gryphon-codex`](../../../../../../../../../AGENTS.md) · Package: `org.dragonrider.web.api.test.embedded`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Integration tests on an embedded Grizzly server.

## Files

| File | Kind | Description |
|---|---|---|
| `AbstractEmbeddedGrizzlyIntegrationTest.java` | class |  |
| `DRAGONRIDERIntegrationTest.java` | test class | (extends `AbstractEmbeddedGrizzlyIntegrationTest`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-webapi-gryphon-codex test -Dtest=<ClassName>` from the repo root.
