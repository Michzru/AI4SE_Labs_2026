# proxy/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-core](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [main](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [audit](../AGENTS.md) / **proxy**

> Path: `dragon-rider-core/src/main/java/org/dragonrider/audit/proxy/` · Module: [`dragon-rider-core`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.audit.proxy`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Decorators that wrap a `RelicVault` / `PropertyStore` and publish an audit `Event` for each write operation. `DragonRider` installs them automatically when audit is on.

## Files

| File | Kind | Description |
|---|---|---|
| `PropertyStoreAuditProxy.java` | class | Implementation of audit on top of store. (implements `PropertyStore`) |
| `RelicVaultAuditProxy.java` | class | Proxy to publish operation to audit. (implements `RelicVault`) |
| `package-info.java` | package docs | Package Javadoc. |

## Working here

- Every `.java` file carries the Apache 2.0 license header; `license-maven-plugin` (`update-file-header`, `process-sources` phase) rewrites headers on build - do not hand-edit them.
- Java 8 source level: no `var`, records, or post-8 APIs.
- Tests for this package live in the mirror path under `src/test/java` of the same module.
