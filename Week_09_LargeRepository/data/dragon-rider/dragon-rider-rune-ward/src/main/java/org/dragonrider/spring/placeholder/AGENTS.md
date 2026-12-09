# placeholder/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-rune-ward](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [spring](../AGENTS.md) / **placeholder**

> Path: `dragon-rider-rune-ward/src/main/java/org/dragonrider/spring/placeholder/` · Module: [`dragon-rider-rune-ward`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.spring.placeholder`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

`BeanFactoryPostProcessor` that replaces `@dragonriderProperty{name}` placeholders in Spring XML with values from the PropertyStore.

## Files

| File | Kind | Description |
|---|---|---|
| `DragonRiderPropertiesPlaceHolderConfigurer.java` | class | PostProcessorFactory used to perform replacement of @dragonriderProperty{""} in XML files by property value. (implements `BeanFactoryPostProcessor`, `BeanFactoryAware`, `Ordered`, `BeanNameAware`) |
| `PropertiesPlaceHolderBeanDefinitionVisitor.java` | class | Pattern Bean Visitor. (extends `BeanDefinitionVisitor`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
