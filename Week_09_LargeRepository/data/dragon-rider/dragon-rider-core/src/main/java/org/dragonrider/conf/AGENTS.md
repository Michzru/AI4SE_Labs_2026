# conf/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **conf**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/conf/` · Module: [`dragon-rider-core`](../../../../../../AGENTS.md) · Package: `org.dragonrider.conf`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

XML configuration: `XmlParser` reads the `<dragon-rider>` document (features, groups, security roles, strategies, properties) into an `XmlConfig`, and can export back to XML. Schema files live in `src/main/resources/*.xsd`.

## Files

| File | Kind | Description |
|---|---|---|
| `XmlConfig.java` | class | This bean is populated by parsing DRAGONRIDER XML files. |
| `XmlParser.java` | class | Allow to parse XML files to load `Feature`. |
| `XmlParserErrorHandler.java` | class | XML Error handler. (implements `ErrorHandler`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
