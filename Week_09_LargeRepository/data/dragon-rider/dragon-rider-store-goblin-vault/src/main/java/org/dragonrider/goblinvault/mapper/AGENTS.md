# mapper/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-goblin-vault](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [goblinvault](../AGENTS.md) / **mapper**

> Path: `dragon-rider-store-goblin-vault/src/main/java/org/dragonrider/goblinvault/mapper/` · Module: [`dragon-rider-store-goblin-vault`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.goblinvault.mapper`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Converters between DragonRider objects (`Feature`, `Property`, `Event`) and Apache HBase native records.

## Files

| File | Kind | Description |
|---|---|---|
| `GoblinVaultEventMapper.java` | class | Mapping events into GOBLINVAULT. (implements `EventMapper`) |
| `GoblinVaultFeatureMapper.java` | class | Convert (implements `FeatureMapper`) |
| `GoblinVaultPropertyMapper.java` | class | Convert (implements `PropertyMapper`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
