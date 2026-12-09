# security/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **security**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/security/` · Module: [`dragon-rider-core`](../../../../../../AGENTS.md) · Package: `org.dragonrider.security`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

`AuthorizationsManager` SPI (current user's permissions + full permission list) used to restrict features to roles; plus an abstract base. Spring Security implementation lives in `dragon-rider-security-spring`.

## Files

| File | Kind | Description |
|---|---|---|
| `AbstractAuthorizationManager.java` | abstract class | Super class implementing util functions such as serialization. (implements `AuthorizationsManager`) |
| `AuthorizationsManager.java` | interface | Allow flipping only if user is allowed to do so. |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
