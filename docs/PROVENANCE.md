# Guardian / Cerberus provenance record

This file records the source/provenance boundary used for the Phase 1A implementation prepared on 2026-09-24.

## Guardian / BrandBlocker lineage

Guardian is a hard fork and substantial rewrite of BrandBlocker by Menacho (`https://github.com/Menacho15/BrandBlocker`), with subsequent BadWolfMC development. The Phase 1A review used the supplied legacy reference archive:

- archive: `BrandBlocker(4).zip`
- SHA-256: `624184728aa379f6f9c895679e41df6dc260051fc8615c9c146ce09d579b8907`
- declared project version: `1.9.4-26.2`
- legacy plugin authors in `plugin.yml`: Menacho, mercurialmusic
- license lineage: GPLv3

BrandBlocker is behavioral/provenance reference material. Guardian does not preserve its delayed `PlayerJoinEvent` architecture, substring-based brand matching, console-command kick path, ignored `enable` setting, or username-prefix trust model.

## Guardian Protection / eZProtector lineage

The original GPLv3 eZProtector lineage is by DoNotSpamPls (`https://github.com/DoNotSpamPls/eZProtector`). The Phase 1A/1B handoff review uses two BadWolfMC eZProtector reference archives:

- current Paper reference: `ezProtector(3).zip`
  - SHA-256: `4e8d2f04ef33384cc1abe5dc2adf68c6726c43cd02b0644c34807f105643f3df`
  - this is byte-identical by SHA-256 to the previously reviewed `ezProtector(2).zip`
  - declared Paper project version: `1.4.0-26.2`
  - repository referenced by the supplied README: `BadWolfMC/eZProtector`
  - license declared by the supplied README: GPLv3
- historical proxy reference: `ezProtector-with-old-velocity-module(2).zip`
  - SHA-256: `cfd01fab6d2ef7c14c2adb7eb74bcb8b988f0cd54a3e0b70f7a0c66fd67a4624`
  - contains the older Velocity and Waterfall modules in addition to the Paper module
  - historical behavior/reference only; the authoritative Guardian contract explicitly excludes carrying legacy proxy Protection techniques into Phase 1B

Neither supplied archive contains Git metadata, so an exact BadWolfMC source commit SHA cannot be established from the archives themselves and is deliberately **not invented here**. Phase 1A incorporates no eZProtector command-protection implementation code. Phase 1B may use the identified GPLv3 BadWolfMC lineage for behavioral/provenance reference while implementing the approved Guardian Protection scope against supported current APIs.

Later AGPL eZProtector continuation code remains outside Guardian's provenance boundary unless licensing is explicitly reconsidered first.

## Phase 1A source archive

The implementation patch is based on the exact supplied Guardian archive:

- archive: `Guardian(20260924-084631).zip`
- SHA-256: `2285162a29a76007ead834c4cca9c2baa7e1e5b1834cd2ec27457eb92f262aea`

The final Phase 1A patch is verified with `git apply --check` against a fresh extraction of this archive before delivery.

## Phase 1A closeout baseline

The repository accepted for Phase 1A closeout and Phase 1B handoff is:

- archive: `Guardian(20260925-012627).zip`
- SHA-256: `5b128bfab97e1fd05a03132132b55c6ee694f1377a4c7bab1b7652a95b72180e`
- project version: `0.1.0-phase1a`
- archived automated results: 49 tests, 0 failures/errors/skips
- operator verification: startup recovery, schema fail-closed behavior, independent Admission/Protection activation, standalone Admission regression, and focused Velocity/Geyser/Floodgate regression all PASS

This is the authoritative implementation baseline for Phase 1B unless a later supplied repository explicitly supersedes it.

## Phase 1B implementation source supplied 2026-09-24

This Phase 1B implementation pass is based on the exact repository archive supplied for the pass:

- archive: `Guardian(20260925-014418).zip`
- SHA-256: `08db5a91d42b59a9d7605d670458a10c13904c4052ab82fb84b81cbb7eab5b15`
- starting project version: `0.1.0-phase1a`
- repository state represented by the archive: Phase 1A complete/live-verified per the included handoff and verification records

The exact eZProtector references supplied to this pass are:

- `ezProtector(4).zip` — SHA-256 `4e8d2f04ef33384cc1abe5dc2adf68c6726c43cd02b0644c34807f105643f3df`; byte-identical to the previously recorded current Paper reference hash
- `ezProtector-with-old-velocity-module(3).zip` — SHA-256 `cfd01fab6d2ef7c14c2adb7eb74bcb8b988f0cd54a3e0b70f7a0c66fd67a4624`; byte-identical to the previously recorded historical proxy reference hash

Phase 1B uses those archives for behavior/provenance review only. The Guardian Protection implementation is written against Guardian's domain boundaries and supported Paper APIs; no later AGPL continuation source is consulted or incorporated.


## Phase 1B closeout baseline — 2026-09-26

The repository accepted for Phase 1B closeout and Phase 2 handoff is:

- archive: `Guardian.zip`
- SHA-256: `caf98f98f1601939222b48ce497b6f0139755f1bec5b048f70d654299c6586e2`
- project version: `0.1.0-phase1b`
- repository test inventory: 73 tests
- operator-reported automated result: clean Java 25 / Gradle 9.7.1 gate PASS; all 73 tests PASS
- operator live result: full Phase 1B verification matrix PASS from a blank-slate Guardian installation

The closeout archive does not retain the terminal build log; the automated result above is therefore recorded as operator-confirmed rather than independently reconstructed from an archived report. The source tree and live verification establish Phase 1B as complete for project handoff.

This is the authoritative implementation baseline for Phase 2 unless a later supplied repository explicitly supersedes it.

## Phase 2 implementation candidate — 2026-09-26

Phase 2 replaces the Phase 0 synthetic Cerberus manifest and response validator with Guardian protocol v1 and a Fabric Loader-backed canonical manifest. Enumeration uses supported Fabric Loader APIs (`FabricLoader.getAllMods`, `ModContainer.getContainingMod`, origin metadata) and deliberately serializes no filesystem paths. The standalone Paper hybrid and Velocity-authoritative transport boundaries are retained.

BRIDGE-001 and BRIDGE-002 are retired in source by this candidate. Final Phase 2 closeout still requires the Java 25 / Gradle 9.7.1 clean gate plus live standalone Paper and Velocity-authoritative verification with representative real Fabric manifests.

