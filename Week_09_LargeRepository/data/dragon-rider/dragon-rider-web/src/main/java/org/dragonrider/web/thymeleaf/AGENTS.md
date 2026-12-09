# thymeleaf/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-web](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [web](../AGENTS.md) / **thymeleaf**

> Path: `dragon-rider-web/src/main/java/org/dragonrider/web/thymeleaf/` · Module: [`dragon-rider-web`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.web.thymeleaf`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Thymeleaf dialect with `enable`/`disable` attribute processors (same idea as the taglib).

## Files

| File | Kind | Description |
|---|---|---|
| `CustomMessageResolver.java` | class | All message in the same properties file embedded. (implements `IMessageResolver`) |
| `DRAGONRIDERDialect.java` | class | (extends `AbstractDialect`) |
| `DragonRiderDisableAttrProcessor.java` | class | (extends `AbstractStandardConditionalVisibilityTagProcessor`) |
| `DragonRiderEnableAttrProcessor.java` | class | (extends `AbstractStandardConditionalVisibilityTagProcessor`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
