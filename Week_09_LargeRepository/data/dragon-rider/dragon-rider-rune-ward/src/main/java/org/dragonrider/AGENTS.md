# dragonrider/ — AGENTS.md

[root](../../../../../../AGENTS.md) / [dragon-rider-rune-ward](../../../../../AGENTS.md) / [src](../../../../AGENTS.md) / [main](../../../AGENTS.md) / [java](../../AGENTS.md) / [org](../AGENTS.md) / **dragonrider**

> Path: `dragon-rider-rune-ward/src/main/java/org/dragonrider/` · Module: [`dragon-rider-rune-ward`](../../../../../AGENTS.md) · Package: `org.dragonrider`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Package `org.dragonrider` - common root package shared by every module (split package across jars). No classes at this level in this module.

## Subfolders

- [`runeward/`](runeward/AGENTS.md) — AOP core: `@Flip(name, alterBean, alterClazz, toggledoctrine, flippingInitParams, contextLocation)` annotation, `FeatureAutoProxy` (auto-proxy creator scanning for it) and `FeatureAdvisor` (method interceptor that checks the feature and redirects to the alternate bean).
- [`spring/`](spring/AGENTS.md) — Spring-specific integration (no classes at this level).
