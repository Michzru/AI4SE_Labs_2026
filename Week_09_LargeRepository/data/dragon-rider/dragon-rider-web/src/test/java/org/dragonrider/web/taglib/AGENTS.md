# taglib/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-web](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [web](../AGENTS.md) / **taglib**

> Path: `dragon-rider-web/src/test/java/org/dragonrider/web/taglib/` · Module: [`dragon-rider-web`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.web.taglib`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Test for the enable tag using mock servlet objects.

## Files

| File | Kind | Description |
|---|---|---|
| `FeatureTagEnableTest.java` | test class |  |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-web test -Dtest=<ClassName>` from the repo root.
