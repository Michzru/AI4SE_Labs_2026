# web/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-web](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **web**

> Path: `dragon-rider-web/src/main/java/org/dragonrider/web/` · Module: [`dragon-rider-web`](../../../../../../AGENTS.md) · Package: `org.dragonrider.web`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Servlets: `DragonRiderServlet` (bootstraps `DragonRider` from a `RuneProvider` into the servlet context) and `DragonRiderDispatcherServlet` (routes console URLs to controllers).

## Files

| File | Kind | Description |
|---|---|---|
| `DragonRiderDispatcherServlet.java` | class | Unique Servlet to manage FlipPoints and security (extends `DragonRiderServlet`) |
| `DragonRiderServlet.java` | class | Servlet initialisation to put DRAGONRIDER in HTTP Session. (extends `HttpServlet`) |
| `package-info.java` | package docs | Package Javadoc. |

## Subfolders

- [`bean/`](bean/AGENTS.md) — View beans and constants for the console.
- [`console/`](console/AGENTS.md) — Thymeleaf message resolver and base64 image loader for the console.
- [`controller/`](controller/AGENTS.md) — One controller per console page (home, features, properties, audit, time series, usage, settings, infos), an AJAX JSON `OperationsController`, static resources and 404.
- [`embedded/`](embedded/AGENTS.md) — Legacy single-servlet console (`HeraldServlet` + `ConsoleRenderer` building HTML in Java) and its operations/constants.
- [`taglib/`](taglib/AGENTS.md) — JSP tags `<dragonrider:enable>` / `<dragonrider:disable>` rendering body depending on a feature (declared in `META-INF/tags/dragon-rider.tld`).
- [`thymeleaf/`](thymeleaf/AGENTS.md) — Thymeleaf dialect with `enable`/`disable` attribute processors (same idea as the taglib).
- [`utils/`](utils/AGENTS.md) — File and HTTP request helpers.

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
