# runeward/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-rune-ward](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **runeward**

> Path: `dragon-rider-rune-ward/src/main/java/org/dragonrider/runeward/` · Module: [`dragon-rider-rune-ward`](../../../../../../AGENTS.md) · Package: `org.dragonrider.runeward`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

AOP core: `@Flip(name, alterBean, alterClazz, toggledoctrine, flippingInitParams, contextLocation)` annotation, `FeatureAutoProxy` (auto-proxy creator scanning for it) and `FeatureAdvisor` (method interceptor that checks the feature and redirects to the alternate bean).

## Files

| File | Kind | Description |
|---|---|---|
| `ContextLocation.java` | enum | Enumeration that represents the location of the flipping context execution which will be passed to the flipping strategy. |
| `FeatureAdvisor.java` | class | At runtime check presence of annotation @{Flip}, then evaluate if the related feature id is enabled. (implements `MethodInterceptor`) |
| `FeatureAutoProxy.java` | class | Spring bean used to scan classpath and create dynamic proxy on annotated beans (@Flip). (extends `AbstractAutoProxyCreator`) |
| `Flip.java` | @interface | FeatureFlipping Core Annotation. |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