## Phase 2 closeout hardening source — 2026-09-26

The final Phase 2 hardening/closeout pass is based on the exact repository archive supplied after successful live protocol-v1 testing:

- archive: `Guardian(4).zip`
- SHA-256: `3be945537ba459d6f1169305ac87760317d6e5704195f607ee4a129d3212430d`
- starting project version: `0.1.0-phase1b`
- supplied archived automated result: 73 tests, 0 failures/errors/skips
- operator result before this closeout patch: Java 25 / Gradle 9.7.1 build PASS
- operator live result: standalone Paper and Velocity-authoritative protocol-v1 matrices PASS with a representative 166-entry real Fabric manifest

The closeout hardening patch changes the project version to `0.1.0-phase2`, tightens Fabric mod-ID and unsigned-16-bit protocol-version representation bounds, expands adversarial tests to 85 total, and records the Phase 2 verification/Phase 3 handoff state. The supplied `Guardian(5).zip` establishes that this Phase 2 baseline subsequently passed the clean Java 25 / Gradle 9.7.1 gate with all 85 tests green.

## Phase 2.5 artifact-identity source — 2026-09-26

Phase 2.5 implementation is based on the exact repository archive supplied after Phase 2 closeout:

- archive: `Guardian(5).zip`
- SHA-256: `958b35fb7dbfeb06dd626a12f926efb33b8d9e8a7fe56f899ca72578ede5d48b`
- starting project version: `0.1.0-phase2`
- supplied Phase 2 automated baseline: 85 tests passing under Java 25 / Gradle 9.7.1
- supplied Phase 2 live baseline: standalone Paper and Velocity-authoritative protocol-v1 verification complete

The Phase 2.5 candidate revises unreleased protocol v1 in place with required exact top-level archive SHA-256, adds the bounded Guardian-managed approved-artifact importer/catalog, advances the project version to `0.1.0-phase2.5`, and expands the source test inventory to 102 `@Test` cases. The final clean Java 25 / Gradle 9.7.1 gate for this exact patched source remains the operator confirmation required for Phase 2.5 closeout.

## Phase 3 policy-engine source — 2026-09-26

The Phase 3 implementation candidate is based on the exact repository archive supplied for this pass:

- archive: `Guardian(8).zip`
- SHA-256: `65fcbb7d5df00549e2af7c9722eea0c8371052521c8b4569492fdd0c4c7f066f`
- starting project version: `0.1.0-phase2.5`
- supplied Phase 2.5 baseline: Java 25 / Gradle 9.7.1 clean gate green at 102 tests and live standalone/Velocity exact-artifact verification complete

The Phase 3 candidate advances the project version to `0.1.0-phase3`, adds the platform-neutral shared Admission policy schema/parser/snapshot/evaluator, optional LuckPerms profile-provider adapters for Paper and Velocity, and replaces Guardian-Velocity's feasibility-era independent admission-policy branch with the shared engine. The source test inventory is 131 `@Test` cases before the operator closeout gate.

Phase 3 introduces SnakeYAML Engine 2.10 as the platform-neutral runtime YAML parser for shared Admission policy. It is an external dependency obtained through Maven Central; no SnakeYAML source is incorporated into Guardian. Paper/Velocity package the runtime library because both may host the shared parser. LuckPerms API 5.5 is compile-only/optional and no LuckPerms implementation code is bundled.

The implementation sandbox could not download the Gradle 9.7.1 distribution and exposed Java 21 rather than the project-required Java 25. Therefore provenance records this pass as an implementation candidate only; `PHASE_3_VERIFICATION.md` defines the clean Java 25 / Gradle 9.7.1 and live checks required for closeout.

## Phase 3 closeout-hardening source — 2026-09-27

The Phase 3 live-verification and closeout-hardening pass is based on the exact repository archive supplied after the initial policy-engine patch and loader-fixture correction:

- archive: `Guardian(10).zip`
- SHA-256: `27c94d694b8dd9eadebb3c2a26c05f1b937fedfd8fb34a35b2f9045cb4ded8d7`
- project version: `0.1.0-phase3`
- operator result before this hardening patch: Java 25 / Gradle 9.7.1 build returned green after the focused Phase 3 loader-test fixture fix
- retained Gradle XML reports in the supplied archive: 131 tests, 0 failures, 0 errors, 0 skipped (Core 52, Paper 30, Protection 20, Protocol 21, Velocity 8)
- operator live result: Velocity configured allow + trusted Paper assertion, explicit mod denial, required-mod version mismatch, exact-hash denial, and standalone Paper parity all behaved according to the shared Phase 3 evaluator

Additional operator-supplied verification inputs for this pass are:

- `rejected_mods.zip` — SHA-256 `9ed714ee29ceb86ebf013989fb0ee4f3fc4fda8fc515578a90bba55cedba3059`; contains four unmodified developer-distributed Fabric mod JARs used only to exercise scanner compatibility. These third-party binaries are not incorporated into or redistributed with Guardian.
- `velocity-policy.yml` — SHA-256 `7bf4929c1a3f80041aa1ced6b05f874bea829160d142be715569e026fd7a2f0c`; operator-created Phase 3 policy used as live configuration evidence only.

The real scanner fixtures showed that the original importer was stricter than the Fabric environment it was intended to inventory: three metadata files contain literal line breaks in human-readable JSON strings, and Replay Mod contains 7,882 archive entries. The closeout hardening aligns metadata compatibility with the current Fabric Loader behavior while retaining Guardian's explicit metadata/size/depth/filesystem bounds, raises the administrative archive-entry ceiling conservatively, and adds generated non-loaded copy/paste policy fragments. No supplied third-party mod JAR is added to repository source or test resources.

## Phase 3 final closeout repository — 2026-09-27

The final Phase 3 closeout evidence is based on the operator-supplied repository after the scanner/message hardening and artifact-test documentation correction:

