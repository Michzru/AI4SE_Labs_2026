# ravenroost/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-raven-roost](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **ravenroost**

> Path: `dragon-rider-store-raven-roost/src/main/java/org/dragonrider/ravenroost/` · Module: [`dragon-rider-store-raven-roost`](../../../../../../AGENTS.md) · Package: `org.dragonrider.ravenroost`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend plumbing for Ehcache 2 (with optional Terracotta clustering): `DRAGONRIDERRavenRoostConstants`, `DragonRiderRavenRoostWrapper`.

## Files

| File | Kind | Description |
|---|---|---|
| `DRAGONRIDERRavenRoostConstants.java` | class |  |
| `DragonRiderRavenRoostWrapper.java` | class | Wrapping RavenRoost Cache to mutualized initialization. |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
