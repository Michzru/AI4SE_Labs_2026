# mapping/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-utils-json](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [utils](../AGENTS.md) / **mapping**

> Path: `dragon-rider-utils-json/src/main/java/org/dragonrider/utils/mapping/` · Module: [`dragon-rider-utils-json`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.utils.mapping`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

`Mapper` implementations converting Feature/Property/Event to and from JSON `String`; reused by key/value and document stores.

## Files

| File | Kind | Description |
|---|---|---|
| `JsonStringEventMapper.java` | class | Implementation to map `Event` to Json String and vice-versa (implements `EventMapper`) |
| `JsonStringFeatureMapper.java` | class | Implementation to map `Feature` to Json String and vice-versa (implements `FeatureMapper`) |
| `JsonStringPropertyMapper.java` | class | Implementation to map `Feature` to Json String and vice-versa. (implements `PropertyMapper`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