- archive: `Guardian(20260927-120358).zip`
- SHA-256: `f4dfcf75d76a63ff458537fff80fdb2c418552d43ec51265e12b2d0cd1325f45`
- project version: `0.1.0-phase3`
- retained Gradle XML reports: **134 tests, 0 failures, 0 errors, 0 skipped** (Core 53, Paper 31, Protection 20, Protocol 21, Velocity 9)
- operator live result: genuinely absent required mod produced `MANIFEST_DENIED / REQUIRED_MOD_MISSING` at Guardian-Velocity, with actionable player-facing missing-mod text and configured help URL
- operator live result: the four previously rejected real-world Fabric JARs all import successfully and generate valid `artifact-import-rules.yml` exact-hash blocks; admission succeeds after those reviewed blocks are copied into policy

These results satisfy the remaining Phase 3 portability and closeout conditions. Phase 3 is complete. BRIDGE-004 remains active only for its Phase 5 Velocity operational-productionization scope; BRIDGE-005 remains owned by Phase 4.

## Phase 4 Geyser/Floodgate productionization source — 2026-09-27

The Phase 4 implementation pass is based on the exact repository archive supplied after Phase 3 closeout:

- archive: `Guardian(20260927-225119).zip`
- SHA-256: `0ccb246c8741cc89bd91ab8a0d7e854cd7b7dbe657eb9239fa10917ddbb33e73`
- starting project version: `0.1.0-phase3`
- supplied Phase 3 retained Gradle result: 134 tests, 0 failures, 0 errors, 0 skipped
- supplied Phase 3 live baseline: shared-policy Velocity/standalone verification and artifact-import verification complete

The Phase 4 candidate advances the project version to `0.1.0-phase4`, adds a platform-neutral Bedrock evidence/failure model, productionizes Guardian-Velocity provider failure/disagreement semantics, and adds supported optional Geyser/Floodgate origin discovery to standalone Guardian-Paper. It preserves Velocity as the sole policy authority in proxy mode and retains backend Floodgate only as a diagnostic sanity check.

The current Geyser/Floodgate integration dependencies remain compile-only optional APIs (`Geyser API 2.11.2-SNAPSHOT`, `Floodgate API 2.2.5-SNAPSHOT`). No Geyser/Floodgate implementation code or binaries are incorporated into Guardian.

The candidate also records the pre-Phase-5 operations/observability architecture in the authoritative plan and new Phase 5 handoff: authority-aware command routing, bounded active inspection snapshots, atomic reload/validation surfaces, `NORMAL`/`DEBUG` production logging, the `guardian.command.*` permission convention, and the artifact generated-rule-ID length hardening item.

The Phase 4 source test inventory is expected to be 141 tests before the final Java 25 / Gradle 9.7.1 closeout gate. The implementation sandbox exposed OpenJDK 21 only and did not have the Gradle 9.7.1 distribution cached; network retrieval of the wrapper distribution was unavailable. The required Java 25 gate therefore was not represented as executed here. `PHASE_4_VERIFICATION.md` records the exact operator gate and focused live checks required for closeout.


## Phase 4 final closeout repository — 2026-09-28

The final Phase 4 closeout evidence is based on the operator-supplied repository after the focused architecture-test correction and successful live Bedrock verification:

- archive: `Guardian(20260928-071227).zip`
- SHA-256: `2cfb2b5256a6f679d592938d2b1d0697b78b718b82dc9858a97c762c0a018be1`
- project version: `0.1.0-phase4`
- retained Gradle XML reports: **141 tests, 0 failures, 0 errors, 0 skipped** (Core 57, Paper 34, Protection 20, Protocol 21, Velocity 9)
- operator live result: Velocity Bedrock classified from agreeing Geyser/Floodgate evidence, admitted by shared Bedrock policy, asserted to Paper, and accepted through `PROXY_ADMISSION_VERIFIED` with agreeing backend Floodgate evidence
- operator live result: Velocity Java Fabric/Cerberus remained `JAVA_FABRIC`, verified the representative 166-entry manifest, and preserved assertion-only backend Admission
- operator live result: standalone Paper Bedrock `ALLOW` entered through `BEDROCK_POLICY` without Cerberus
- operator live result: standalone Paper Bedrock `DENY` was rejected through ordinary shared `policy.yml` with `CLIENT_DENIED`

The packaged Paper `config.yml` contains no Bedrock client-policy action and explicitly delegates shared Admission policy to `policy.yml`, so no stale shipping configuration ownership was found during closeout.

These results retire BRIDGE-005. Phase 5 begins with only BRIDGE-003 and BRIDGE-004 active.


## Phase 5 productionization source — 2026-09-28

The Phase 5 implementation candidate is based on the exact operator-supplied repository archive:

- archive: `Guardian(20260928-082622).zip`
- SHA-256: `33b6a16227d57d3da1f5bfefcbfd05839fb74bbe458ca78af9fc9f7335dde5d5`
- starting project version: `0.1.0-phase4`
- retained entering Gradle XML reports: **141 tests, 0 failures, 0 errors, 0 skipped** (Core 57, Paper 34, Protection 20, Protocol 21, Velocity 9)
- entering live baseline: Phase 4 Velocity/standalone Bedrock and Java/Fabric regressions complete; BRIDGE-005 retired

The Phase 5 candidate advances to `0.1.0-phase5` and implements distinct Paper `/guardian` versus Velocity `/guardianv` administration, proxy-local production configuration, production assertion-key provisioning, configurable timing, atomic Velocity reload/validation, bounded active inspection snapshots, `NORMAL`/`DEBUG` logging, authority-correct artifact administration, and deterministic long generated rule IDs. It preserves the shared Phase 3 policy engine and Phase 4 origin semantics rather than replacing them.

This implementation sandbox exposed OpenJDK 21 only. The repository wrapper attempted to retrieve Gradle 9.7.1 but outbound DNS/network access to `services.gradle.org` was unavailable, and no cached Gradle distribution was present. Therefore **no Phase 5 Java 25/Gradle result is claimed here**. The retained 141-test Phase 4 XML is entering evidence only. `PHASE_5_VERIFICATION.md` records the required local/CI gate and focused live checks before BRIDGE-003/004 retirement.

## Phase 5 final closeout repository — 2026-09-29

The final Phase 5 closeout evidence is based on the unchanged operator-supplied green repository after the build-fix, generated assertion-key provisioning redesign, and top-level `policy.yml` layout cleanup:

