# citadelwatch/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-citadel-watch](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **citadelwatch**

> Path: `dragon-rider-citadel-watch/src/main/java/org/dragonrider/citadelwatch/` · Module: [`dragon-rider-citadel-watch`](../../../../../../AGENTS.md) · Package: `org.dragonrider.citadelwatch`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

MBeans: `DRAGONRIDERMBean` (feature status/enable/disable/roles) and `RelicVaultMBean[Spring]` (feature-store operations).

## Files

| File | Kind | Description |
|---|---|---|
| `DRAGONRIDERMBean.java` | class | Publication of `DragonRider` class through CITADELWATCH. |
| `RelicVaultMBean.java` | class |  |
| `RelicVaultMBeanSpring.java` | class | Allow to process features logic through CITADELWATCH. (implements `RelicVault`) |
| `package-info.java` | package docs | Package Javadoc. |

## Subfolders

- [`client/`](client/AGENTS.md) — JMX client helpers to call the MBeans remotely for features, properties and events.

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
