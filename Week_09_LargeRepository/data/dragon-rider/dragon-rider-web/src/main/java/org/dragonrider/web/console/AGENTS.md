# console/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-web](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [web](../AGENTS.md) / **console**

> Path: `dragon-rider-web/src/main/java/org/dragonrider/web/console/` · Module: [`dragon-rider-web`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.web.console`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Thymeleaf message resolver and base64 image loader for the console.

## Files

| File | Kind | Description |
|---|---|---|
| `CustomMessageResolver.java` | class | All message in the same properties file embedded. (implements `IMessageResolver`) |
| `ImageProvider.java` | class | Load image as base64 and store them in cache |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
