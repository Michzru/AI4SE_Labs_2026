# util/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [property](../AGENTS.md) / **util**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/property/util/` · Module: [`dragon-rider-core`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.property.util`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

`PropertyFactory` instantiates the right `Property` subclass from (name, type, value); `PropertyJsonBean` is the JSON transfer form.

## Files

| File | Kind | Description |
|---|---|---|
| `PropertyFactory.java` | class | Create `Property` from name type and value. |
| `PropertyJsonBean.java` | class | JSON Expression. (extends `BasePropertyBean`; implements `Serializable`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
