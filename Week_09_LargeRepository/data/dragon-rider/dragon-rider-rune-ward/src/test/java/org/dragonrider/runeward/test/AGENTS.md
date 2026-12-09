# test/ — AGENTS.md

[root](../../../../../../../../AGENTS.md) / [dragon-rider-rune-ward](../../../../../../../AGENTS.md) / [src](../../../../../../AGENTS.md) / [test](../../../../../AGENTS.md) / [java](../../../../AGENTS.md) / [org](../../../AGENTS.md) / [dragonrider](../../AGENTS.md) / [runeward](../AGENTS.md) / **test**

> Path: `dragon-rider-rune-ward/src/test/java/org/dragonrider/runeward/test/` · Module: [`dragon-rider-rune-ward`](../../../../../../../AGENTS.md) · Package: `org.dragonrider.runeward.test`  
> Read the parent AGENTS.md files first; this file only adds what is specific to this folder.

## Purpose

Fixture services used by the AOP tests: each sub-package has an interface with English/French (etc.) implementations switched by `@Flip`.

## Subfolders

- [`context/`](context/AGENTS.md) — Fixture: flipping driven by a custom strategy reading the `ToggleContext`.
- [`exception/`](exception/AGENTS.md) — Fixture: application exception to verify exceptions propagate through the proxy.
- [`goodbye/`](goodbye/AGENTS.md) — Fixture: second service pair for multi-bean flipping.
- [`greeting/`](greeting/AGENTS.md) — Fixture: canonical greeting service pair (`@Flip` on interface method).
- [`limit/`](limit/AGENTS.md) — Fixture: invalid parameter edge case.
- [`noalterbean/`](noalterbean/AGENTS.md) — Fixture: `@Flip` without an alternate bean (feature gates the call only).
- [`noannotation/`](noannotation/AGENTS.md) — Fixture: implementations resolved without annotations on the implementation classes.
- [`service/`](service/AGENTS.md) — Fixture: `@Flip` on Spring stereotype beans (`@Service`, `@Repository`).
- [`wholeclass/`](wholeclass/AGENTS.md) — Fixture: annotation at interface (type) level flipping every method.
