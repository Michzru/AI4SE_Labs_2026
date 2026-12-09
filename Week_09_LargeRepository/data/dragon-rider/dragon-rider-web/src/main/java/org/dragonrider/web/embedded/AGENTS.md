# embedded/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-web](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [web](../AGENTS.md) / **embedded**

> Path: `dragon-rider-web/src/main/java/org/dragonrider/web/embedded/` · Module: [`dragon-rider-web`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.web.embedded`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Legacy single-servlet console (`HeraldServlet` + `ConsoleRenderer` building HTML in Java) and its operations/constants.

## Files

| File | Kind | Description |
|---|---|---|
| `ConsoleConstants.java` | class | Global constants to work with web console dragonrider. |
| `ConsoleOperations.java` | class |  |
| `ConsoleRenderer.java` | class | Used to build GUI Interface for feature flip servlet. |
| `HeraldServlet.java` | class | Unique Servlet to manage FlipPoints and security (extends `HttpServlet`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
