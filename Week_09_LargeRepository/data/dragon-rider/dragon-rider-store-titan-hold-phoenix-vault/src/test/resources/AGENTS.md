# resources/ — AGENTS.md

[root](../../../../AGENTS.md) / [dragon-rider-store-titan-hold-phoenix-vault](../../../AGENTS.md) / [src](../../AGENTS.md) / [test](../AGENTS.md) / **resources**

> Path: `dragon-rider-store-titan-hold-phoenix-vault/src/test/resources/` · Module: [`dragon-rider-store-titan-hold-phoenix-vault`](../../../AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Test classpath resources (fixtures, Spring contexts, logging) for `dragon-rider-store-titan-hold-phoenix-vault`.

## Files

| File | Kind | Description |
|---|---|---|
| `dragon-rider-phoenix-vault.properties` | file | Properties file used by tests/config. |

## Working here

- Files here are loaded from the test classpath by name - renaming one means updating the test that references it (grep the module's `src/test/java`).
