# js/ — AGENTS.md

[root](../../../../../../AGENTS.md) / [dragon-rider-web](../../../../../AGENTS.md) / [src](../../../../AGENTS.md) / [main](../../../AGENTS.md) / [resources](../../AGENTS.md) / [static](../AGENTS.md) / **js**

> Path: `dragon-rider-web/src/main/resources/static/js/` · Module: [`dragon-rider-web`](../../../../../AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Scripts: `dragon-rider.js` and `dragon-rider-client.js` are project-owned console logic; the rest are vendored libraries.

## Files

| File | Kind | Description |
|---|---|---|
| `base.js` | file | Project-owned console bootstrap script. |
| `bootstrap-datetimepicker.min.js` | file | Vendored minified third-party file - do not edit. |
| `bootstrap.js` | file | Vendored Bootstrap. |
| `dragon-rider-client.js` | file | Project-owned JS client for the REST API. |
| `dragon-rider.js` | file | Project-owned console JavaScript (page logic, AJAX calls). |
| `jquery.dataTables.min.js` | file | Vendored minified third-party file - do not edit. |

## Subfolders

- [`jqplot/`](jqplot/AGENTS.md) — Vendored jqPlot charting library (minified).
- [`jquery/`](jquery/AGENTS.md) — Vendored jQuery builds.

## Working here

- Everything here ends up on the runtime classpath of consumers of `dragon-rider-web`; keep file names stable.
- Vendored third-party assets are minified copies - upgrade by replacing the file, never patch it in place.
