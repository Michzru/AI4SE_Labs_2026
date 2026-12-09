# heraldhall/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-herald-hall](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [test](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **heraldhall**

> Path: `dragon-rider-herald-hall/src/test/java/org/dragonrider/heraldhall/` · Module: [`dragon-rider-herald-hall`](../../../../../../AGENTS.md) · Package: `org.dragonrider.heraldhall`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

CLI tests in connected / not-connected modes and option parsing.

## Files

| File | Kind | Description |
|---|---|---|
| `AbstractCommandLineTest.java` | abstract class |  |
| `AnsiTerminalTest.java` | test class |  |
| `ParserTest.java` | test class |  |
| `TestConnected.java` | test class | (extends `AbstractCommandLineTest`) |
| `TestNotConnected.java` | test class | Test for command line interface. (extends `AbstractCommandLineTest`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-herald-hall test -Dtest=<ClassName>` from the repo root.
