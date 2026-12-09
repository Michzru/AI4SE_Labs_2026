# store/ — AGENTS.md

[root](../../../../../../../../../AGENTS.md) / [dragon-rider-store-spring-sky-charter](../../../../../../../../AGENTS.md) / [src](../../../../../../../AGENTS.md) / [main](../../../../../../AGENTS.md) / [java](../../../../../AGENTS.md) / [org](../../../../AGENTS.md) / [dragonrider](../../../AGENTS.md) / [spring](../../AGENTS.md) / [skycharter](../AGENTS.md) / **store**

> Path: `dragon-rider-store-spring-sky-charter/src/main/java/org/dragonrider/spring/skycharter/store/` · Module: [`dragon-rider-store-spring-sky-charter`](../../../../../../../../AGENTS.md) · Package: `org.dragonrider.spring.skycharter.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend implementations of the DragonRider SPIs for Spring Cloud Config: `DragonRiderEnvironmentRepository`, `DragonRiderPropertyStoreSpringConfig`.

## Files

| File | Kind | Description |
|---|---|---|
| `DragonRiderEnvironmentRepository.java` | class | (implements `EnvironmentRepository`) |
| `DragonRiderPropertyStoreSpringConfig.java` | class | DRAGONRIDER property store using Spring Cloud Config as data source. (extends `AbstractPropertyStore`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
