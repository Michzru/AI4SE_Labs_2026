# test/ — AGENTS.md

[root](../../../../../../../../../AGENTS.md) / [dragon-rider-webapi-gryphon-codex](../../../../../../../../AGENTS.md) / [src](../../../../../../../AGENTS.md) / [test](../../../../../../AGENTS.md) / [java](../../../../../AGENTS.md) / [org](../../../../AGENTS.md) / [dragonrider](../../../AGENTS.md) / [web](../../AGENTS.md) / [api](../AGENTS.md) / **test**

> Path: `dragon-rider-webapi-gryphon-codex/src/test/java/org/dragonrider/web/api/test/` · Module: [`dragon-rider-webapi-gryphon-codex`](../../../../../../../../AGENTS.md) · Package: `org.dragonrider.web.api.test`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Unit tests for API beans, base64 auth encoding, Jackson marshalling, and a sample application subclass.

## Files

| File | Kind | Description |
|---|---|---|
| `ApiKeyBeanTest.java` | test class |  |
| `Base64EncodingTest.java` | test class | Encoder to test basic authentication. |
| `JacksonMarshallingTest.java` | test class |  |
| `SampleDragonRiderJersey2Application.java` | class | Sample application for tests. (extends `DragonRiderApiApplicationGryphonCodex`) |

## Subfolders

- [`embedded/`](embedded/AGENTS.md) — Integration tests on an embedded Grizzly server.
- [`filter/`](filter/AGENTS.md) — Unit tests for the API-key, authentication and authorization filters.
- [`it/`](it/AGENTS.md) — `*TestIT` integration tests (JerseyTest) covering each REST resource and HTTP verb, with and without security.

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-webapi-gryphon-codex test -Dtest=<ClassName>` from the repo root.
