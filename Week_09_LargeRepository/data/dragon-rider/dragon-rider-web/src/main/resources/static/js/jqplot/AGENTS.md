# jqplot/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-web](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [resources](../../../AGENTS.md) / [static](../../AGENTS.md) / [js](../AGENTS.md) / **jqplot**

> Path: `dragon-rider-web/src/main/resources/static/js/jqplot/` · Module: [`dragon-rider-web`](../../../../../../AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Vendored jqPlot charting library (minified).

## Files

| File | Kind | Description |
|---|---|---|
| `jquery.jqplot.min.css` | file | Vendored minified third-party file - do not edit. |
| `jquery.jqplot.min.js` | file | Vendored minified third-party file - do not edit. |

## Subfolders

- [`plugins/`](plugins/AGENTS.md) — Vendored jqPlot renderer plugins (minified). Do not edit.

## Working here

- Everything here ends up on the runtime classpath of consumers of `dragon-rider-web`; keep file names stable.
- Vendored third-party assets are minified copies - upgrade by replacing the file, never patch it in place.