- archive: `Guardian(20260929-092057).zip`
- SHA-256: `7840744780fda1c45b945df28224dc187fce7082ac2a19cb592748b71cbaddeb`
- project version: `0.1.0-phase5`
- retained Gradle XML reports: **178 tests, 0 failures, 0 errors, 0 skipped** (Core 64, Paper 44, Protection 20, Protocol 21, Velocity 29)
- built artifacts present for Guardian-Paper, Guardian-Velocity, and Cerberus-Fabric at the Phase 5 version
- operator live result: normal Velocity Fabric/Cerberus Admission emitted one concise authoritative `NORMAL` summary and Paper remained silent on successful assertion verification
- operator live result: Paper `/guardian status` and backend `/guardian inspect` reported Velocity authority and trusted backend evidence without receiving the authoritative Fabric manifest
- operator live result: `/guardianv` commands executed successfully in-game after their `guardian.velocity.command.*` nodes were granted through the Velocity LuckPerms instance; the initial denial was an isolated-lab permission-store distinction rather than Guardian routing failure
- operator live result: host-local invalid validation/reload preserved prior runtime state, valid changes applied only to the intended host, and Paper/Velocity artifact authority remained correctly separated
- operator live result: Velocity-generated `proxy-assertion.key` provisioning, matching fingerprints, deliberate backend mismatch rejection, restoration/recovery, and trusted assertions passed
- operator live result: active inspection data was removed on disconnect and did not become historical manifest storage

These results satisfy BRIDGE-003 and BRIDGE-004 retirement conditions. Phase 5 is complete with no active implementation bridge entering Phase 6.

## Phase 6 adversarial-hardening candidate — 2026-09-30

The Phase 6 implementation candidate is reconstructed and continued against the operator-supplied Phase 5 repository baseline:

- archive: `Guardian(20260930-065421).zip`
- SHA-256: `190bccb805766981c16e4edf80308c2f395304352d4068e26642187e37c9c0fc`
- entering project version: `0.1.0-phase5`
- entering authoritative closeout evidence: Phase 5 green at 178 tests with BRIDGE-003/004 retired and no active implementation bridge

During stream-recovery work the operator also supplied a later cumulative in-progress Phase 6 patch that preserved work from the preceding conversation:

- patch: `guardian-phase6-checkpoint-through-server-authentication(2).patch`
- SHA-256: `c05ffef3860f7ceb2b89d6e6df3795c7f6b9418a6534dd41a3c0e6353c9330f8`

That checkpoint was compared against the reconstructed branch and accepted as the later coherent state before further hardening. The resulting candidate advances the source version to `0.1.0-phase6` and adds adversarial session/replay/protocol/provider/inspection/logging/filesystem hardening, optional signed official Cerberus release identity, and optional player-bound Guardian Ed25519 challenge authentication to Cerberus. The trust claims and residual limits are documented in `PHASE_6_IMPLEMENTATION.md` and `GUARDIAN_ADMISSION.md` rather than described as remote attestation.

The current candidate contains a **354-test source inventory** (Core 117, Paper 91, Protection 20, Protocol 50, Velocity 58, Cerberus 18). This is not represented as an executed Phase 6 gate. The implementation sandbox exposes OpenJDK 21 only and cannot retrieve the uncached Gradle 9.7.1 wrapper distribution. Focused pure-Java protocol compilation/smokes, `git diff --check`, and cumulative `git apply --check` against the exact baseline have been used during construction. The required Java 25 / Gradle 9.7.1 gate and focused platform-level live checks remain operator closeout requirements in `PHASE_6_VERIFICATION.md`.


## Phase 6 automated verification gate — 2026-09-30

The Phase 6 automated closeout evidence is based on the operator-supplied repository after the final build-fix slice:

- archive: `Guardian(20260930-103011).zip`
- SHA-256: `513098cae43363090fa3406593a7edfe7c9c55a1779ac0e0f4b01160eb0e2945`
- project version: `0.1.0-phase6`
- environment: Oracle JDK 25.0.3 / Gradle 9.7.1 / Windows 11
- retained Gradle XML reports: **354 tests, 0 failures, 0 errors, 11 skipped**
- module totals: Core 117/0/0/4, Paper 91/0/0/4, Protection 20/0/0/0, Protocol 50/0/0/0, Velocity 58/0/0/3, Cerberus 18/0/0/0 (tests/failures/errors/skipped)
- all 11 skips are JUnit-assumption skips for symlink-hardening cases where the Windows account lacks symbolic-link creation privilege; no unexplained product test is skipped
- built artifact SHA-256 values:
  - Guardian-Paper: `5c932b59ccfe92e32f3e65ffafe647a9761e2943b645b87d81c73aee819a1863`
  - Guardian-Velocity: `2c3b471a71dad738eaebd401ce27a31b9b264eb15714d0aff12d869268de9df8`
  - Cerberus-Fabric: `50db3cb5a7fdfc09f57d664f547791175d5e1e451116317dc6f6e0340b38de12`
- built JAR inspection found no `proxy-assertion.key`, `guardian-server-auth.key`, PEM/private-key entry, or administrator-local private key material

This satisfies the Phase 6 automated Java/Gradle gate. Phase 6 is **not yet closed**: the intentionally small signed-release/server-authentication/quarantine/Velocity live matrix and final post-live review remain required.
## Phase 6 final live closeout repository — 2026-10-01

The final Phase 6 closeout evidence is based on the operator-supplied repository after the live release-signing/ZIPFS corrections and final clean gate:

- archive: `Guardian(20261001-111943).zip`
- SHA-256: `bd7190b66b267bcf4685e17d456f5add3f820829153a178293b1e862f6ba5080`
- project version: `0.1.0-phase6`
- environment: Java 25 / Gradle 9.7.1 / Windows 11
- retained Gradle XML reports: **355 tests, 0 failures, 0 errors, 11 skipped**
- module totals: Core 117/0/0/4, Paper 91/0/0/4, Protection 20/0/0/0, Protocol 50/0/0/0, Velocity 58/0/0/3, Cerberus 19/0/0/0 (tests/failures/errors/skipped)
- all 11 skips remain JUnit-assumption skips for Windows symlink-hardening cases where the current account lacks symbolic-link creation privilege
- final built artifact SHA-256 values:
  - Guardian-Paper: `832a91355ba5ad51896ec2b3f6439987c9c1747236aa3e1d966e637deab606df`
  - Guardian-Velocity: `b514d745a5e6f417f8863a4c027890fa8f7f7fac3e46513b1522663dedd67a41`
  - Cerberus-Fabric (unsigned build artifact): `c8fe1cab3b2e4742efd5ec58d951dc37a351b4c55a72dfa2fc04ec6407ab2099`
