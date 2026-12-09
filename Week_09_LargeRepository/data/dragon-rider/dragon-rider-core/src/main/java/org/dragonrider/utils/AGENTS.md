# utils/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **utils**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/utils/` · Module: [`dragon-rider-core`](../../../../../../AGENTS.md) · Package: `org.dragonrider.utils`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Static helpers shared across modules: dependency-free JSON serialization (`JsonUtils`), JDBC plumbing, IO/network, time, parameter mapping and assertion-style `Util` methods.

## Files

| File | Kind | Description |
|---|---|---|
| `GeneratorUtils.java` | class | Generation of Java Interface. |
| `IOUtil.java` | class | Utilities to work with IO and Networking. |
| `JdbcUtils.java` | class | Group utilities methods to work with low-level JDBC. |
| `JsonUtils.java` | class | Custom implementation of serialization : faster + no jackson dependency |
| `MappingUtil.java` | class | Utility class to work with parameters. |
| `OptionalEx.java` | class |  |
| `TimeUtils.java` | class | Utilities methods about, time & dates |
| `Util.java` | class | Tips and tricks to be less verbose. |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
