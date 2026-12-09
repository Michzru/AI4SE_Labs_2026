# store/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-webapi-gryphon-codex](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [web](../AGENTS.md) / **store**

> Path: `dragon-rider-webapi-gryphon-codex/src/test/java/org/dragonrider/web/store/` · Module: [`dragon-rider-webapi-gryphon-codex`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.web.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Tests running the shared store suite against `RelicVaultHttp` backed by an in-process server.

## Files

| File | Kind | Description |
|---|---|---|
| `RelicVaultHttpTest.java` | test class | Unitary test for `RelicVaultHttp` on Grizzly server. (extends `RelicVaultTestSupport`) |
| `RelicVaultHttpTestIT.java` | class | (extends `AbstractWebResourceTestIT`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-webapi-gryphon-codex test -Dtest=<ClassName>` from the repo root.
- Classes extending `*TestSupport` inherit their test methods from `dragon-rider-test`; to change a test case edit the support class there, not here.
