# emberledger/ — AGENTS.md

[root](../../../../../../../AGENTS.md) / [dragon-rider-store-ember-ledger](../../../../../../AGENTS.md) / [src](../../../../../AGENTS.md) / [main](../../../../AGENTS.md) / [java](../../../AGENTS.md) / [org](../../AGENTS.md) / [dragonrider](../AGENTS.md) / **emberledger**

> Path: `dragon-rider-store-ember-ledger/src/main/java/org/dragonrider/emberledger/` · Module: [`dragon-rider-store-ember-ledger`](../../../../../../AGENTS.md) · Package: `org.dragonrider.emberledger`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Backend plumbing for Netflix Archaius dynamic configuration: `DragonRiderPolledConfigurationSource`, `PropertyStoreEmberLedger`.

## Files

| File | Kind | Description |
|---|---|---|
| `DragonRiderPolledConfigurationSource.java` | class | Bridge from `PropertyStore` to commons configuration `Configuration`. (implements `PolledConfigurationSource`) |
| `PropertyStoreEmberLedger.java` | class | As the dynamic configuration from EmberLedger is compliant with commons-config reuse commons-config operations. (extends `PropertyStoreGuildCharter`) |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module, built on the `dragon-rider-test` suites.
