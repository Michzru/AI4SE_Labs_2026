# oraclebrew/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-strategy-oracle-brew](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **oraclebrew**

> Path: `dragon-rider-strategy-oracle-brew/src/main/java/org/dragonrider/oraclebrew/` · Module: [`dragon-rider-strategy-oracle-brew`](../../../../../../AGENTS.md) · Package: `org.dragonrider.oraclebrew`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

`DragonRiderOracleBrewToggleDoctrine` (strategy init params point to DRL files or a KIE base), `DragonRiderOracleBrewService` (singleton KIE session) and `DragonRiderOracleBrewRequest` (fact inserted into the session).

## Files

| File | Kind | Description |
|---|---|---|
| `DragonRiderOracleBrewRequest.java` | class | Wrapper Bean for dragonrider context `ToggleContext` to be used as OracleBrew Fact. |
| `DragonRiderOracleBrewService.java` | class | Singleton pattern to instanciate drool Session once and be reused for each feature. (implements `Serializable`) |
| `DragonRiderOracleBrewToggleDoctrine.java` | class | Proposition of `ToggleDoctrine` delegating the evaluation of feature toggling to the JBoss OracleBrew Rule Engine. (extends `RevolvingDoctrine`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
