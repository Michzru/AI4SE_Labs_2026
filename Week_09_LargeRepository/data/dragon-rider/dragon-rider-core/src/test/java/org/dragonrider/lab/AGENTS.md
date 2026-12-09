# lab/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [test](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **lab**

> Path: `dragon-rider-core/src/test/java/org/dragonrider/lab/` · Module: [`dragon-rider-core`](../../../../../../AGENTS.md) · Package: `org.dragonrider.lab`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Experimental / prototype code kept in test scope (property-based feature storage, conditional properties). Not production API; nothing depends on it.

## Files

| File | Kind | Description |
|---|---|---|
| `ConditionalProperty.java` | abstract class | (extends `Property`) |
| `PropertyEvaluationStrategy.java` | interface |  |
| `PropertyExecutionContext.java` | class |  |
| `PropertyFeature.java` | class | `Feature` could be embedded into a property to leverage on property store. (extends `Property`) |
| `RelicVaultOverPropertyStore.java` | class | Leverage on `PropertyStore` to handle features. (extends `AbstractRelicVault`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-core test -Dtest=<ClassName>` from the repo root.
