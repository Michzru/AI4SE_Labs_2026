# namespace/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-rune-ward](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [spring](../AGENTS.md) / **namespace**

> Path: `dragon-rider-rune-ward/src/main/java/org/dragonrider/spring/namespace/` · Module: [`dragon-rider-rune-ward`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.spring.namespace`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Custom Spring XML namespace (`springns`) handler and bean-definition parsers for declaring DragonRider and the placeholder configurer in XML.

## Files

| File | Kind | Description |
|---|---|---|
| `DRAGONRIDERPlaceHolderBeanDefinitionParser.java` | class | Custom and simple implementation of a `BeanDefinitionParser` to create and `DragonRiderPropertiesPlaceHolderConfigurer`. (implements `BeanDefinitionParser`) |
| `DragonRiderBeanDefinitionParser.java` | class | Parser for tag (extends `AbstractSimpleBeanDefinitionParser`) |
| `DragonRiderNameSpaceConstants.java` | class | XML Tags for dedicated Spring namespace |
| `DragonRiderNameSpaceHandler.java` | class | Use Spring NameSpace to simplify settings. (extends `NamespaceHandlerSupport`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
