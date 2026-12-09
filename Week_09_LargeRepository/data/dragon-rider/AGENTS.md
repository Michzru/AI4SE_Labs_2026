# dragon-rider — AGENTS.md (repository root)

DragonRider ("Feature Flipping for Java") is a feature-toggle library: features are switched on/off at runtime, limited to user roles, grouped, and evaluated through pluggable strategies; it also manages typed configuration properties and an audit trail. Many backends store that data. Version `1.8.3`, groupId `org.dragon-rider`, Apache 2.0.

## How these AGENTS.md files work

- **Every folder has an `AGENTS.md`.** Read from the root down to the folder you are editing; each file adds only what is specific to its folder (purpose, file table, subfolders, local rules).
- This root file holds repository-wide rules. A module's root `AGENTS.md` holds module rules (tech, dependencies, build commands, gotchas).
- Nested files were generated from the source tree (class Javadoc, `extends`/`implements`, POMs, READMEs) and then curated. After adding/removing files, update the `AGENTS.md` in that folder.

## Glossary: codenames → real concepts

The code uses codenames. Map them before searching docs or Stack Overflow.

| Codename | Meaning |
|---|---|
| `DragonRider` | Main facade (`org.dragonrider.DragonRider`) |
| `RelicVault` | Feature store SPI (`FeatureStore`) |
| `PropertyStore` | Property store SPI |
| `EventRepository` | Audit event store SPI |
| `ToggleDoctrine` / `RevolvingDoctrine` | Flipping strategy interface / abstract base strategy |
| `ToggleContext` | Per-call execution context passed to strategies |
| `RuneProvider` | Supplies the `DragonRider` instance to the web console |
| `EstateScroll` | String property; `EstateLedger` = JDBC property store |
| `RelicLedger` | JDBC feature store; `SettlementLedger` = JDBC event repository |
| rune-ward | Spring AOP (`@Flip`) and Spring integration |
| citadel-watch | JMX |
| herald-hall | Command-line interface |
| gryphon-codex | Jersey 2 (JAX-RS runtime) |
| oracle-brew | Drools rule engine |
| council-seal | Consul |
| dragon-hoard | CouchDB |
| ember-forge | Apache Ignite |
| ember-ledger | Netflix Archaius |
| goblin-vault | HBase |
| guild-charter | Apache Commons Configuration |
| knot-weaver | Neo4j |
| phoenix-nest | Redis (Jedis) |
| raven-roost | Ehcache 2 / Terracotta |
| rune-coffer | JCache (JSR-107) |
| shaman-scroll-v3 | MongoDB driver 3.x |
| sorceress-chronicle | Cassandra |
| spring-sky-charter | Spring Cloud Config |
| storm-forge | Hazelcast |
| titan-hold-griffin-seal | AWS SSM Parameter Store |
| titan-hold-phoenix-vault | AWS DynamoDB |
| titan-vault | Couchbase |
| willow-ledger | Spring JDBC |
| wyvern-spring | Elasticsearch (Jest) |

## Module map

Each module listed here links to its own `AGENTS.md`.

**Core and infrastructure**
- [`dragon-rider-core/`](dragon-rider-core/AGENTS.md): the library. It holds the facade, the model, the SPIs, the in-memory and JDBC stores, strategies, audit, cache, and the XML parser. It has no runtime dependencies.
- [`dragon-rider-test/`](dragon-rider-test/AGENTS.md): shared abstract JUnit suites that every store must pass.
- [`dragon-rider-utils-json/`](dragon-rider-utils-json/AGENTS.md): Jackson JSON mappers used by the stores and the REST API.

**Integration**
- [`dragon-rider-rune-ward/`](dragon-rider-rune-ward/AGENTS.md): the `@Flip` AOP proxying, Spring namespace, placeholders and autowiring.
- [`dragon-rider-security-spring/`](dragon-rider-security-spring/AGENTS.md): Spring Security `AuthorizationsManager`.
- [`dragon-rider-citadel-watch/`](dragon-rider-citadel-watch/AGENTS.md): JMX MBeans.
- [`dragon-rider-herald-hall/`](dragon-rider-herald-hall/AGENTS.md): CLI shell.
- [`dragon-rider-strategy-oracle-brew/`](dragon-rider-strategy-oracle-brew/AGENTS.md): Drools-based strategy.

**Web**
- [`dragon-rider-web/`](dragon-rider-web/AGENTS.md): admin console (servlet + Thymeleaf), JSP taglib and Thymeleaf dialect.
- [`dragon-rider-webapi/`](dragon-rider-webapi/AGENTS.md): JAX-RS resources and API beans (runtime-agnostic).
- [`dragon-rider-webapi-gryphon-codex/`](dragon-rider-webapi-gryphon-codex/AGENTS.md): Jersey 2 application, security filters, and HTTP client stores.

