# jquery/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-web](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [resources](../../../AGENTS.md) / [static](../../AGENTS.md) / [js](../AGENTS.md) / **jquery**

> Path: `dragon-rider-web/src/main/resources/static/js/jquery/` · Module: [`dragon-rider-web`](../../../../../../AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Vendored jQuery builds.

## Files

| File | Kind | Description |
|---|---|---|
| `jquery-1.7.2.min.js` | file | Vendored minified third-party file - do not edit. |
| `jquery-1.9.1.js` | file | Vendored jQuery. |

## Working here

- Everything here ends up on the runtime classpath of consumers of `dragon-rider-web`; keep file names stable.
- Vendored third-party assets are minified copies - upgrade by replacing the file, never patch it in place.
