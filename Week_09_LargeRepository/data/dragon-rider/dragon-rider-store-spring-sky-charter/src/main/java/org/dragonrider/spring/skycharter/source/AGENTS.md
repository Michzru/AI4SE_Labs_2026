# source/ — AGENTS.md

[root](../../../../../../../../../AGENTS.md) / [dragon-rider-store-spring-sky-charter](../../../../../../../../AGENTS.md) / [src](../../../../../../../AGENTS.md) / [main](../../../../../../AGENTS.md) / [java](../../../../../AGENTS.md) / [org](../../../../AGENTS.md) / [dragonrider](../../../AGENTS.md) / [spring](../../AGENTS.md) / [skycharter](../AGENTS.md) / **source**

> Path: `dragon-rider-store-spring-sky-charter/src/main/java/org/dragonrider/spring/skycharter/source/` · Module: [`dragon-rider-store-spring-sky-charter`](../../../../../../../../AGENTS.md) · Package: `org.dragonrider.spring.skycharter.source`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Spring property-source integration exposing DragonRider properties to the Spring `Environment`.

## Files

| File | Kind | Description |
|---|---|---|
| `DragonRiderBootstrapConfiguration.java` | class | Custom bootstrap configuration to fetch properties from DRAGONRIDER as Well. |
| `DragonRiderPropertySource.java` | class | Implementation of spring config `PropertySource` to inject properties from DragonRider (property Store). (extends `EnumerablePropertySource`) |
| `DragonRiderPropertySourceLocator.java` | class | Provide a bridge to load DRAGONRIDER properties as source for Spring Cloud Config. (implements `PropertySourceLocator`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
