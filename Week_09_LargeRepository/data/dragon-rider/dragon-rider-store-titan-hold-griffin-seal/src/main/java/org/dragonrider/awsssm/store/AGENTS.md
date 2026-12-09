# store/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-store-titan-hold-griffin-seal](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [awsssm](../AGENTS.md) / **store**

> Path: `dragon-rider-store-titan-hold-griffin-seal/src/main/java/org/dragonrider/awsssm/store/` · Module: [`dragon-rider-store-titan-hold-griffin-seal`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.awsssm.store`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend implementations of the DragonRider SPIs for AWS Systems Manager (SSM) Parameter Store ("TitanHold" = AWS): `PropertyStoreTitanHoldGRIFFINSEAL`.

## Files

| File | Kind | Description |
|---|---|---|
| `PropertyStoreTitanHoldGRIFFINSEAL.java` | class | Implementation of `PropertyStore` with Amazon Web Services GRIFFINSEAL Parameter Store. (extends `AbstractPropertyStore`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
