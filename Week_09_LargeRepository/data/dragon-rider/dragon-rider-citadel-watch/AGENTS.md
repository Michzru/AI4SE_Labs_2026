# dragon-rider-citadel-watch/ — AGENTS.md

[root](../AGENTS.md) / **dragon-rider-citadel-watch**

> Path: `dragon-rider-citadel-watch/` · Module: [`dragon-rider-citadel-watch`](AGENTS.md)  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

JMX exposure ("CitadelWatch" = JMX). Spring `@ManagedResource` MBeans to read/enable/disable features and edit roles at runtime, plus JMX client helpers. See README.md for the MBean contract and Spring wiring.

## Key facts

- **Tech:** Spring context JMX export.
- **Depends on (internal):** dragon-rider-core
- **Start reading at:** `src/main/java/org/dragonrider/citadelwatch/DRAGONRIDERMBean.java`
- **Artifact:** `org.dragon-rider:dragon-rider-citadel-watch:1.8.3` (jar)

## Build & test

Run from the repository root (Java 8, Maven):

```bash
mvn -pl dragon-rider-citadel-watch -am install -DskipTests   # build with its dependencies
```

```bash
mvn -pl dragon-rider-citadel-watch test                       # unit tests (excludes *IT)
```

```bash
mvn -pl dragon-rider-citadel-watch verify                     # unit + integration (*IT) tests
```

## Rules and gotchas

- `README.md` documents usage/configuration; keep it in sync when changing public behaviour.
- MBean ObjectName is `org.dragon-rider.citadel-watch:type=DRAGONRIDER` - changing it breaks remote JMX clients.

## Files

| File | Kind | Description |
|---|---|---|
| `README.md` | file | Human documentation for this module - read it first. |
| `pom.xml` | file | Maven POM. |

## Subfolders

- [`src/`](src/AGENTS.md) — Maven source root of `dragon-rider-citadel-watch`. Standard layout: `main/` ships in the jar, `test/` is test-only.
