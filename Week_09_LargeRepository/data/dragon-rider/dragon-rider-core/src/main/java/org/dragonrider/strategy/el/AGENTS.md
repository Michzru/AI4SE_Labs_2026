# el/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [strategy](../AGENTS.md) / **el**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/strategy/el/` · Module: [`dragon-rider-core`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.strategy.el`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Boolean-expression strategy: a feature is on when an expression over other feature ids (e.g. `(A|B)&!C`) is true. Hand-written parser builds an `ExpressionNode` tree.

## Files

| File | Kind | Description |
|---|---|---|
| `ExpressionFlipStrategy.java` | class | Allow to parse target expression. (extends `RevolvingDoctrine`; implements `Serializable`) |
| `ExpressionNode.java` | class | Storage of an node in expression tree. |
| `ExpressionOperator.java` | enum | Enumeration to list operator handles by engine `ExpressionParser`. |
| `ExpressionParser.java` | class | Syntax Parser for expression as ( (sampleA\|sampleB) & (C\|D\|!B) & !(A\|D) ) \| ( (A&B&C)\|(C&D)\|(A\|B&D) ) to be converted as : +------------ OR... |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
