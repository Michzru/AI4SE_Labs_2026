# heraldhall/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-herald-hall](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **heraldhall**

> Path: `dragon-rider-herald-hall/src/main/java/org/dragonrider/heraldhall/` · Module: [`dragon-rider-herald-hall`](../../../../../../AGENTS.md) · Package: `org.dragonrider.heraldhall`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

CLI: `MainHeraldHall` (entry/REPL loop), `DragonRiderHeraldHallOptions` (commons-cli options), `DragonRiderHeraldHallProcessor` (command dispatch) and `DragonRiderHeraldHallDisplay` (rendering).

## Files

| File | Kind | Description |
|---|---|---|
| `DragonRiderHeraldHallDisplay.java` | class | Render all component for the DRAGONRIDER commands. |
| `DragonRiderHeraldHallOptions.java` | class | Command line options. |
| `DragonRiderHeraldHallProcessor.java` | class | Command processor. |
| `MainHeraldHall.java` | class | Command line to operate DRAGONRIDER. |
| `package-info.java` | package docs | Package Javadoc. |

## Subfolders

- [`ansi/`](ansi/AGENTS.md) — ANSI escape-code helpers: colour/attribute enums and `AnsiTerminal` printing.
- [`util/`](util/AGENTS.md) — Operating-system detection.

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
