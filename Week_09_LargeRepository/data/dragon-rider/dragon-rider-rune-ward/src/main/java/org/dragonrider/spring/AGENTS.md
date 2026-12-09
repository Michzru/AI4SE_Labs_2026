# spring/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-rune-ward](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **spring**

> Path: `dragon-rider-rune-ward/src/main/java/org/dragonrider/spring/` · Module: [`dragon-rider-rune-ward`](../../../../../../AGENTS.md) · Package: `org.dragonrider.spring`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Spring-specific integration (no classes at this level).

## Subfolders

- [`autowire/`](autowire/AGENTS.md) — `@DRAGONRIDERFeature` / `@DRAGONRIDERProperty` field annotations and the `BeanPostProcessor` that injects Feature/Property values into beans.
- [`namespace/`](namespace/AGENTS.md) — Custom Spring XML namespace (`springns`) handler and bean-definition parsers for declaring DragonRider and the placeholder configurer in XML.
- [`placeholder/`](placeholder/AGENTS.md) — `BeanFactoryPostProcessor` that replaces `@dragonriderProperty{name}` placeholders in Spring XML with values from the PropertyStore.
