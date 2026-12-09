# mapper/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **mapper**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/mapper/` · Module: [`dragon-rider-core`](../../../../../../AGENTS.md) · Package: `org.dragonrider.mapper`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Generic `Mapper<T, STORE_OBJ>` contract plus `FeatureMapper`, `PropertyMapper`, `EventMapper` specialisations; store modules implement these to convert to their native record type.

## Files

| File | Kind | Description |
|---|---|---|
| `EventMapper.java` | interface | Specialization of mapper for Events (extends `Mapper`) |
| `FeatureMapper.java` | interface | Specialization of the interface. (extends `Mapper`) |
| `Mapper.java` | interface | Mapping from Store to Java. |
| `PropertyMapper.java` | interface | Specialization of `Mapper` for `Property`. (extends `Mapper`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
