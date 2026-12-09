# taglib/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-web](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [web](../AGENTS.md) / **taglib**

> Path: `dragon-rider-web/src/main/java/org/dragonrider/web/taglib/` · Module: [`dragon-rider-web`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.web.taglib`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

JSP tags `<dragonrider:enable>` / `<dragonrider:disable>` rendering body depending on a feature (declared in `META-INF/tags/dragon-rider.tld`).

## Files

| File | Kind | Description |
|---|---|---|
| `AbstractFeatureTag.java` | abstract class | Parent class for DRAGONRIDER TagLib library. (extends `TagSupport`) |
| `FeatureTagDisable.java` | class | Content of enclosing tag will be displayed if feature not enable. (extends `AbstractFeatureTag`) |
| `FeatureTagEnable.java` | class | Taglib to filter display based on `Feature` status within `RelicVault`. (extends `AbstractFeatureTag`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
