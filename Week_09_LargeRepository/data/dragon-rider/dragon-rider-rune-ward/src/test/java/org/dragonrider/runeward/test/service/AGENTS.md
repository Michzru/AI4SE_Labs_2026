# service/ — AGENTS.md

[root](../../../../../../../../../AGENTS.md) / [dragon-rider-rune-ward](../../../../../../../../AGENTS.md) / [src](../../../../../../../AGENTS.md) / [test](../../../../../../AGENTS.md) / [java](../../../../../AGENTS.md) / [org](../../../../AGENTS.md) / [dragonrider](../../../AGENTS.md) / [runeward](../../AGENTS.md) / [test](../AGENTS.md) / **service**

> Path: `dragon-rider-rune-ward/src/test/java/org/dragonrider/runeward/test/service/` · Module: [`dragon-rider-rune-ward`](../../../../../../../../AGENTS.md) · Package: `org.dragonrider.runeward.test.service`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Fixture: `@Flip` on Spring stereotype beans (`@Service`, `@Repository`).

## Files

| File | Kind | Description |
|---|---|---|
| `FlippingRepositoryEnglish.java` | class | (implements `FlippingRepositoryStereotype`) |
| `FlippingRepositoryFrench.java` | class | (implements `FlippingRepositoryStereotype`) |
| `FlippingRepositoryStereotype.java` | interface |  |
| `FlippingRepositoryTest.java` | test class |  |
| `FlippingServiceEnglish.java` | class | (implements `FlippingServiceStereotype`) |
| `FlippingServiceFrench.java` | class | (implements `FlippingServiceStereotype`) |
| `FlippingServiceStereotype.java` | interface |  |
| `FlippingServiceTest.java` | test class |  |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-rune-ward test -Dtest=<ClassName>` from the repo root.
