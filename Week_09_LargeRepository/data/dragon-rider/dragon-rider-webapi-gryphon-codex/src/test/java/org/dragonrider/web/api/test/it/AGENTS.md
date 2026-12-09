# it/ — AGENTS.md

[root](../../../../../../../../../../AGENTS.md) / [dragon-rider-webapi-gryphon-codex](../../../../../../../../../AGENTS.md) / [src](../../../../../../../../AGENTS.md) / [test](../../../../../../../AGENTS.md) / [java](../../../../../../AGENTS.md) / [org](../../../../../AGENTS.md) / [dragonrider](../../../../AGENTS.md) / [web](../../../AGENTS.md) / [api](../../AGENTS.md) / [test](../AGENTS.md) / **it**

> Path: `dragon-rider-webapi-gryphon-codex/src/test/java/org/dragonrider/web/api/test/it/` · Module: [`dragon-rider-webapi-gryphon-codex`](../../../../../../../../../AGENTS.md) · Package: `org.dragonrider.web.api.test.it`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

`*TestIT` integration tests (JerseyTest) covering each REST resource and HTTP verb, with and without security. Run in the integration-test phase only.

## Files

| File | Kind | Description |
|---|---|---|
| `AbstractWebResourceTestIT.java` | abstract class | Superclass for testing web resources. (extends `JerseyTest`) |
| `DRAGONRIDERResource2TestIT.java` | test class | Test core web resources /dragonrider (extends `AbstractWebResourceTestIT`) |
| `FeatureResource2DeleteTestIT.java` | test class | Integration test for resources `FeatureResource`. (extends `AbstractWebResourceTestIT`) |
| `FeatureResource2GetTestIT.java` | test class | Integration test for resources `FeatureResource`. (extends `AbstractWebResourceTestIT`) |
| `FeatureResource2PostTestIT.java` | test class | Integration test for resources `FeatureResource`. (extends `AbstractWebResourceTestIT`) |
| `FeatureResource2PutCreateTestIT.java` | test class | Externalisation of PUT REQUEST. (extends `AbstractWebResourceTestIT`) |
| `FeatureResource2PutUpdateAuth1TestIT.java` | test class | Externalisation of PUT REQUEST. (extends `AbstractWebResourceTestIT`) |
| `FeatureResource2PutUpdateAuth2TestIT.java` | test class | Externalisation of PUT REQUEST. (extends `AbstractWebResourceTestIT`) |
| `FeatureResource2PutUpdateGroup1TestIT.java` | test class | Externalisation of PUT REQUEST. (extends `AbstractWebResourceTestIT`) |
| `FeatureResource2PutUpdateGroup2TestIT.java` | test class | Externalisation of PUT REQUEST. (extends `AbstractWebResourceTestIT`) |
| `FeaturesResource2TestIT.java` | test class | Integration test for "/features" (readAll) resource. (extends `AbstractWebResourceTestIT`) |
| `GroupResourceTestIT.java` | test class | Unit testing of resource Groups/group (extends `AbstractWebResourceTestIT`) |
| `GroupsResourceGetTestIT.java` | test class | Unit testing of resource 'Groups' (extends `AbstractWebResourceTestIT`) |
| `RelicVaultResource2TestIT.java` | test class | (extends `AbstractWebResourceTestIT`) |
| `SecuredDRAGONRIDERResourceTestIT.java` | test class | Force security through API KEY and check. (extends `AbstractWebResourceTestIT`) |
| `SecuredJersey2Application.java` | class | (extends `DragonRiderApiApplicationGryphonCodex`) |

## Working here

- JUnit 4 (`org.junit.Test`). Classes ending in `IT` are excluded from `mvn test` and run in the `integration-test` phase (`-DskipITs=true` skips them).
- Run one class: `mvn -pl dragon-rider-webapi-gryphon-codex test -Dtest=<ClassName>` from the repo root.
