# security/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-security-spring](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **security**

> Path: `dragon-rider-security-spring/src/main/java/org/dragonrider/security/` · Module: [`dragon-rider-security-spring`](../../../../../../AGENTS.md) · Package: `org.dragonrider.security`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Spring Security bridge for `AuthorizationsManager`.

## Files

| File | Kind | Description |
|---|---|---|
| `SpringSecurityAuthorisationManager.java` | class | Implementation of `AuthorizationsManager` with SpringSecurity framework. (extends `AbstractAuthorizationManager`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
