# css/ — AGENTS.md

[root](../../../../../../AGENTS.md) / [dragon-rider-web](../../../../../AGENTS.md) / [src](../../../../AGENTS.md) / [main](../../../AGENTS.md) / [resources](../../AGENTS.md) / [static](../AGENTS.md) / **css**

> Path: `dragon-rider-web/src/main/resources/static/css/` · Module: [`dragon-rider-web`](../../../../../AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Stylesheets: vendored Bootstrap, DataTables, datetimepicker, Font Awesome 3.2.1; `dashboard.css` and `style.css` are project-owned.

## Files

| File | Kind | Description |
|---|---|---|
| `bootstrap-datetimepicker.min.css` | file | Vendored minified third-party file - do not edit. |
| `bootstrap-responsive.min.css` | file | Vendored minified third-party file - do not edit. |
| `bootstrap.min.css` | file | Vendored minified third-party file - do not edit. |
| `dashboard.css` | file | Project-owned console styles. |
| `font-awesome-3.2.1.css` | file |  |
| `jquery.dataTables.min.css` | file | Vendored minified third-party file - do not edit. |
| `style.css` | file | Project-owned console styles. |

## Working here

- Everything here ends up on the runtime classpath of consumers of `dragon-rider-web`; keep file names stable.
- Vendored third-party assets are minified copies - upgrade by replacing the file, never patch it in place.
