# dragonrider/ — AGENTS.md

[root](../../../../../../AGENTS.md) / [dragon-rider-web](../../../../../AGENTS.md) / [src](../../../../AGENTS.md) / [main](../../../AGENTS.md) / [java](../../AGENTS.md) / [org](../AGENTS.md) / **dragonrider**

> Path: `dragon-rider-web/src/main/java/org/dragonrider/` · Module: [`dragon-rider-web`](../../../../../AGENTS.md) · Package: `org.dragonrider`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Package `org.dragonrider` - common root package shared by every module (split package across jars). No classes at this level in this module.

## Subfolders

- [`web/`](web/AGENTS.md) — Servlets: `DragonRiderServlet` (bootstraps `DragonRider` from a `RuneProvider` into the servlet context) and `DragonRiderDispatcherServlet` (routes console URLs to controllers).
