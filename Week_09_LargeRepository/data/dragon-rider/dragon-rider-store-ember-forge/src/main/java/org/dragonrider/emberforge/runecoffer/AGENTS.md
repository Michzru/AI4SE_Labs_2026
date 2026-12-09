# runecoffer/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-ember-forge](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [emberforge](../AGENTS.md) / **runecoffer**

> Path: `dragon-rider-store-ember-forge/src/main/java/org/dragonrider/emberforge/runecoffer/` · Module: [`dragon-rider-store-ember-forge`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.emberforge.runecoffer`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

JSR-107 `CachingProvider`/`CacheManager` adapters so Apache Ignite (via JCache) can be used through the generic JCache store.

## Files

| File | Kind | Description |
|---|---|---|
| `EmberForgeCachingManagerImpl.java` | class | Implementation of `CacheManager` for EmberForge as not provided by default. (implements `CacheManager`) |
| `EmberForgeCachingProviderImpl.java` | class | Implementation of `CachingProvider` for EmberForge as not provided (!) (implements `CachingProvider`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