**Stores.** Each one implements some or all of `RelicVault`, `PropertyStore`, `EventRepository` and `DRAGONRIDERCacheManager`:
[council-seal](dragon-rider-store-council-seal/AGENTS.md) ·
[dragon-hoard](dragon-rider-store-dragon-hoard/AGENTS.md) ·
[ember-forge](dragon-rider-store-ember-forge/AGENTS.md) ·
[ember-ledger](dragon-rider-store-ember-ledger/AGENTS.md) ·
[goblin-vault](dragon-rider-store-goblin-vault/AGENTS.md) ·
[guild-charter](dragon-rider-store-guild-charter/AGENTS.md) ·
[knot-weaver](dragon-rider-store-knot-weaver/AGENTS.md) ·
[phoenix-nest](dragon-rider-store-phoenix-nest/AGENTS.md) ·
[raven-roost](dragon-rider-store-raven-roost/AGENTS.md) ·
[rune-coffer](dragon-rider-store-rune-coffer/AGENTS.md) ·
[shaman-scroll-v3](dragon-rider-store-shaman-scroll-v3/AGENTS.md) ·
[sorceress-chronicle](dragon-rider-store-sorceress-chronicle/AGENTS.md) ·
[spring-sky-charter](dragon-rider-store-spring-sky-charter/AGENTS.md) ·
[storm-forge](dragon-rider-store-storm-forge/AGENTS.md) ·
[titan-hold-griffin-seal](dragon-rider-store-titan-hold-griffin-seal/AGENTS.md) ·
[titan-hold-phoenix-vault](dragon-rider-store-titan-hold-phoenix-vault/AGENTS.md) ·
[titan-vault](dragon-rider-store-titan-vault/AGENTS.md) ·
[willow-ledger](dragon-rider-store-willow-ledger/AGENTS.md) ·
[wyvern-spring](dragon-rider-store-wyvern-spring/AGENTS.md)

**Other**
- [`src/`](src/AGENTS.md): license resources for `license-maven-plugin`. There is no Java code here.

### Dependency shape

```
dragon-rider-core  <-- every module
   ^-- dragon-rider-test (test scope in stores)
   ^-- dragon-rider-utils-json <-- dragon-rider-webapi <-- dragon-rider-webapi-gryphon-codex
   ^-- dragon-rider-store-rune-coffer <-- store-ember-forge, store-storm-forge
   ^-- dragon-rider-store-guild-charter <-- store-ember-ledger
```

## Architecture in one paragraph

`DragonRider.check(featureId, ctx)` works in these steps:

1. It loads the `Feature` from the `RelicVault`. If the feature is missing and `autoCreate` is on, it creates it.
2. It requires `feature.isEnable()`.
3. If the feature has roles, it asks the `AuthorizationsManager` whether the current user holds one of them.
4. If the feature has a `ToggleDoctrine`, it calls `evaluate(featureId, store, ctx)`.
5. When audit is on, it publishes a CHECK_OK or CHECK_OFF event.

Stores are decorated transparently. With `audit(true)` they are wrapped in `*AuditProxy`, which publishes `Event`s asynchronously to the `EventRepository`. With `cache(cacheManager)` they are wrapped in `DragonRiderCacheProxy`. Configuration can be loaded from the `<dragon-rider>` XML format (`conf/XmlParser`, XSDs in `dragon-rider-core/src/main/resources`).

## Build and test

Use Java 8 (`.java-version` = `1.8.0.162`) and Maven. Run all commands from this folder.

```bash
mvn clean install -DskipTests
```

```bash
mvn test
```

```bash
mvn verify -DskipITs=true
```

```bash
mvn -pl dragon-rider-core test -Dtest=DragonRiderTest
```

- Surefire runs twice. The `test` phase excludes `**/*IT.java`, and the `integration-test` phase runs only `*IT`. IT classes need real backends (Redis, Consul, Mongo, AWS/localstack …), so expect them to fail locally without those services.
- JaCoCo collects coverage. `license-maven-plugin` runs `update-file-header` in `process-sources`, so **a build may rewrite license headers** in `src/main/java` and `src/test`. Do not commit header-only churn by accident.
- `dragon-rider-store-spring-sky-charter` is **not** in `<modules>`. It depends on a missing `dragon-rider-spring-boot-starter`, so a full build skips it.

## Repository-wide conventions

- All Java code lives under the `org.dragonrider.*` packages. Several modules share packages (split packages such as `org.dragonrider.store` and `org.dragonrider.cache`), so check the module path, not just the package.
- Every Java file starts with the Apache 2.0 header. Keep it on new files; the build adds it anyway.
- Java 8 language level. JUnit 4. SLF4J for logging, with logback only in tests.
- New strategy: extend `RevolvingDoctrine`, implement `evaluate(...)`, and read parameters in `init(featureName, Map)`. Strategies are referenced by class name in XML and in stores, so a rename is a breaking change.
- New store:
  1. Create `dragon-rider-store-<name>`.
  2. Extend `AbstractRelicVault`, `AbstractPropertyStore` and `AbstractEventRepository` from core. For key/value backends, implement `store.kv.KeyValueDriver` instead.
  3. Add tests extending the `dragon-rider-test` `*TestSupport` classes.
  4. Register the module in the root `pom.xml`.
  5. Add `db-<name>.png` under `dragon-rider-web/src/main/resources/static/img/db/`.
- Feature/property JSON format: core's `Feature.toJson()` / `JsonUtils` and `dragon-rider-utils-json` must stay compatible. The REST API and the HTTP stores depend on it.

## Known inconsistencies (read before debugging)

- **Package name drift:** about 75 non-Java resources still reference classes as `org.dragon-rider.*` (hyphen), for example XML datasets, SQL fixtures, and `rune-ward/src/main/resources/META-INF/spring.handlers`. The Java packages are `org.dragonrider.*`, so reflection on those strings fails. Fix the string, not the package.
- `TestsDragonRiderConstants.TEST_FEATURES_FILE` is `"test-dragonrider-features.xml"`, but the file in `dragon-rider-test/src/main/resources` is `test-dragon-rider-features.xml`.
- Some Javadoc was copy-pasted and is wrong. Many store tests say "Test to work with PhoenixNest as a store" regardless of backend, so trust class names and `extends` over comments.
- The directory is not its own git repository. It sits inside the `AI4SE_Labs_2026` repo, and `.DS_Store` files are untracked noise.
