# property/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **property**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/property/` · Module: [`dragon-rider-core`](../../../../../../AGENTS.md) · Package: `org.dragonrider.property`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Typed configuration properties: abstract `Property<T>` (name, value, fixed allowed values, description) and one concrete subclass per Java type (`EstateScroll` is the plain String property).

## Files

| File | Kind | Description |
|---|---|---|
| `BasePropertyBean.java` | class |  |
| `EstateScroll.java` | class | Default implementation of `Property` as Simple string property. (extends `Property`) |
| `Property.java` | abstract class | Abstraction of Property. (implements `Serializable`) |
| `PropertyBigDecimal.java` | class | Implementation of a property of type INT. (extends `Property`) |
| `PropertyBigInteger.java` | class | Implementation of a property of type INT. (extends `Property`) |
| `PropertyBoolean.java` | class | Boolean Property. (extends `Property`) |
| `PropertyByte.java` | class | Boolean Property. (extends `Property`) |
| `PropertyCalendar.java` | class | (extends `Property`) |
| `PropertyClass.java` | class | Implementation of Property for java `Class`. (extends `Property`) |
| `PropertyDate.java` | class | (extends `Property`) |
| `PropertyDouble.java` | class | Représentation of a property double (extends `Property`) |
| `PropertyFloat.java` | class | Représentation of a property double (extends `Property`) |
| `PropertyInstant.java` | class | Creatoin of property. (extends `Property`) |
| `PropertyInt.java` | class | Implementation of a property of type INT. (extends `Property`) |
| `PropertyLocalDateTime.java` | class | Creatoin of property. (extends `Property`) |
| `PropertyLogLevel.java` | class | Custom property to code a logLevel. (extends `Property`) |
| `PropertyLong.java` | class | Implementation of a property of type INT. (extends `Property`) |
| `PropertyShort.java` | class | Implementation of a property of type INT. (extends `Property`) |
| `package-info.java` | package docs | Package Javadoc. |

## Subfolders

- [`multi/`](multi/AGENTS.md) — Multi-valued properties: abstract List/Set/Map-backed `Property` classes that also implement the matching `java.util` collection interface.
- [`store/`](store/AGENTS.md) — `PropertyStore` SPI (CRUD on properties), `AbstractPropertyStore` base (XML import, helpers), in-memory store and the JDBC store (`EstateLedger`).
- [`util/`](util/AGENTS.md) — `PropertyFactory` instantiates the right `Property` subclass from (name, type, value); `PropertyJsonBean` is the JSON transfer form.

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