- release-signing smoke: PASS after correcting the 26.2 non-obfuscated Loom signing input from `remapJar` to `jar`
- signed-Cerberus standalone happy path: PASS with authenticated Guardian challenge, required trusted release identity, real 166-entry manifest, and `CERBERUS_VERIFIED`
- live trust-anchor portability defect: JDK ZIPFS rejected `LinkOption.NOFOLLOW_LINKS` as a channel-open option; corrected with provider-aware read-only JAR access while preserving no-follow semantics for ordinary filesystem paths, plus a real ZIPFS regression test (raising Cerberus tests from 18 to 19)
- standalone suppressed-response quarantine: PASS; representative movement/bed/container interaction attempts remained contained until `CERBERUS_TIMEOUT`
- wrong Guardian server-authentication identity: PASS for privacy/fail-closed behavior; pinned stock Cerberus withheld its manifest until timeout, and restoration of the original key immediately restored the normal verified path
- Velocity-authoritative signed-Cerberus path: PASS; one proxy evaluation, authoritative bounded `/guardianv inspect`, backend-switch grant reuse, and assertion-only backend `/guardian inspect`
- final post-live security/privacy/code-quality review: PASS; no active implementation bridge or Phase 6 defect requiring further implementation

The mismatch test also identified a non-blocking Phase 7 UX improvement: the Cerberus client log explains that the Guardian challenge is untrusted and the manifest was not disclosed, while the ordinary player-facing disconnect remains the later generic Guardian timeout. Phase 7 additionally owns signing/key workflow ergonomics, public-release configuration evolution/backfill behavior, and the cosmetic duplicated product name in normal plugin-prefixed logs.

This repository closes Phase 6 and is the authoritative baseline entering Phase 7 unless a later supplied repository explicitly supersedes it.


## Phase 7 operations/release-hardening candidate — 2026-10-01

The Phase 7 implementation candidate is based on the exact operator-supplied post-ZIPFS Phase 6 repository archive:

- archive: `Guardian(20261001-114756).zip`
- SHA-256: `1382269cd860e8c4d7c4368e4b187e883b7e38677cef23697235d52264775d28`
- entering project version: `0.1.0-phase6`
- retained entering Gradle XML: **355 tests, 0 failures, 0 errors, 11 documented Windows symlink-privilege skips**
- retained post-ZIPFS signed Cerberus JAR finished-file SHA-256: `20ea9b03da3e9f9c03739eb361304a398e34d9677f465169f26b82b29166e860`

The candidate advances the source default to `0.1.0-phase7` and adds the public schema-2 migration contract, release-manager/key-generation ergonomics, explicit signing output, CI/release-candidate/checksum infrastructure, packaged license/NOTICE material, operations/status/message polish, and the Phase 7 deployment/security/operator documentation set. It does not change the Phase 6 Admission/Protection/protocol/threat-model boundaries.

This sandbox exposes OpenJDK 21 only and cannot bootstrap the uncached Gradle 9.7.1 distribution because outbound DNS/network access is unavailable. Therefore the retained 355-test XML is **entering evidence only**, not a Phase 7 execution result. `PHASE_7_VERIFICATION.md` records the Java 25/Gradle 9.7.1 gate, final artifact hashes, representative supported upgrade test, and focused live checks still required before Phase 7 can close.

## Phase 7 operator verification / closeout candidate — 2026-10-05

Operator verification continued against:

- archive: `Guardian(20261005-110553).zip`
- archive SHA-256: `41575549b9d1075c1d93906c4276bb44a1b249fc7c922ad62c431a98f72915f1`
- source default: `0.1.0-phase7`
- Gradle wrapper: `9.7.1`
- Java target/toolchain: `25`
- retained Gradle XML: **365 tests, 0 failures, 0 errors, 11 skipped**
- module totals: Core 122/0/0/4, Paper 94/0/0/4, Protection 20/0/0/0, Protocol 50/0/0/0, Velocity 60/0/0/3, Cerberus 19/0/0/0 (tests/failures/errors/skipped)

Retained candidate artifact SHA-256 values before the final metadata/ergonomics patch:

- Guardian-Paper `0.1.0-phase7`: `7c11d9b3e052c11e595a29c2a24cc7f04d696143750e18fb6e1a579652d08578`
- Guardian-Velocity `0.1.0-phase7` JAR file: `3585ca25c5fffec25e87e3fc95435cb022959ae40925f3e0ab3c08703605d969`
- Cerberus-Fabric unsigned `0.1.0-phase7`: `946d1d9277333ee0acb457bf34a7743eb8f48bdf49f0579ed70d6a6779a1b683`
- Cerberus-Fabric signed smoke finished JAR: `2353916140070080393cf51e93a6c82e14392e688e4dab9b3826969995eced36`
- Cerberus signed smoke canonical SHA-256: `103ebc6bf2a424f49ffc92d7772f9be94278cb6babae3a1d34b4c6982e9971ef`

Operator live/release verification passed clean standalone Paper status/validate/reload, clean Velocity status/validate/reload behavior, a representative final Phase 6 schema-1 → schema-2 upgrade with preserved administrator values and exact backup plus idempotent second startup, release-key generation, Guardian server-authentication key generation, Cerberus signing, checksum generation, the Velocity-authoritative signed-Cerberus 166-entry happy path, and the intentional Guardian server-authentication mismatch/fail-closed timeout UX.

The clean Velocity status check exposed one final release-metadata defect: `GuardianVelocityPlugin.VERSION` remained the hard-coded Phase 6 string even though Gradle produced a Phase 7 JAR filename. The first closeout correction replaced that string with generated Java build information; the later final closeout baseline superseded that intermediate approach with Gradle-expanded `velocity-plugin.json` metadata plus runtime loaded-plugin metadata lookup, eliminating the generated-source/IDE lifecycle issue. Release-manager feedback also prompted automatic `cerberus-fabric-<version>-signed.jar` naming when an explicit output directory is used, plus a plain-language release walkthrough.

Those closeout changes required one final Java 25 / Gradle 9.7.1 rebuild and `/guardianv status` confirmation before formal closure; that requirement was satisfied by the final baseline recorded below. They did not require repetition of the Phase 6 adversarial/live matrix.


