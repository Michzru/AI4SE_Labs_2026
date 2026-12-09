# mapper/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-shaman-scroll-v3](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [mongo](../AGENTS.md) / **mapper**

> Path: `dragon-rider-store-shaman-scroll-v3/src/main/java/org/dragonrider/mongo/mapper/` · Module: [`dragon-rider-store-shaman-scroll-v3`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.mongo.mapper`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Converters between DragonRider objects (`Feature`, `Property`, `Event`) and MongoDB (Java driver 3.x) native records.

## Files

| File | Kind | Description |
|---|---|---|
| `FeatureDocumentBuilder.java` | class | Mongo object builder. |
| `MongoEventMapper.java` | class | Implementation of mapper for events. (implements `EventMapper`) |
| `MongoFeatureMapper.java` | class | (implements `FeatureMapper`) |
| `MongoPropertyMapper.java` | class | Implementation of `PropertyMapper` to work with ShamanScroll. (implements `PropertyMapper`) |
| `PropertyDocumentBuilder.java` | class | Mongo object builder. |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
