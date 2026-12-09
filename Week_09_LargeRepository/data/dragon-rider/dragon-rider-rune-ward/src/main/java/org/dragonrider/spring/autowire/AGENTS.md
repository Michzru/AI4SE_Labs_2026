# autowire/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-rune-ward](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [spring](../AGENTS.md) / **autowire**

> Path: `dragon-rider-rune-ward/src/main/java/org/dragonrider/spring/autowire/` · Module: [`dragon-rider-rune-ward`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.spring.autowire`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

`@DRAGONRIDERFeature` / `@DRAGONRIDERProperty` field annotations and the `BeanPostProcessor` that injects Feature/Property values into beans.

## Files

| File | Kind | Description |
|---|---|---|
| `AutowiredDRAGONRIDERBeanPostProcessor.java` | class | When Proxified, analyze bean to eventually invoke ANOTHER implementation (flip up). (implements `BeanPostProcessor`) |
| `DRAGONRIDERFeature.java` | @interface |  |
| `DRAGONRIDERProperty.java` | @interface |  |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
