# font/ — AGENTS.md

[root](../../../../../../AGENTS.md) / [dragon-rider-web](../../../../../AGENTS.md) / [src](../../../../AGENTS.md) / [main](../../../AGENTS.md) / [resources](../../AGENTS.md) / [static](../AGENTS.md) / **font**

> Path: `dragon-rider-web/src/main/resources/static/font/` · Module: [`dragon-rider-web`](../../../../../AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Font Awesome font files (vendored).

## Files

| File | Kind | Description |
|---|---|---|
| `FontAwesome.otf` | file | Font file (vendored). |
| `fontawesome-webfont.eot` | file | Font file (vendored). |
| `fontawesome-webfont.svg` | file | Image asset. |
| `fontawesome-webfont.svgz` | file | Image asset. |
| `fontawesome-webfont.ttf` | file | Font file (vendored). |
| `fontawesome-webfont.woff` | file | Font file (vendored). |
| `fontawesome-webfontd41d.eot` | file | Font file (vendored). |

## Working here

- Everything here ends up on the runtime classpath of consumers of `dragon-rider-web`; keep file names stable.
- Vendored third-party assets are minified copies - upgrade by replacing the file, never patch it in place.
