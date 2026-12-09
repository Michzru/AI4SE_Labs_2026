# org/ — AGENTS.md

[root](../../../../../AGENTS.md) / [dragon-rider-core](../../../../AGENTS.md) / [src](../../../AGENTS.md) / [main](../../AGENTS.md) / [java](../AGENTS.md) / **org**

> Path: `dragon-rider-core/src/main/java/org/` · Module: [`dragon-rider-core`](../../../../AGENTS.md) · Package: `org`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Package path segment `org` (no classes here).

## Subfolders

- [`dragonrider/`](dragonrider/AGENTS.md) — Root package. `DragonRider` is the single public facade: wires a `RelicVault`, `PropertyStore`, `EventRepository`, `AuthorizationsManager` and optional cache, and exposes `check(featureId[, ToggleContext])`, enable/disable, groups, properties, audit and auto-create.
