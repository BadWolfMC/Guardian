# Phase 9.1 — private Minecraft 26.4.1 comparison

**2026-12-31 — platform-only candidate, local build and Fabric source review accepted; live transport comparison pending.** [9.0](PHASE_9_0_BASELINE.md#6-local-baseline-accepted--2026-12-31) is accepted locally (408 reported JUnit cases, 397 passed, 11 documented skips). Keep this v1 port local/private, not published or deployed to the public network. Do not run the public release workflow, tag, upload, or use production keys for this comparison.

## Scope

- Update the Minecraft/Paper/Fabric target to 26.4.1, Paper API to dynamic `26.4.1.build.+`, Velocity API to 4.4.1, Loader to 0.20.1, Fabric API to 0.170.1+26.4.1, Loom to 1.20.2, Geyser API to 2.13.0-SNAPSHOT (current documented provider API); keep Floodgate, LuckPerms, shared dependencies and Gradle wrapper unchanged. Paper minor plugin api-version is supported ([plugin.yml](https://docs.papermc.io/paper/dev/plugin-yml/)); no individual Paper build pin. [Fabric release](https://github.com/FabricMC/fabric-api/releases/tag/0.170.1%2B26.4.1), [Loom marker](https://maven.fabricmc.net/net/fabricmc/fabric-loom/net.fabricmc.fabric-loom.gradle.plugin/1.20.2/), [Geyser API](https://geysermc.org/wiki/geyser/api/). Local compile passed (see receipt below); exact dynamic Paper resolved build and staged runtime versions still to record.
- Match Paper and Cerberus platform metadata and update existing exact-version architecture assertions, without adding tests. Public installation requirements continue to describe released 1.0.3 on 26.3; source comparison is not a new release. Use an explicit private artifact label `1.0.3-phase9.1` (not a final SemVer decision).
- No runtime Java, protocol, manifest, admission/policy, Protection, key/signing, comments/examples in unrelated fixtures, or configuration schema change in initial port. Fix only demonstrably necessary public API incompatibilities if the build identifies them. Retain v1 challenge clock behavior and transport exactly for comparison; do not implement v2 until evidence informs the design.

## One local build receipt

Use a patched Java 25 JDK before building (Oracle 25.0.5.1 or later supported security patch; alternatively Temurin 25.0.5.1+2 or later). Confirm JAVA_HOME and shell PATH independently. Do not uninstall a legacy Java installation. From repo root:

```powershell
& (Join-Path $env:JAVA_HOME 'bin\java.exe') -version
.\gradlew.bat --version
$log = Join-Path (Split-Path (Get-Location).Path -Parent) ("guardian-phase9-1-test-" + (Get-Date -Format 'yyyyMMdd-HHmmss') + ".log")
.\gradlew.bat --no-daemon "-PguardianVersion=1.0.3-phase9.1" clean test :guardian-paper:jar :guardian-velocity:jar :cerberus-fabric:build :cerberus-fabric:releaseToolJar *> $log
$buildExit = $LASTEXITCODE
Get-Content $log -Tail 30
"Build exit code: $buildExit; full log: $log"
```

Retain log, test XML and exact source content together. Record actual resolved Paper build from dependency insight, Velocity API resolution and staged runtime versions (not a dependency lock/pin).
```powershell
.\gradlew.bat -q :guardian-paper:dependencyInsight --dependency paper-api --configuration compileClasspath
.\gradlew.bat -q :guardian-velocity:dependencyInsight --dependency velocity-api --configuration compileClasspath
```

Do not require a separate full 26.3 rerun or a CI execution for every draft slice. Run normal CI and release-tool smoke on the eventual qualified tree; report any already available relevant CI receipt separately.

## Accepted local build and archive receipt — 2026-12-31

The operator's full log and source archive were reviewed independently. The ZIP does not contain Git history; all tracked files match reviewed tree `039e31617ba0f5046962e1be3351bc285ace3b5e` byte for byte. No new commit or CI result claimed.

- Archive `guardian(20261231-100011).zip`: SHA-256 `692debf7da5e622309e6aee11484809686fc75a9d80ef022e9554c32a3b41bcb`.
- Log `guardian-phase9-1-test-20261231-045416.log`: SHA-256 `0105fb49fc0bcfa4364abfd306d9d1ebfbc92059f19d2f345d377738f3d0a81b`.
- Operator confirmed Oracle Java 25.0.5.1+4 via JAVA_HOME before the build (old Java 8 remained installed; PATH previously selected it). Exact Gradle daemon JVM output not separately supplied for this receipt; compilation and all Java 25 tests completed. No need to repeat this build.
- Fabric Loom 1.20.2; `BUILD SUCCESSFUL` in 1m 46s, all 36 actionable tasks executed, exit 0. All six module JUnit XML sets inspected (80 suites); all 11 skips were Windows symbolic-link privilege assumptions.

| Module | Reported | Passed | Failed/errors | Skipped |
|---|---:|---:|---:|---:|
| guardian-core | 145 | 141 | 0 | 4 |
| guardian-protocol | 51 | 51 | 0 | 0 |
| guardian-protection | 20 | 20 | 0 | 0 |
| guardian-paper | 100 | 96 | 0 | 4 |
| guardian-velocity | 62 | 59 | 0 | 3 |
| cerberus-fabric | 30 | 30 | 0 | 0 |
| **Total** | **408** | **397** | **0** | **11** |

The four uploaded private artifacts passed ZIP CRC checks. Paper metadata specifies 26.4.1, Cerberus metadata targets ~26.4.1 and Loader >=0.20.1, and server / client version-bearing metadata is 1.0.3-phase9.1. Unsigned comparison artifact hashes:

| Artifact | SHA-256 |
|---|---|
| guardian-paper-1.0.3-phase9.1.jar | `e8ddf0a4a0a2c7d97b7b8e0e5eec32bd1b05f28aa3d4939bcca184a5a7f55a79` |
| guardian-velocity-1.0.3-phase9.1.jar | `af7c826570154d27754d565b76c9217c86c2b920219e56833064ebc38312c737` |
| cerberus-fabric-1.0.3-phase9.1.jar | `43d2fd7137c2d40cacbd030463ab9561f8281ebe132b17b86ffab319b4d5247e` |
| cerberus-release-tools-1.0.3-phase9.1.jar | `3b524356cc126b6cbf8aef17baa37c206767e6f53edde6827d331879d03fcaca` |

**Scope:** build/test and packaging receipt is accepted; no statement of production readiness, live handshake behavior or pinned release verification. Future source uploads need only the tracked source/config/docs plus the module `build/test-results/test/TEST-*.xml` files (or a separate reports ZIP) and the external build log. Include build/libs only when inspecting artifacts/release qualification, not on every patch. Exclude .gradle, .git (unless requested for commit/history verification), generated classes/caches, worlds/configs, private keys, actual player data and logs unrelated to the test.

## Fabric 26.4.1 privacy source review

Supplied exact-version public source archives reviewed 2026-12-31:
- Loader 0.20.1 `fabric-loader-0.20.1.zip` SHA-256 `7cc0d2fd9100281b2e85bf769899d113ed9c427c7fa28f1a5d7081c8e6b71ea8`.
- API 0.170.1+26.4.1 `fabric-api-0.170.1-26.4.1.zip` SHA-256 `516b6dd793014dd9f7ebb5aec048d73ae522258844a2e023850ff1554ccb54f0`.

[Mojang's final 26.4 notes](https://www.minecraft.net/en-us/article/minecraft-java-edition-26-4) describe its vanilla CONFIGURATION `minecraft:mod_list` as empty absent third-party population. Searches across supplied Loader and Fabric API sources for the channel, mod-list payload types, mod-list references and Loader inventory consumers found no path populating that vanilla payload. Loader's mod-list routines are local diagnostics. This supports the expected empty vanilla payload with the reviewed versions and no other mod populating it; **source evidence only**, not a packet capture or an audit of every dependency, launcher or installed mod. Cerberus neither implements nor registers the vanilla payload. Do not intercept, suppress, or rely on it.

The new Fabric API module is separate. Paths relative to the Fabric API archive:
- `fabric-mod-protocol-api-v1/src/main/java/net/fabricmc/fabric/impl/modprotocol/ModProtocolLocator.java`: iterates Loader's mod containers locally; adds only those with explicit `fabric:mod_protocol_v1` custom metadata. Others return immediately. Programmatic opt-in is via `ModProtocolRegistry`.
- `.../ModProtocolInit.java`, `.../ModProtocolManager.java` and `.../payload/{ClientboundModProtocolRequestPayload,ServerboundModProtocolResponsePayload}.java`: separate CONFIGURATION `fabric:mod_protocol/request/v1` and `fabric:mod_protocol/response/v1` payloads; validation intersects requested protocols with locally registered ones. No automatic full mod inventory. No production metadata or registration call opting the supplied Fabric API modules into this protocol was found.
- `fabric-mod-protocol-api-v1/src/client/java/net/fabricmc/fabric/impl/modprotocol/client/ClientModProtocolInit.java`: handler answers a request with compatible registered IDs and versions, or may additionally report missing required server protocols on a mismatch. This exchange is not gated by Cerberus's pinned Guardian authorization. If other mods opt in, their declared protocol IDs/versions can be exposed independently (not arbitrary local files or a Cerberus manifest); even ordinary custom-channel registration may reveal hints about installed mods. Do not claim anonymity or that Cerberus controls all third-party disclosures.
- Cerberus metadata has no opt-in and its runtime has no Mod Protocol registry use. Retain that boundary. This API is not an Admission input, a substitute manifest, or an authorization for disclosure. No change to either upstream mechanism is justified.

Final qualification need only corroborate meaningful disclosure boundaries on a benign clean local setup with/without Cerberus, using available supported observation; a larger synthetic opt-in test is conditional on evidence, not a new mandatory live matrix. Native library / actual client JVM version, raw packet observations, and exact dependency/runtime build receipts remain unverified.

Fabric networking source also confirms `ClientConfigurationNetworkAddon` starts on initial registration/server-ready **or a brand packet**. `START` is not proof that the specific server-side channel has been advertised or that Velocity exposes it to Guardian. Public `ServerboundConfigurationChannelEvents.REGISTER` may signal subsequent availability. Configuration callbacks run on the network receive thread. `COMPLETE` and `DISCONNECT` do not permit sends. Use supported connection-bound callbacks; this supplies a design option, not proof of delivery through Paper/Velocity.

## One compact comparison / design receipt

Use the **already built** private JARs; no additional compilation or documentation-only build. Reuse an isolated local/dev test environment (no converted production world, no production keys or configs). Enable `logging.level: DEBUG` on both active authority configurations and `handshake-timeout-seconds: 15` at the appropriate existing config path. Use Minecraft/Paper 26.4.1, Velocity 4.4.1 and Fabric Loader/API versions above. Server startup/version lines suffice for runtime build receipts; run dependencyInsight in the build section if convenient. Start with an otherwise clean client with Fabric API and the matching Cerberus only, using disposable approved keys/policy. If no existing isolated signing material, use the existing release tool (see instructions below).

1. **Velocity**: two normal Fabric+Cerberus joins/reconnects, with client `latest.log` and Velocity DEBUG logs. Look for `Guardian Cerberus presence from` relative to `Guardian CONFIGURATION challenge sent`, the client's CONFIGURATION START sendability, authenticated response phase and decision. If a second backend is already available, switch once and confirm no second manifest (otherwise defer switching to normal final qualification).
2. **Standalone Paper**: one normal Fabric+Cerberus join and one Fabric without Cerberus; expect CONFIGURATION Presence / quarantined PLAY challenge and allow only after response, or pre-world CERBERUS_REQUIRED. Record initial listening channels and relevant CONFIGURATION, quarantine/release and challenge log lines. The unchanged v1 adapter deliberately does not attempt a CONFIGURATION challenge and rejects an unsolicited CONFIGURATION response: this tests current hybrid delivery, **not** whether CONFIGURATION-only works. Retain the supported previously proven hybrid provisionally unless new evidence warrants a small targeted public-API probe; do not claim 26.4.1 CONFIGURATION-only failure based on this test alone.
3. One ordinary Vanilla join (and Bedrock if a staging client/provider already exists) as a basic classification smoke; defer unavailable provider and broader v2 negative/latency cases to integrated qualification. Record normal timings from logs; no quota, repeated stress run, special network setup or clock-skew recreation for v1.

Share the few relevant lines from the client/proxy/standalone logs (synthetic account only, redact paths/player details or keys if present). Do not share complete production logs. The key design discriminator is whether Velocity receives initial Presence before it starts its challenge. If not, the v2 design should use an explicit supported one-shot discovery at the authority readiness boundary; a routine fallback must not be disguised as the fast path. If yes, prefer the simplest supported client initiation and assess whether discovery is needed from observed behavior. Preserve the same connection/nonce across a legitimate standalone configuration-to-play handoff but never send a second inventory on backend switch.

### Disposable signed comparison client, only if needed

For a pre-existing isolated test identity, reuse it. Otherwise from repository root use the built release-tool JAR directly (no Gradle invocation). A unique directory in your own private temporary location avoids overwriting any key. Keep test private keys out of uploads.

```powershell
$ErrorActionPreference = 'Stop'
$java = Join-Path $env:JAVA_HOME 'bin\java.exe'
$libs = (Resolve-Path '.\cerberus-fabric\build\libs').Path
$version = '1.0.3-phase9.1'
$tool = Join-Path $libs "cerberus-release-tools-$version.jar"
$unsigned = Join-Path $libs "cerberus-fabric-$version.jar"
$stage = Join-Path $env:LOCALAPPDATA ("Guardian-test-" + [guid]::NewGuid().ToString('N'))
$null = New-Item -ItemType Directory -Path $stage
$serverPrivate = Join-Path $stage 'guardian-server-auth.key'
$serverPublic = Join-Path $stage 'guardian-server-auth.pub'
$releasePrivate = Join-Path $stage 'cerberus-release-signing.key'
$releasePublic = Join-Path $stage 'cerberus-release-signing.pub'
$signed = Join-Path $stage "cerberus-fabric-$version-signed.jar"

& $java -cp $tool com.badwolfmc.cerberus.release.GuardianServerIdentityGenerator $serverPrivate $serverPublic
if ($LASTEXITCODE -ne 0) { throw 'Test server identity generation failed' }
& $java -cp $tool com.badwolfmc.cerberus.release.CerberusReleaseIdentityGenerator $releasePrivate $releasePublic
if ($LASTEXITCODE -ne 0) { throw 'Test release identity generation failed' }
& $java -cp $tool com.badwolfmc.cerberus.release.CerberusReleaseSigner $unsigned $signed $releasePrivate $version $serverPublic
if ($LASTEXITCODE -ne 0) { throw 'Test signing failed' }
& $java -cp $tool com.badwolfmc.cerberus.release.CerberusReleaseVerifier $signed $version $releasePublic $serverPublic
if ($LASTEXITCODE -ne 0) { throw 'Test verification failed' }
"Test artifacts: $stage"
```

Install **only** the signed client JAR plus Fabric API in the clean test client; do not install the unsigned JAR simultaneously. Copy disposable server-auth private key only to the active standalone or proxy test authority according to the existing [installation guides](INSTALL_STANDALONE_PAPER.md) and [key management](KEY_MANAGEMENT.md); enable server-authentication. Existing Velocity proxy assertion key is independently generated in the isolated test topology and shared only with its backend. In test policy make sure Fabric API top-level archive is allowed (e.g. add `fabric-api` to default profile's baseline); keep Fabric REQUIRE_CERBERUS. To test release trust, set `cerberus-release-trust.required: true` and its public-key list to the contents of the disposable release **public** key file. Validate policy before reload; no production configuration changes. Do not use the test signer or artifacts for public distribution.

Once the actual compile/API and comparative delivery findings are available, consolidate the transport choice, trust-mode contract, v2 transcript and limits into 9.2. Extend testing only for meaningful uncertainty or reproducible defects. No fixed minimum sample count, exhaustive permutation matrix, or extra approval gate solely because Paper is categorized experimental. The normal coordinated world upgrade and backup/rollback safeguards still apply; no production 26.4.1 v1 release.

**Evidence currently:** 9.1 compile/package and exact supplied Fabric source review accepted; no matching CI or live transport/payload observation yet. The focused smoke is the remaining transport comparison, not a new build gate. 9.2 design can then be consolidated with implementation planning.
