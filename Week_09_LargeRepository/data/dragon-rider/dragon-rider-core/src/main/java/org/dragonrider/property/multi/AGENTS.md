# multi/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [property](../AGENTS.md) / **multi**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/property/multi/` · Module: [`dragon-rider-core`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.property.multi`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Multi-valued properties: abstract List/Set/Map-backed `Property` classes that also implement the matching `java.util` collection interface.

## Files

| File | Kind | Description |
|---|---|---|
| `AbstractPropertyList.java` | abstract class | SuperClass for property as lists. (extends `AbstractPropertyMultiValued`; implements `List`) |
| `AbstractPropertyMap.java` | abstract class | myultliva (extends `Map`; implements `Map`) |
| `AbstractPropertyMultiValued.java` | abstract class | Super class to work with multivalued properties. (extends `Collection`; implements `Collection`) |
| `AbstractPropertySet.java` | abstract class | SuperClass for property as lists. (extends `AbstractPropertyMultiValued`; implements `Set`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
