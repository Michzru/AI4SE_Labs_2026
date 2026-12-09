# ansi/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-herald-hall](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [heraldhall](../AGENTS.md) / **ansi**

> Path: `dragon-rider-herald-hall/src/main/java/org/dragonrider/heraldhall/ansi/` · Module: [`dragon-rider-herald-hall`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.heraldhall.ansi`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

ANSI escape-code helpers: colour/attribute enums and `AnsiTerminal` printing.

## Files

| File | Kind | Description |
|---|---|---|
| `AnsiBackGroundColor.java` | enum | Foreground color in ANSI Terminal |
| `AnsiConstants.java` | interface | Ansi Escape chars. |
| `AnsiForegroundColor.java` | enum | Foreground color in ANSI Terminal |
| `AnsiTerminal.java` | class | Work with terminal. (implements `AnsiConstants`) |
| `AnsiTextAttribute.java` | enum | Foreground color in ANSI Terminal |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
