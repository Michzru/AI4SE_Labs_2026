# img/ — AGENTS.md

[root](../../../../../../AGENTS.md) / [dragon-rider-web](../../../../../AGENTS.md) / [src](../../../../AGENTS.md) / [main](../../../AGENTS.md) / [resources](../../AGENTS.md) / [static](../AGENTS.md) / **img**

> Path: `dragon-rider-web/src/main/resources/static/img/` · Module: [`dragon-rider-web`](../../../../../AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Console images: logo, backgrounds, Bootstrap glyph sprites.

## Files

| File | Kind | Description |
|---|---|---|
| `bodybg.png` | file | Image asset. |
| `btn_donate_LG.gif` | file | Image asset. |
| `disabled.png` | file | Image asset. |
| `dragon-rider.png` | file | Image asset. |
| `glyphicons-halflings-white.png` | file | Image asset. |
| `glyphicons-halflings.png` | file | Image asset. |
| `pixel.gif` | file | Image asset. |
| `subnavbg.png` | file | Image asset. |

## Subfolders

- [`db/`](db/AGENTS.md) — One logo per store backend, shown on the console home page. Filenames follow `db-<store-codename>.png`; add one when adding a store module.
- [`flags/`](flags/AGENTS.md) — Language flag icons for the console locale switcher.
- [`icons/`](icons/AGENTS.md) — Favicon.
- [`secu/`](secu/AGENTS.md) — Logos for security providers shown in the console.
- [`strategy/`](strategy/AGENTS.md) — Logos for external strategy modules.

## Working here

- Everything here ends up on the runtime classpath of consumers of `dragon-rider-web`; keep file names stable.
