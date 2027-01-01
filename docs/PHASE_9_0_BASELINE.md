# Phase 9.0 — entering baseline and preparation

**Evidence checkpoint: 2026-12-30 (operator local date); local acceptance updated 2026-12-31 in section 6.** Review of current 26.3 source and retained release archive, not a 26.4 port, v2 implementation, deployment authorization or new release. See [handoff](PHASE_9_HANDOFF.md), [verification](PHASE_9_VERIFICATION.md) and [threat model](SECURITY_THREAT_MODEL.md).

## 1. Exact entering source

- Supplied archive: `guardian(20261231-012317).zip`, SHA-256 `f67f925eea052ccbd4ad58ef3189647d9ed1e6845d517c6aeb8fc6acca287243`.
- Clean develop HEAD `d829ccf897f329025348534a089cbeba5141c978`, tree `0dde462980e1f7efdc975f57a33f4fea54e16a27`. Unlike the earlier planning archive, this archive includes Git history. Git connectivity check passed (dangling historical objects only).
- Planning commit `dbeca41408fe229809af9bd95112bdbb46a6e6aa`. Two subsequent commits: `0b8465c` (#43, wrapper 9.9.3 → 9.9.4); `d829ccf` (#42, gradle/actions/wrapper-validation 6.4.1 → 6.5.0 in CI and release-candidate workflows). Only three tracked files changed since planning; no runtime source, policy, schema or platform dependency changes.
- The v1.0.3 tag resolves to `a024fa625042c1fbf9ee5706ec38c3dd7a769ff1` and is an ancestor. No Java source diff from that release to entering HEAD. The [public release](https://github.com/BadWolfMC/Guardian/releases/tag/v1.0.3) and retained release metadata agree. Not proof of deployed binary identity.
- Source default 1.0.3; Java 25; Minecraft 26.3; Paper `26.3.build.+`; Velocity API 4.3.0; Fabric Loader 0.19.5, API 0.162.0+26.3, Loom 1.18.2; Geyser API 2.11.2-SNAPSHOT; Floodgate API 2.2.5-SNAPSHOT; LuckPerms API 5.5; SnakeYAML Engine 2.10; JUnit 6.1.3. Existing schema 2, Admission/Protection, Cerberus wire v1 and separate version-2 proxy assertion format are unchanged.
- Wrapper distribution 9.9.4-bin SHA-256 `b2e9488498a2495d12f499d55c9a16fc48b1961ef051d384e13276e333de9f9b`; actual wrapper JAR SHA-256 `621008afc4f5d59357fcf06ffa644dd5aade5e091bdc363742710445f73cdaf8`. Both match [official Gradle checksums](https://gradle.org/release-checksums/). Root wrapper task still set 9.8.1 and old checksum. The companion maintenance patch aligns that task and current-facing README/CONTRIBUTING/DEVELOPMENT/RELEASE_PROCESS references with 9.9.4 without regenerating the valid wrapper or touching historical records. [Gradle 9.9.4](https://docs.gradle.org/9.9.4/release-notes.html) includes security fixes (including Kotlin DSL and repository filtering); do not regress to stale version.

## 2. Evidence ledger

| Evidence class | Result | Limits |
|---|---|---|
| Source-reviewed | Four planning/security documents, relevant source and Git diff; client entrypoints/networking/trust/identity/collector; shared protocol/crypto/manifest/digests; authority adapters, session/connection ownership, admission gate, inspection, quarantine/protection boundary; release tools/build/workflows. | Phase-relevant review, not a line-by-line audit of every unrelated component or transitive dependency. |
| Archive checks (executed) | Git history/connectivity, wrapper SHA-256, both retained release checksum lists, release provenance reconciliation, independent archive/Ed25519 checks below. | Not a Java compile, JUnit result, or current CI run. |
| Automated project tests | NOT RUN: build environment only has Java 21.0.13.1 and wrapper download attempt failed with network unavailable. | No tests executed; neither a test failure nor passed build. No fresh test XML supplied; historical results remain historical. |
| CI | Current workflow reviewed (Linux Java 25 build/test and Windows release-tooling smoke). Retained release provenance identifies an earlier run. | Exact current run and reports not retrievable; fresh CI not verified. |
| Live / operator | BadWolfMC production v1 operation and restored 15-second timeout are operator reports. Historical evidence exists in phase records. | No access to live servers, no new connection, packet capture or staging tests; actual runtimes/backups/deployed artifacts not independently confirmed. Phase 8's incomplete historical record is not silently closed. |

### Retained release 1.0.3

Executed checksum validation against all 7 listed release-input files and all 7 listed release-final files using respective SHA256SUMS manifests. Both passed. Input and final server JARs byte-identical, metadata/provenance hashes match; archive CRC, duplicate entry name, key-like non-class entry and PEM-marker checks passed. Independently recomputed signed Cerberus canonical logical JAR digest and verified Ed25519 signature using retained public key (Python ZIP/hash tooling and cryptography); verified embedded server-auth bundle parses as one Ed25519 public key and matches provenance bundle hash. Signed versus unsigned logical content differs only in expected release-identity and trust-bundle entries. Scoped integrity checks, not a replacement for project Java release verifier or independent authentication of expected operator keys. No private keys requested.

| Retained artifact / key material | SHA-256 |
|---|---|
| Signed Cerberus | `4c4fef28db032b399a151c3b5b95078cd09c718e05bacd9b2d7b0bf6536762` |
| Guardian Paper | `c1d4b8dc4ba1d44f7abb1cf2d70f466c1e304e9962bced17d9fb6b7809e87f69` |
| Guardian Velocity | `8de146870013f1f10c61a1adc13e7161a6f356b4477f3b8532b28ec3b68ebfcb` |
| Release public-key hash (provenance) | `0afc70cd9cf8ad4f5b61ab109b8d93acd4f164cb04cf5bb358783949d4b0ca3b` |
| Embedded server trust bundle | `c8c27b4f879927f3607644f8a1feab5d1b28af4e17ebeec290a24f12aa8c6d42` |

Retained provenance: BadWolfMC/Guardian, run 39526296806 attempt 1, source a024fa625042c1fbf9ee5706ec38c3dd7a769ff1. Match known-good rollback artifacts and approved public trust identities independently on operator side; no keys/config secrets in receipts. Preserve exact release artifacts rather than rebuilding them with a dynamic Paper dependency for rollback.

## 3. Upstream checkpoint (public upstream sources reviewed 2026-12-30)

Research-backed **9.1 candidates**, not changes to properties or compile/live validation. Resolve dependencies and source JARs at actual port date, record exact resolved versions/build IDs and SHA-256 where practical (runtime builds too), and recheck advisories before deployment.

| Component | Upstream observation and proposed 9.1 direction |
|---|---|
| Minecraft | [26.4 final notes](https://www.minecraft.net/en-us/article/minecraft-java-edition-26-4), [26.4.1](https://www.minecraft.net/en-us/article/minecraft-java-edition-26-4-1), released December 17: use 26.4.1 for private comparison, not original 26.4, unless a newer suitable patch exists then. |
| Paper | [Downloads](https://papermc.io/downloads/paper) showed 26.3 build 278 stable/main and 26.4.1 experimental; [26.4.1 API docs](https://jd.papermc.io/paper/26.4.1/) indicated beta build 94. [Project setup](https://docs.papermc.io/paper/dev/project-setup/) uses Java 25 and dynamic `26.4.1.build.+`. Test appropriate supported API/runtime; do not pin individual Paper API builds in source, force production release against experimental Paper, or treat docs as delivery proof. |
| Velocity | [Downloads](https://papermc.io/downloads/velocity) stable 4.4.1 build 1; 4.4.0 introduced 26.4 support, 4.4.1 includes configuration-settings forwarding correction. Candidate 4.4.1 API/proxy ([docs](https://docs.papermc.io/velocity/), [releases](https://github.com/PaperMC/Velocity/releases)). Exact 4.4.1 Maven resolution/API signatures to verify; available 4.4.2-SNAPSHOT Javadoc is not the release contract. Java 25. |
| Fabric Loader | [0.20.1](https://github.com/FabricMC/fabric-loader/releases/tag/0.20.1) latest observed; 0.20.0 fixed a ZIP filesystem intended as read-only being opened read/write. Revalidate exact Loader origin/provider and resource access semantics. |
| Fabric API | [Releases](https://github.com/FabricMC/fabric-api/releases) 0.170.1+26.4.1 observed December 22; 26.4 API adds Mod Protocol API (below). [Fabric networking docs](https://docs.fabricmc.net/develop/networking) and 26.4 API docs support typed configuration/play networking; verify exact version phase events, sender and registry contracts. |
| Loom / Gradle | [Loom 1.20.2 stable plugin marker](https://maven.fabricmc.net/net/fabricmc/fabric-loom/net.fabricmc.fabric-loom.gradle.plugin/1.20.2/) observed; Loom 1.20 moved to Gradle 9.9 ([releases](https://github.com/FabricMC/fabric-loom/releases)). Use existing 9.9.4 wrapper, validate plugin resolution/mapping/build workflow. |
| Integration APIs | [Geyser API](https://geysermc.org/wiki/geyser/api/) 2.13.0-SNAPSHOT and [Floodgate API](https://geysermc.org/wiki/floodgate/api/) 2.2.5-SNAPSHOT documented; current Geyser supports 26.4.1 Java protocol. Verify exact runtime builds/API resolution, update only as required or justified. [LuckPerms developer API](https://luckperms.net/wiki/Developer-API-Usage) 5.5 remains available; no reason yet to change. Keep unrelated dependencies unchanged unless verified compatibility/security issue requires maintenance. |

### Network and disclosure changes

Mojang final 26.4 notes confirm CONFIGURATION-start `minecraft:mod_list` (empty for vanilla), acknowledgment/login encryption/compression lifecycle changes, packet-error disconnect handling and intention/transfer properties. Intention properties are not an authenticated identity channel. Retain application-level authority, existing three trust domains and no private packet interception.

Fabric API release notes document Mod Protocol API added in 0.167.0; it allows mod protocol registration/metadata (including `fabric:mod_protocol_v1`). See [Fabric API source/release tags](https://github.com/FabricMC/fabric-api) and [API Javadocs](https://maven.fabricmc.net/docs/). New review target separate from September intent discussion; do not infer actual wire relationship to vanilla mod_list or that either upstream payload is empty. Do not opt Cerberus into Mod Protocol API or use voluntary metadata as admission/disclosure evidence. Exact 26.4.1 Loader/Fabric API source and Mojang metadata were not retrievable here; September discussion could not be independently reopened. Whether/how exact Loader/API releases populate mod_list is **OPEN**, not established by Javadocs/release notes.

In 9.1 obtain exact release sources/source JARs and inspect registrations, metadata defaults/entrypoints, implementation and payload encoding (search mod_list, ModProtocol and fabric:mod_protocol_v1). Verify local staging traffic with vanilla, Loader alone, Loader+API without Cerberus, Loader+API+Cerberus and a harmless synthetic opt-in mod. Compare actual payloads before/after auth on unrelated-server and Guardian connections. No packet interception added to shipped mod or server; benign fixture and supported API instrumentation only. Document independent upstream behavior; Cerberus cannot vouch for other mods.

### Current security review limits and precautions

- [Oracle November 2026 security advisory](https://www.oracle.com/security-alerts/cspunov2026.html) and [Adoptium releases](https://adoptium.net/temurin/releases/) identify Java4Shell CVE-2026-114938; Temurin 25.0.5.1+2 includes fix. Verify vendor-specific fully patched build (that or later supported security update for Temurin), not merely Java 25. October 2026 CA compromise guidance and subsequent security updates also favor current vendor-supported builds. Verify actual JVM of client/launcher, proxy, each Paper container, CI and offline signer; shell Java is not necessarily game Java.
- Earlier December evidence from Mojang 26.3 / 26.4-rc-2 metadata included LWJGL FreeType `3.4.3-mojang-2.15.0` and Java 25 runtime-epsilon. [FreeType release information](https://freetype.org/) supports library update. Final 26.4.1 metadata and actual launcher-loaded natives remain unverified. Original Discord report still unidentified; hypothesized Minecraft2Shell resource-pack/font incident is not a confirmed connection to Cerberus or clock skew. Fetch official version metadata via [Mojang manifest](https://piston-meta.mojang.com/mc/game/version_manifest_v2.json) and check installed/cached runtime/native versions in clean and updated instances. No exploit reproduction or real account data.
- [Paper security advisories](https://github.com/PaperMC/Paper/security/advisories) and [Velocity security advisories](https://github.com/PaperMC/Velocity/security/advisories) showed no published advisories at review. Not evidence of no vulnerabilities. Direct Fabric advisory pages, exact sourced artifacts, dependency graph/SBOM and full vulnerability scan not verifiable here. Recheck Loader/API/Loom, dependencies and launcher/runtime advisories against actual artifacts at port and release gates. Do not claim comprehensive clearance. Apply genuine current-release urgent fixes separately under SECURITY.md rather than postponing until 26.4.

## 4. Phase 9 refinements from current source review

No production runtime changes proposed in 9.0. Source observations and review/test requirements below are not claims of a remotely exploitable defect in installed 1.0.3. If a current-release defect is reproduced or production artifact disagrees with required trust, stop and prioritize separate remediation.

| Area | Source observation and required design/verification adjustment |
|---|---|
| Pinned vs unpinned | GuardianServerTrustStore treats absent/unavailable embedded roots as empty; whitespace/comment-only bundle can parse as empty too, contrary to broad reading of old "malformed roots error". Retained official JAR has valid embedded pin. Require explicit immutable build/distribution trust contract; verify expected pinned bundle independently at package/runtime, fail closed for missing/empty/corrupt/conflicting pins. Do not infer unpinned mode from missing files/trust failure. Decide deliberate local unpinned model in 9.2. |
| Presence/challenge | V1 can issue challenge before Presence and client can reannounce before validation, including on unrelated servers at PLAY join. V2 waits for valid same-attempt Presence/nonce. Distinguish early observation, explicit one-shot discovery and reannouncement; scope to supported connection/stage. Keep initial measurement on private v1 baseline even though challenge permits reannouncement; instrument initial vs challenge-triggered presence separately. No evidence yet for final transport. |
| Deadline/session | Paper schedules tick deadlines/channel waits; Velocity uses delayed tasks and permission resolution has separate timeout. Runnable might be late. V2 needs explicit monotonic deadline checks before collection/send/accept/allow, deterministic arbitration of deadline vs response and terminal cleanup, no reset from duplicates/phase changes. Start client lifetime at compatible, well-defined attempt boundary; don't inadvertently consume it waiting for unrelated profile resolution. Compare nonce bytes, clone arrays, keep both nonces, UUID, capabilities and authenticated signature profile in domain-separated canonical transcript. |
| Authority correlation | Paper correlates CONFIGURATION/PLAY using unique ready same-UUID candidate and public identity rather than stable native handoff token. Verify ambiguity, same UUID reconnects, no-candidate behavior and cancellation of kicks: deny must not remove quarantine while denied player remains connected. Velocity backend assertion send can fail after proxy allow; backend must remain fail closed. Check supported handoff/ordering/cancellation contracts, never private API; don't await proxy completion from Paper configuration callback and create wait cycle. |
| Data retention | ActiveInspectionSnapshot retains Presence; adding nonce there would inadvertently keep it post-admission unless projected to version/capability metadata. Session/future/scheduled-task closures may also retain full Response/manifest and stale attempts beyond useful life. Ensure terminal inspection snapshots never retain nonces/raw Response/manifest (only existing bounded inspection projection); cancel stale tasks and clear pending sensitive state across disconnect/deny/replacement/timeouts. Test actual retention lifecycle, not merely removal from session map. Preserve authorized active summaries and separate HMAC assertion format/session ID. |
| Manifest and workload | Collector hashes Loader-reported origins before canonical count validation; 512 entries at 512 MiB individual limit is theoretical 256 GiB, and count not validated before hashing. Define aggregate count/bytes/time plus bounded single-flight and failure outcomes before I/O; dedup only with safe stable identity, never omit items into misleading permitted subset. Require true Loader-known eligible archives, not arbitrary regular files; account for ancestor symlinks, Windows junctions/reparse points, null file keys, provider identity and replacement races. Preserve legitimate external installations without broad traversal/remote path selection. |
| Own artifact and logs | Release capability self-read can precede auth; bound own-JAR size/entries/ZIP metadata before readIdentity or canonicalDigest opens/enumerates it. Some exception logs expose local paths. Cap message types before expensive parsing; sanitize reasons/exceptions, no nonce bytes, raw hashes/paths/manifest or persistent tracking IDs in support logs. Prevent signature checks, cache misses or duplicates becoming unbounded remote-triggered workload. |
| Scope / trust domains | Current client uses Loader-known metadata and digests, not access tokens, remote files/commands, raw archive uploads or HTTP telemetry. Keep that scope. Cerberus protocol version 1, proxy assertion format already 2; do not co-migrate HMAC domain or remove timestamp checks. Keep Ed25519 server/release signatures, explicit supported profile, no additional crypto/PQC implementation. |

## 5. Required operator gate and 9.1 handoff

Apply separately reviewed wrapper maintenance patch and documentation patch on entering commit (or review intervening changes). Verify no runtime source/dependency/version changes. Do not regenerate wrapper. Run normal gate with installed patched Java 25 and network dependency access. Example PowerShell from repo root (retain full logs outside repository; correct JAVA_HOME first):

```powershell
git status --short
git rev-parse HEAD
git diff --check
git diff --stat
java -version
$env:JAVA_HOME
.\gradlew.bat --version
if ($LASTEXITCODE -ne 0) { throw 'Wrapper check failed' }

$log = Join-Path (Split-Path (Get-Location).Path -Parent) ("guardian-phase9-0-test-" + (Get-Date -Format 'yyyyMMdd-HHmmss') + ".log")
.\gradlew.bat --no-daemon clean test :guardian-paper:jar :guardian-velocity:jar :cerberus-fabric:build :cerberus-fabric:releaseToolJar *> $log
$buildExit = $LASTEXITCODE
Get-Content $log -Tail 30
"Build exit code: $buildExit; full log: $log"
if ($buildExit -ne 0) { throw 'Baseline gate failed; retain full log' }

$reports = Get-ChildItem -Recurse -File -Filter 'TEST-*.xml' |
  Where-Object { $_.DirectoryName -match '[\\/]build[\\/]test-results[\\/]test$' }
if (-not $reports) { throw 'No JUnit XML reports found' }
$totals = @($reports | ForEach-Object {
  $suite = ([xml](Get-Content -LiteralPath $_.FullName -Raw)).testsuite
  [pscustomobject]@{ tests=[int]$suite.tests; failures=[int]$suite.failures;
    errors=[int]$suite.errors; skipped=[int]$suite.skipped }
})
$totals | Measure-Object -Property tests,failures,errors,skipped -Sum |
  Select-Object Property,Sum
```

Retain XML per module and explicit skip reasons (historical Windows symlink-privilege skips not a blanket exemption). Record committed tree/commit, full JVM vendor/patch, Gradle output, actual resolved dependencies (especially dynamic Paper and integration snapshots), matching successful Linux CI + Windows release-tooling workflow receipts. Existing workflow smoke uses disposable keys; no real signing needed. CI verification means actual run status/report tied to reviewed commit, not existence of workflow.

Operator-side non-invasive checks: confirm existing 26.3 deployment and matching signed-client/Guardian artifacts and approved public trust identities; recorded timeout 15 seconds; actual proxy and all four backend runtime versions/security patch levels, known supported launcher/client runtimes, CI/signer versions; secure backups of configurations/policies/keys (no secrets in receipts), disposable standalone/proxy staging with isolated test worlds/accounts and no production key/data requirements. Record prior available live evidence or explicit historical gaps. Confirm rollback is complete compatible 26.3 world/backups, known-good binaries/config/policy, signed clients and required keys, not reopening a converted 26.4 world in 26.3. Runtime security maintenance, if needed, remains separate from migration.

**Gate state:** source/provenance and security planning review ready; narrow build-maintenance correction prepared (not yet executed by Gradle); upstream candidate matrix recorded. 9.0 OPEN pending successful patched Java 25 baseline, matching CI evidence and operator confirmations for actual runtimes/staging/rollback (including any material security issue requiring separate action). If exact 26.4.1 artifact source/metadata not available now, carry to 9.1 initial research; no unsupported claims about mod_list or runtime delivery. After operator acceptance, begin 9.1 private v1-only platform port, separate commit, dynamic Paper convention, resolved-build receipts, supported API compile review and measured live comparison. No public 26.4 v1 release, no version bump or v2 wire/collector/state change in 9.0. Stop at 9.1 gate before approving 9.2 design.

## 6. Local baseline accepted — 2026-12-31

Operator supplied `guardian(20261231-092004).zip` (SHA-256 `a89bec30b5d8f6b4eb26ed576ed1e6f0add159f360e41b69c7e5f72e7fb8434a`) and `guardian-phase9-0-test-20261231-041432.log` (SHA-256 `d96473e71017c88c3f73f9eba16cc49cc7203c2f8a70ec5bda1311a49213a5f9`). The new archive has no Git metadata; every tracked source/doc file including the new baseline document matches the prior reviewed patched tree `8f662f0d53535981c4f6b0b051c2d3b209c6bfed` byte for byte. The operator's console identifies entering HEAD d829ccf897f329025348534a089cbeba5141c978. No new commit ID claimed.

**Automated-test-verified (operator Windows build; log and XML independently inspected):** Gradle 9.9.4, Oracle JDK 25.0.3+9, 36/36 actionable tasks executed, BUILD SUCCESSFUL in 1m 10s, exit 0; all six modules' tests and requested JAR/release-tool build tasks executed.

| Module | Tests reported | Passed | Failures/errors | Skipped |
|---|---:|---:|---:|---:|
| guardian-core | 145 | 141 | 0 | 4 |
| guardian-protocol | 51 | 51 | 0 | 0 |
| guardian-protection | 20 | 20 | 0 | 0 |
| guardian-paper | 100 | 96 | 0 | 4 |
| guardian-velocity | 62 | 59 | 0 | 3 |
| cerberus-fabric | 30 | 30 | 0 | 0 |
| Total | 408 | 397 | 0 | 11 |

All skips are documented Windows symbolic-link privilege assumptions; no unexamined failures. Gradle launcher/daemon used the user's Java 25 installation even though bare shell java resolved to Java 8 (PATH precedence; wrapper honors JAVA_HOME). The result is valid build evidence, not security-patched-runtime evidence. Update the local Oracle JDK to 25.0.5.1 or newer supported security update before the next build ([Oracle November CSPU](https://docs.oracle.com/en-us/iaas/releasenotes/java-management/jdk-cspu-november-2026.htm)); alternatively use fully patched Temurin. No need to rerun the unchanged 26.3 build solely for that update.

**Gate disposition (operator direction):** accept 9.0 source and automated build baseline; proceed to private 9.1. Current CI run, installed runtime security versions, actual live behavior, and rollback/backup confirmation remain unverified; consolidate those into existing qualification/deployment work rather than requiring a second baseline gate. No new claim of Phase 8 closeout or live verification. Paper experimental/beta status is context only, not a standalone Guardian release blocker; verify actual public API compatibility and specific runtime behavior, and leave world conversion/backup readiness to the normal coordinated server upgrade. Do not release v1 for 26.4.1. See [Phase 9.1 compatibility](PHASE_9_1_COMPATIBILITY.md).
