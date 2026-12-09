# noannotation/ — AGENTS.md

[root](../../../../../../../../../AGENTS.md) / [dragon-rider-rune-ward](../../../../../../../../AGENTS.md) / [src](../../../../../../../AGENTS.md) / [test](../../../../../../AGENTS.md) / [java](../../../../../AGENTS.md) / [org](../../../../AGENTS.md) / [dragonrider](../../../AGENTS.md) / [runeward](../../AGENTS.md) / [test](../AGENTS.md) / **noannotation**

> Path: `dragon-rider-rune-ward/src/test/java/org/dragonrider/runeward/test/noannotation/` · Module: [`dragon-rider-rune-ward`](../../../../../../../../AGENTS.md) · Package: `org.dragonrider.runeward.test.noannotation`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Fixture: implementations resolved without annotations on the implementation classes.

## Files

| File | Kind | Description |
|---|---|---|
| `GreetingService2.java` | interface |  |
| `GreetingServiceEnglishImpl2.java` | class | (implements `GreetingService2`) |
| `GreetingServiceFrenchImpl2.java` | class | (implements `GreetingService2`) |
| `GreetingServiceGermanImpl.java` | class | (implements `GreetingService2`) |
| `RuneWardWithoutAnnotationTest.java` | test class |  |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-rune-ward test -Dtest=<ClassName>` from the repo root.
