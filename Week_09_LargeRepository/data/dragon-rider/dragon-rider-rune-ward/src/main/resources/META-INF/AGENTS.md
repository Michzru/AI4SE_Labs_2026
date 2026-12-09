# META-INF/ — AGENTS.md

[root](../../../../../AGENTS.md) / [dragon-rider-rune-ward](../../../../AGENTS.md) / [src](../../../AGENTS.md) / [main](../../AGENTS.md) / [resources](../AGENTS.md) / **META-INF**

> Path: `dragon-rider-rune-ward/src/main/resources/META-INF/` · Module: [`dragon-rider-rune-ward`](../../../../AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Spring namespace registration (`spring.handlers`, `spring.schemas`). Read automatically by Spring from the classpath.

## Files

| File | Kind | Description |
|---|---|---|
| `spring.handlers` | file | Maps the custom namespace URI to its `NamespaceHandler` class. |
| `spring.schemas` | file | Maps the namespace XSD URL to the bundled `springns-tags-1.4.xsd`. |

## Working here

- Everything here ends up on the runtime classpath of consumers of `dragon-rider-rune-ward`; keep file names stable.
