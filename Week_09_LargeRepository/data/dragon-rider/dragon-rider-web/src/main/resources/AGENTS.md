# resources/ — AGENTS.md

[root](../../../../AGENTS.md) / [dragon-rider-web](../../../AGENTS.md) / [src](../../AGENTS.md) / [main](../AGENTS.md) / **resources**

> Path: `dragon-rider-web/src/main/resources/` · Module: [`dragon-rider-web`](../../../AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Console resources: i18n message bundles, HTML templates for the legacy console, embedded CSS/JS, sample `dragon-rider.xml` and `jetty.xml`.

## Files

| File | Kind | Description |
|---|---|---|
| `dragon-rider-embedded.css` | file | Styles for the legacy embedded console. |
| `dragon-rider-embedded.js` | file | Scripts for the legacy embedded console. |
| `dragon-rider-messages.properties` | file | Console i18n message bundle. |
| `dragon-rider-messages_de.properties` | file | Console i18n message bundle. |
| `dragon-rider-messages_en.properties` | file | Console i18n message bundle. |
| `dragon-rider-messages_es.properties` | file | Console i18n message bundle. |
| `dragon-rider-messages_fr.properties` | file | Console i18n message bundle. |
| `dragon-rider-messages_ja.properties` | file | Console i18n message bundle. |
| `dragon-rider-messages_pt_BR.properties` | file | Console i18n message bundle. |
| `dragon-rider-monitoring.html` | file | Monitoring page template for the legacy embedded console. |
| `dragon-rider-template.html` | file | HTML template used by the legacy embedded console. |
| `dragon-rider.xml` | file | Feature/property dataset in DragonRider XML format, loaded by tests. |
| `jetty.xml` | file | Jetty configuration for running the console locally. |

## Subfolders

- [`META-INF/`](META-INF/AGENTS.md) — Classpath META-INF for the web jar.
- [`static/`](static/AGENTS.md) — Static assets served by `StaticResourceController`.
- [`views/`](views/AGENTS.md) — Thymeleaf page templates, one `view-<page>.html` per controller plus shared header/navbar/modal fragments.

## Working here

- Everything here ends up on the runtime classpath of consumers of `dragon-rider-web`; keep file names stable.