## Phase 7 formal closeout baseline — 2026-10-05

The repository accepted as the final Phase 7 baseline and entering Phase 7.5 is:

- archive: `Guardian(20261005-120941).zip`
- archive SHA-256: `caf5b57930b6cad2c0a36e7c6d941e4f0ff099814280ec8bebde2448007b5b24`
- source default: `0.1.0-phase7`
- environment: Java 25 / Gradle 9.7.1 / Windows 11
- retained Gradle XML: **366 tests, 0 failures, 0 errors, 11 skipped**
- module totals: Core 122/0/0/4, Paper 95/0/0/4, Protection 20/0/0/0, Protocol 50/0/0/0, Velocity 60/0/0/3, Cerberus 19/0/0/0 (tests/failures/errors/skipped)
- final unsigned distributable hashes:
  - Guardian-Paper `0.1.0-phase7`: `7c11d9b3e052c11e595a29c2a24cc7f04d696143750e18fb6e1a579652d08578`
  - Guardian-Velocity `0.1.0-phase7`: `6cf3b7dabea8b88b1415d57d0ebcf2158d05e95970d90a1aea15b46429184cf4`
  - Cerberus-Fabric unsigned `0.1.0-phase7`: `946d1d9277333ee0acb457bf34a7743eb8f48bdf49f0579ed70d6a6779a1b683`
- latest post-helper signed smoke (operator-generated, not retained in this final ZIP): `cerberus-fabric-0.1.0-phase7-smoke-signed.jar`, finished-file SHA-256 `fda05ddb12560d313941ff7e7dfcda0dd5e4e10b98acc9ef1170f03e3c2f4aaa`, canonical signer SHA-256 `103ebc6bf2a424f49ffc92d7772f9be94278cb6babae3a1d34b4c6982e9971ef`

Final closeout verification confirmed clean Paper/Velocity operation, supported schema migration, release/key/checksum helper behavior, version-bearing signed-JAR naming, signed-Cerberus Velocity Admission, server-authentication mismatch privacy/fail-closed behavior, and metadata/version parity across Paper, Velocity, and Cerberus. Velocity's intermediate hard-coded/generated-Java version approaches were replaced by build-time `velocity-plugin.json` resource expansion plus runtime loaded-metadata lookup; Paper retains its equivalent `plugin.yml`/`PluginMeta` model. No active implementation bridge remains.

The operator's ZIP intentionally contained a root-level `velocity-plugin.json` extracted manually for inspection. That file is not project source and is excluded from this accepted source baseline; the authoritative resource remains `guardian-velocity/src/main/resources/velocity-plugin.json`.

Phase 7 is formally closed. Phase 7.5 owns final production-readiness, GitHub-preparedness, hardening/testing, and documentation cleanup on Minecraft 26.2 before Phase 8 begins the 26.3 port.


## Phase 7.5 production-readiness implementation candidate — 2026-10-05

The Phase 7.5 implementation pass is based on the exact operator-supplied repository archive:

- archive: `Guardian(20261005-205156).zip`
- SHA-256: `222ea62b46eb640930e445dfed0abfe600a8af8e17577c857fa4fef7475f6af5`
- entering source default: `0.1.0-phase7`
- entering authoritative Phase 7 evidence: **366 tests, 0 failures, 0 errors, 11 documented Windows symlink-privilege skips**
- supplied Cerberus icon: `cerberus-voxels-128.png`, SHA-256 `0dbbe543c8261be37278ba58e12ba2eec075fffe280b5ea909a347c8f67db352`

Phase 7.5 does not change the completed Guardian security/protocol architecture. The implementation hardens the release provenance chain so offline signing consumes the exact CI-built unsigned Cerberus artifact; adds final signature/version/trust-anchor/release-set verification; enables both packaged Guardian domains by default; adds the Cerberus mod icon; introduces minimal public GitHub maintenance material; rewrites the repository landing/release flow; and adds the production deployment/rollback/key-recovery runbook.

The release-signing private key remains outside GitHub Actions and outside the repository. Release-input/output staging directories remain ignored local/build artifacts rather than tracked source. This initial Phase 7.5 candidate retained the Phase 7 source default; the later operator follow-up below deliberately advances the source default to `1.0.0` as release-readiness cleanup without publishing a release.


## Phase 7.5 operator follow-up candidate — 2026-10-05

This follow-up is based on the operator-supplied post-checkpoint repository archive:

- archive: `Guardian(20261006-001005).zip`
- SHA-256: `a5b54705c6a8c0ae012b25b90f7f44331def053efd6b7476ac10120c55e96df4`
- entering source default: `0.1.0-phase7`
- operator Java 25 gate result before this follow-up: two stale expectation failures (`Phase6FilesystemHardeningTest.conventionalPrivateInfrastructureKeysAreIgnoredByGit` and `GuardianRuntimeManagerTest.loadsVersionedImmutableProductionSnapshot`) and no reported production-code failure

The follow-up preserves the operator's README edits, corrects those stale expectations, fixes ambiguous PowerShell `$name:` interpolation in release-manager error strings, expands the public README permission inventory from the actual permission constants/evaluator surfaces, clarifies that `guardian.protection.visibility.bypass` is the aggregate visibility permission without a required trailing wildcard, and advances the repository source default to `1.0.0` across all modules as a release-readiness cleanup. Historical Phase 7 artifact/version records above remain unchanged.


## Phase 7.5 real release rehearsal and final hardening input — 2026-10-06

The first end-to-end public-release rehearsal used the real GitHub Actions release-input for:

- repository: `BadWolfMC/Guardian`
- source commit: `b4c34e136118eb84590d109e52d7a0531dd7764c`
- workflow run ID / attempt: `37404931565` / `1`
- rehearsal version: `1.0.0-rc.1`
- CI unsigned Cerberus SHA-256: `9b79ea54aa5b7ff5943e5cdacdb60cac771cda3151e24d5a13743563183bb52b`
- CI release-tool SHA-256: `40528cb96982b60d7e1364d3dbfa2a144e8163e5602fb60158327c6058777260`
- final signed Cerberus SHA-256: `be8454982a7d4b3e4a732dd18ad22de0192573471c17287d501caf7c8381ca03`
- final Guardian-Paper SHA-256: `8788b71e01b9daea3a23d5caa84096b73ec32b7d0110739f0c0db2ce43924f8d`
- final Guardian-Velocity SHA-256: `bddf7bb6c7511371623fc46bfaf16a06da563fae87c3f854e5a0a8b53dc0560b`
- release public-key file fingerprint recorded by provenance: `0afc70cd9cf8ad4f5b61ab109b8d93acd4f164cb04cf5bb358783949d4b0ca3b`
- server-auth trust-file fingerprint: `c8c27b4f879927f3607644f8a1feab5d1b28af4e17ebeec290a24f12aa8c6d42`

