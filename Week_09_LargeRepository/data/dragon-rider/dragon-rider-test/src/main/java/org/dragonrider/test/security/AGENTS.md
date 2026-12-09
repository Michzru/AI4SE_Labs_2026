# security/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-test](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [test](../AGENTS.md) / **security**

> Path: `dragon-rider-test/src/main/java/org/dragonrider/test/security/` · Module: [`dragon-rider-test`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.test.security`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

`DefaultAuthorisationManager`, a fixed-roles `AuthorizationsManager` for tests.

## Files

| File | Kind | Description |
|---|---|---|
| `DefaultAuthorisationManager.java` | class | Helper to test `DefaultAuthorisationManager` interface. (implements `AuthorizationsManager`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
