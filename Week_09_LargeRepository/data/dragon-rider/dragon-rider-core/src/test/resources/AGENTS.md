# resources/ — AGENTS.md

[root](../../../../AGENTS.md) / [dragon-rider-core](../../../AGENTS.md) / [src](../../AGENTS.md) / [test](../AGENTS.md) / **resources**

> Path: `dragon-rider-core/src/test/resources/` · Module: [`dragon-rider-core`](../../../AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Test fixtures: XML datasets (`dragon-rider.xml` is the canonical one), positive/negative parser cases (`test-feature-ko*.xml`), per-strategy configs, SQL schema+data scripts for HSQLDB, Spring `applicationContext.xml`, logback config.

## Files

| File | Kind | Description |
|---|---|---|
| `applicationContext.xml` | file | Spring test context. |
| `ddl-prefix-data.sql` | file | Data for the prefixed-table tests. |
| `ddl-prefix-schema.sql` | file | Schema with table-name prefix (prefix tests). |
| `dragon-rider-parser-all.xml` | file | DragonRider XML feature/property dataset or config for tests. |
| `dragon-rider-parser-features.xml` | file | DragonRider XML feature/property dataset or config for tests. |
| `dragon-rider-parser-properties.xml` | file | DragonRider XML feature/property dataset or config for tests. |
| `dragon-rider.xml` | file | Feature/property dataset in DragonRider XML format, loaded by tests. |
| `ff-invalidstore.sql` | file | Deliberately inconsistent data for JDBC error-path tests. |
| `ff-store.sql` | file | HSQLDB schema + data for JDBC store tests. |
| `logback.xml` | file | Logback logging configuration. |
| `named-schema-ddl.sql` | file | DDL in a named schema. |
| `schemanamed-ff-store.sql` | file | Same as ff-store.sql but in a named schema. |
| `test-clientFilterStrategy.xml` | file | XML dataset/config for a specific test. |
| `test-expressionFlipStategy-ok.xml` | file | XML dataset/config for a specific test. |
| `test-feature-ko1.xml` | file | Invalid XML config; `FeatureXmlParserTest` expects a parse error. |
| `test-feature-ko2.xml` | file | Invalid XML config; `FeatureXmlParserTest` expects a parse error. |
| `test-feature-ko3.xml` | file | Invalid XML config; `FeatureXmlParserTest` expects a parse error. |
| `test-feature-ko4.xml` | file | Invalid XML config; `FeatureXmlParserTest` expects a parse error. |
| `test-feature-ko5.xml` | file | Invalid XML config; `FeatureXmlParserTest` expects a parse error. |
| `test-feature-ko6.xml` | file | Invalid XML config; `FeatureXmlParserTest` expects a parse error. |
| `test-feature-ko7.xml` | file | Invalid XML config; `FeatureXmlParserTest` expects a parse error. |
| `test-featureXmlParserTest-import-export.xml` | file | XML dataset/config for a specific test. |
| `test-featureXmlParserTest-ko-enablerequired.xml` | file | Invalid config expected to fail parsing. |
| `test-featureXmlParserTest-ko-uidrequired.xml` | file | Invalid config expected to fail parsing. |
| `test-featureXmlParserTest-ok.xml` | file | XML dataset/config for a specific test. |
| `test-ponderationStrategy-ko.xml` | file | Invalid config expected to fail parsing. |
| `test-ponderationStrategy-ok.xml` | file | XML dataset/config for a specific test. |
| `test-property1.xml` | file | XML dataset/config for a specific test. |
| `test-property2.xml` | file | XML dataset/config for a specific test. |
| `test-property3.xml` | file | XML dataset/config for a specific test. |
| `test-property4.xml` | file | XML dataset/config for a specific test. |
| `test-property5.xml` | file | XML dataset/config for a specific test. |
| `test-releaseDateStrategyTest-ok.xml` | file | XML dataset/config for a specific test. |
| `test-serverFilterStrategy.xml` | file | XML dataset/config for a specific test. |
| `test-strategy-officehour.xml` | file | XML dataset/config for a specific test. |

## Working here

- Files here are loaded from the test classpath by name - renaming one means updating the test that references it (grep the module's `src/test/java`).
- XML datasets follow the `<dragon-rider>` schema in `dragon-rider-core/src/main/resources/dragon-rider-1.*.xsd`. Many still reference classes as `org.dragon-rider.*` (hyphen) while the Java packages are `org.dragonrider.*`; keep that in mind when a strategy/property class fails to load.