The downloaded input checksums and final checksums matched. Paper and Velocity remained byte-identical to CI. Independent inspection confirmed that the signed Cerberus logical contents differed from the unsigned CI input only by the intended Guardian release-identity and embedded server-authentication trust resources. The operator-reported Java 25 / Gradle 9.7.1 gate immediately preceding the rehearsal was green at 374 tests with zero failures/errors and the same 11 documented Windows symlink-privilege skips.

The source archive supplied for the post-rehearsal hardening pass is:

- archive: `Guardian(20261006-040456).zip`
- SHA-256: `4161e5c793c45b58e69b0d88e03adf28c4c962f8787fa184aa408ff65c6a2b81`
- intentionally omits retained `build/` and `.gradle/` state while retaining the rehearsal `release-input/` and `release-final/` directories for audit

The post-rehearsal hardening adds centralized/aligned SemVer validation, publication/checking of the Cerberus release public key, a disposable-key Windows PowerShell CI release smoke, less noisy diagnostic test-report upload behavior, documentation closeout cleanup, and readability-only formatting of selected compressed helper/protocol classes. These source/tooling changes intentionally require a fresh RC/finalization rehearsal before any candidate is publishable; the earlier rehearsal remains provenance evidence, not the final release candidate.

## Phase 7.5 final closeout — 2026-10-06

The formal Phase 7.5 closeout is based on the operator-supplied final audit archive:

- archive: `Guardian(20261006-092842).zip`
- SHA-256: `eb62745b680bbe9bce75027421ce232903a95fc1a7076ac72c7da53efb7992f1`
- retained Java 25 Gradle XML: **376 tests, 0 failures, 0 errors, 11 documented Windows symlink-privilege skips**
- module totals: Core 122/0/0/4, Paper 97/0/0/4, Protection 20/0/0/0, Protocol 50/0/0/0, Velocity 60/0/0/3, Cerberus 27/0/0/0 (tests/failures/errors/skipped)

Normal GitHub CI completed the Java 25 gate and the dependent Windows PowerShell release-tooling smoke. The Windows job's post-job Gradle cache save emitted non-gating locked-file warnings after the release smoke itself had succeeded; this is retained as runner/cache-cleanup noise rather than treated as a Guardian release failure.

The fresh final-hardening Release Candidate/offline-finalization rehearsal used:

- repository: `BadWolfMC/Guardian`
- source commit: `ddcad249c4837fdcf68c1c3a00d8fda0ecbb2da5`
- workflow run ID / attempt: `37418021934` / `1`
- rehearsal version: `1.0.0-rc.2`
- `RELEASE_INPUT.json` SHA-256: `dade8110079feedd60002934b26dab3c0c5a18902f112febaf814fba7a54e47d`
- `SHA256SUMS-CI.txt` SHA-256: `da4ad3514b9f9f6ffce8bf55643bc943db30bae374c739d6cfc185dd2e628896`
- CI unsigned Cerberus SHA-256: `da717d484df47532c12025ee8f49782671cd23fc0fcbe642618c65ba57fb0152`
- CI release-tool SHA-256: `1c30f9337d095ee56b0cb43e01d7882bd73850fe43a85bca449ebe957eaa0867`
- final signed Cerberus SHA-256: `81341cc1ef23755ccadadc26901f0ad44187ef668d30f24ea8ab77e6ae2ad185`
- final Guardian-Paper SHA-256: `72ce503a173ed43e52d42fa89770bfad2bfdf98b07264417d9436192a7ff0dcd`
- final Guardian-Velocity SHA-256: `f29a883bee9b553191b9847ab0b4aa6061f7607f3a4177dbe887e174707a8e3c`
- release public-key SHA-256: `0afc70cd9cf8ad4f5b61ab109b8d93acd4f164cb04cf5bb358783949d4b0ca3b`
- server-auth trust-file SHA-256: `c8c27b4f879927f3607644f8a1feab5d1b28af4e17ebeec290a24f12aa8c6d42`
- final `RELEASE_PROVENANCE.txt` SHA-256: `2e015217335b59c1619e1667c2118150532c7d8d95a5a67fbb1a191e34f6dba5`
- final `SHA256SUMS.txt` SHA-256: `84456fb63f1dfb3400a02937d09a1dca8c9de06573cc85a279743af8f15a474c`

The rc.2 input and final checksum files both reverified completely. Final Paper/Velocity are byte-identical to CI; signed Cerberus is the exact checked unsigned CI artifact plus only the intended signed release-identity and Guardian server-auth public-trust resources. The public release-key file is included in the final eight-asset set and is itself checksummed. No private-key-like resource, private PEM material, or administrator-local filesystem path was found in the final distributables.

Focused live verification passed for Velocity/Paper status and files-only validation, Vanilla, OptiFine, signed Fabric/Cerberus policy deny -> atomic policy reload -> allow, authoritative inspection, backend switching without transferring manifest authority to Paper, Guardian Protection execution/namespace/visibility behavior, Paper reload, and rc.1 -> rc.2 rollback/recovery. Real-checkout Git hygiene was clean and `gradlew` remained tracked with mode `100755`.

Phase 7.5 is therefore formally closed on Minecraft/Paper/Fabric 26.2. Phase 8 is unblocked by this prerequisite, while remaining a separate 26.3 platform-port effort subject to its own Paper-26.3 stability/readiness gate.


## Final 1.0.0 public-release preparation — 2026-10-06

The post-Phase-7.5 release-preparation pass is based on the operator-supplied repository archive:

- archive: `Guardian(20261006-102018).zip`
- SHA-256: `e99661653f9c50d135cbc5dfc2f6511bca4571d8404a6fffd0b71443e4785205`
- source default entering/final: `1.0.0`
- retained operator Java 25 gate before this pass: **376 tests, 0 failures, 0 errors, 11 documented Windows symlink-privilege skips**

