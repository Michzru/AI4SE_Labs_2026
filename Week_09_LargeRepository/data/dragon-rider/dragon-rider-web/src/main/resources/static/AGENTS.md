# static/ — AGENTS.md

[root](../../../../../AGENTS.md) / [dragon-rider-web](../../../../AGENTS.md) / [src](../../../AGENTS.md) / [main](../../AGENTS.md) / [resources](../AGENTS.md) / **static**

> Path: `dragon-rider-web/src/main/resources/static/` · Module: [`dragon-rider-web`](../../../../AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Static assets served by `StaticResourceController`.

## Subfolders

- [`css/`](css/AGENTS.md) — Stylesheets: vendored Bootstrap, DataTables, datetimepicker, Font Awesome 3.2.1; `dashboard.css` and `style.css` are project-owned.
- [`font/`](font/AGENTS.md) — Font Awesome font files (vendored).
- [`img/`](img/AGENTS.md) — Console images: logo, backgrounds, Bootstrap glyph sprites.
- [`js/`](js/AGENTS.md) — Scripts: `dragon-rider.js` and `dragon-rider-client.js` are project-owned console logic; the rest are vendored libraries.

## Working here

- Everything here ends up on the runtime classpath of consumers of `dragon-rider-web`; keep file names stable.
