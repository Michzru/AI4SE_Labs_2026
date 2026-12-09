# exception/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **exception**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/exception/` · Module: [`dragon-rider-core`](../../../../../../AGENTS.md) · Package: `org.dragonrider.exception`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Unchecked exceptions thrown by stores and the facade (feature/property/group not found or already exists, access and audit errors).

## Files

| File | Kind | Description |
|---|---|---|
| `AuditAccessException.java` | class | Error when accessing AUDIT Tables. (extends `RuntimeException`) |
| `FeatureAccessException.java` | class | Store could be parameterized to through exception when Feature not found. (extends `RuntimeException`) |
| `FeatureAlreadyExistException.java` | class | Store could be parameterized to through exception when Feature not found. (extends `RuntimeException`) |
| `FeatureNotFoundException.java` | class | Store could be parameterized to through exception when Feature not found. (extends `RuntimeException`) |
| `GroupNotFoundException.java` | class | Group operations are available only if group exist, toherwise this exception is raised. (extends `RuntimeException`) |
| `InvalidPropertyTypeException.java` | class | (extends `RuntimeException`) |
| `PropertyAccessException.java` | class | Store could be parameterized to through exception when Feature not found. (extends `RuntimeException`) |
| `PropertyAlreadyExistException.java` | class | Store could be parameterized to through exception when Feature not found. (extends `RuntimeException`) |
| `PropertyNotFoundException.java` | class | Store could be parameterized to through exception when Property not found. (extends `RuntimeException`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
