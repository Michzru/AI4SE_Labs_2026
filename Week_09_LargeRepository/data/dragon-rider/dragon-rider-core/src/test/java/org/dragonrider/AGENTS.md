# dragonrider/ — AGENTS.md

[root](../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../AGENTS.md) / [src](../../../../AGENTS.md) / [test](../../../AGENTS.md) / [java](../../AGENTS.md) / [org](../AGENTS.md) / **dragonrider**

> Path: `dragon-rider-core/src/test/java/org/dragonrider/` · Module: [`dragon-rider-core`](../../../../../AGENTS.md) · Package: `org.dragonrider`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Package `org.dragonrider` - common root package shared by every module (split package across jars). No classes at this level in this module.

## Subfolders

- [`lab/`](lab/AGENTS.md) — Experimental / prototype code kept in test scope (property-based feature storage, conditional properties).
- [`test/`](test/AGENTS.md) — Core unit tests. `AbstractDragonRiderTest` loads an XML dataset into an in-memory `DragonRider`; `TestConstantsDragonRider` holds expected ids.
