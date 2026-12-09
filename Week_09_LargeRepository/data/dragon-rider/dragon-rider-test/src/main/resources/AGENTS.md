# resources/ — AGENTS.md

[root](../../../../AGENTS.md) / [dragon-rider-test](../../../AGENTS.md) / [src](../../AGENTS.md) / [main](../AGENTS.md) / **resources**

> Path: `dragon-rider-test/src/main/resources/` · Module: [`dragon-rider-test`](../../../AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Shared dataset `test-dragon-rider-features.xml` (note: `TestsDragonRiderConstants.TEST_FEATURES_FILE` says `test-dragonrider-features.xml` - the names do not match) and logback configs consumed by every module that depends on dragon-rider-test.

## Files

| File | Kind | Description |
|---|---|---|
| `logback-test.xml` | file | Logback configuration for tests. |
| `logback.xml` | file | Logback logging configuration. |
| `test-dragon-rider-features.xml` | file | Canonical shared dataset for all `*TestSupport` suites. |

## Working here

- Everything here ends up on the runtime classpath of consumers of `dragon-rider-test`; keep file names stable.
