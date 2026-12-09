# json/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-utils-json](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [utils](../AGENTS.md) / **json**

> Path: `dragon-rider-utils-json/src/main/java/org/dragonrider/utils/json/` · Module: [`dragon-rider-utils-json`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.utils.json`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Jackson parsers for Feature/Property/Event JSON and `DragonRiderCustomObjectMapper` (shared serializer config, extended by the REST API).

## Files

| File | Kind | Description |
|---|---|---|
| `DragonRiderCustomObjectMapper.java` | class |  |
| `EventJsonParser.java` | class | Unmarshalling event data from JSON using Jackson. |
| `FeatureJsonParser.java` | class | Unmarshalling data from JSON with Jackson. |
| `PropertyJsonParser.java` | class | Unmarshalling data from JSON with Jackson. |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