This pass is release cleanup rather than a new architecture phase. It removes the verification-only `guardian.cerberus.dev.*` fault-injection/protocol/manifest switches from the public Cerberus client, removes the remaining production-source test-only Velocity session constructor, replaces release-facing pre-public/development wording with stable-product wording, and updates stable `1.0.0` examples in the release/operator documentation. The supported standalone CONFIGURATION + PLAY fallback, protocol v1, schema 2, Admission/Protection authority boundaries, signed Cerberus provenance, Guardian server authentication, and three-key-domain model are unchanged.

Because runtime source changes in this pass, the retained 376-test build and `1.0.0-rc.2` artifacts remain historical verification/rehearsal evidence only. The actual `1.0.0` public release must be built/tested from the final post-cleanup commit through the normal GitHub release-input -> offline finalization -> verification -> draft-release smoke path.

## Phase 8 26.3 port input and compatibility candidate — 2026-10-06

The Phase 8 compatibility/port pass is based on the exact operator-supplied archive:

- archive: `Guardian(20261006-225143).zip`
- SHA-256: `0c8a43e7ab7c74a2b7ee6b881eab8bee2a1fbf14860a33f49596e63ed40e799d`
- entering source default: `1.0.1`
- entering platform target: Minecraft/Paper/Fabric 26.2
- retained Gradle XML: **378 tests, 0 failures, 0 errors, 11 documented skips**
- retained finalized release: `1.0.1`
- retained release source commit: `ce03f99d2f33a3256268d7814443c596533f75bb`
- retained release workflow run ID / attempt: `37480780048` / `1`
- retained signed Cerberus SHA-256: `402fd557014e577abbc388157a521dc507e922fb94340186e2c5f6cc2a27847b`
- retained Guardian-Paper SHA-256: `ab8670605b3f2b7cd2928163d54511b17d71709ef14b5026afd29a03e4da5940`
- retained Guardian-Velocity SHA-256: `c857b4cfa02ea1f8cb551340246f9a45d6aa067e2478348f5c060f066dd26302`
- retained release public-key SHA-256: `0afc70cd9cf8ad4f5b61ab109b8d93acd4f164cb04cf5bb358783949d4b0ca3b`
- retained server-auth trust-file SHA-256: `c8c27b4f879927f3607644f8a1feab5d1b28af4e17ebeec290a24f12aa8c6d42`

The retained `release-final/SHA256SUMS.txt` re-verifies completely against the supplied 1.0.1 release directory. The operator has separately confirmed that the Phase 8 handoff's prerequisite stable `1.0.0`/26.2 public release was published and retained; the development archive is not treated as the canonical record of that external GitHub publication event.

The compatibility review selects `1.0.2` as the Phase 8 release line and targets Minecraft 26.3, Paper `26.3.build.+`, Fabric API `0.162.0+26.3`, and Fabric Loom 1.18.2 while retaining Java 25, Gradle 9.7.1, Fabric Loader 0.19.5, Velocity API `4.2.1-SNAPSHOT`, Geyser API `2.11.2-SNAPSHOT`, Floodgate API `2.2.5-SNAPSHOT`, and LuckPerms API 5.5. No protocol, schema, trust-domain, manifest-ownership, or Admission/Protection authority change is introduced by this candidate.

The current execution sandbox has Java 21 rather than the required Java 25, so this provenance entry intentionally does **not** claim a post-port Gradle build result. The Java 25 gate and focused 26.3 live evidence remain open in `PHASE_8_VERIFICATION.md`; final 1.0.2 release provenance/checksums must be recorded only after those gates pass.

## Guardian 1.0.3 release-candidate build-tool alignment — October 2026

This narrow maintenance change aligns the root Gradle wrapper task with the already-checked-in Gradle 9.8.1 distribution/checksum and updates the shared Velocity API compile/test dependency from `4.2.1-SNAPSHOT` to the unqualified version `4.3.0` (no individual proxy server build pinned). The current-facing README, contribution, development, release, and Velocity installation docs and the exact-version architecture test are updated to match. Prior Phase 8 candidate documents remain dated historical evidence.

The operator independently reported a successful Java 25 `clean test :guardian-paper:jar :guardian-velocity:jar :cerberus-fabric:build` with `-Pvelocity_api_version="4.3.0"` before the default property was updated (`BUILD SUCCESSFUL`, 35 tasks executed). The updated default dependency must still pass the ordinary complete build in CI/local verification before release. A live Velocity 4.3.0 admission/session smoke is separate from this compile/test evidence. No product-version change, runtime logic, signature/authentication, wire-protocol, or policy-schema modification is included.

## Phase 9.0 entering baseline — 2026-12-30

See [PHASE_9_0_BASELINE.md](PHASE_9_0_BASELINE.md) for exact source archive/hash, clean develop checkpoint, retained 1.0.3 release checksum/provenance/signature checks, upstream references, and pending build/CI/operator evidence. Dependabot advanced checked-in Gradle to 9.9.4 and CI/release wrapper-validation to 6.5.0; separate narrow maintenance aligns the root wrapper task and current-facing docs. No runtime source, protocol, schema or dependency change. No new Java 25 project test result or live verification is claimed.

### 2026-12-31 local baseline acceptance and private port

Operator Windows build at the exact previously reviewed 9.0 content passed: 408 reported, 397 passed, 11 Windows symlink-privilege skips, zero failures/errors. See baseline section 6 for archive/log hashes and per-module receipts. No fresh CI/live claim. Private 9.1 target changes only platform coordinates, metadata and corresponding existing architecture expectations; no protocol or runtime implementation changes are made by the initial patch. See [Phase 9.1 compatibility](PHASE_9_1_COMPATIBILITY.md).

### 2026-12-31 private 26.4.1 build and Fabric source review

Exact previously reviewed tree matched supplied source; all 408 JUnit cases retained the 9.0 outcomes (397 passed, 11 documented skips, zero failures/errors). Private artifact CRC, metadata and SHA-256 receipts and specific Fabric source findings are in [PHASE_9_1_COMPATIBILITY.md](PHASE_9_1_COMPATIBILITY.md); CI, live transport and actual wire observation remain pending. No runtime Java changes or release authorization.
