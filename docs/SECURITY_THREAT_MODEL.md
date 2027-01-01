# Consolidated security and threat model

## Security goals

Guardian aims to:

- make deterministic allow/deny decisions for supported client classes;
- require cooperative Fabric clients to report a bounded canonical Loader-known manifest when policy requires Cerberus;
- validate protocol/session freshness, limits, structure, versions, hashes, and policy;
- keep the full manifest only at the active Admission authority and only for the active connection;
- authenticate Velocity -> Paper Admission assertions on controlled infrastructure;
- optionally authenticate Guardian to Cerberus before manifest disclosure;
- optionally require an official signed Cerberus release identity;
- enforce selected Paper player-command rules independently through Guardian Protection.

## Explicit non-goals

Guardian/Cerberus is **not** a general anti-cheat and does not provide hostile-client remote attestation. A player controls the client JVM and can replace/patch Cerberus, Fabric Loader, networking code, or the reported environment. Java agents/native cheats outside Fabric Loader's model are also outside the manifest claim.

Artifact SHA-256 means "the cooperating Cerberus client reported these exact bytes." Signed Cerberus provenance means "the reported canonical Cerberus artifact identity was signed by an approved release key." Neither proves that hostile client code reported truthfully.

## Trust boundaries

### Admission vs Protection

Admission and Protection are independent domains. Protection success/failure does not establish client trust; Admission does not rely on command filtering.

### Velocity authority

On the BadWolfMC network, Guardian-Velocity owns Admission policy, full manifest inspection, and signed-Cerberus evaluation. Paper receives only a bounded authenticated final assertion. Paper must not gain the full manifest merely for command convenience.

Security-sensitive client Guardian/Cerberus channels are consumed at the proxy rather than blindly forwarded to Paper.

### Bedrock

Supported Geyser/Floodgate API evidence precedes Java classification. Username prefixes are never trusted as Bedrock proof. Bedrock receives no Cerberus challenge.

### Active inspection

Inspection state is bounded, memory-only, and owned by the exact active connection. It is removed on disconnect/replacement and is never a historical manifest database.

## Three cryptographic domains

See `KEY_MANAGEMENT.md`. The proxy HMAC, Guardian server-auth Ed25519 key, and Cerberus release-signing Ed25519 key have distinct purposes and storage/rotation rules.

## Fail-closed behavior

Examples that deny or prevent progression include malformed/oversized protocol payloads, replay/session mismatch, incompatible protocol, required Cerberus absence, timeout after presence, invalid policy manifests, failed trusted proxy assertions, required signed-release failure, and required Guardian server-authentication not being configured.

A wrong/untrusted Guardian server-auth key is intentionally special from a privacy perspective: stock Cerberus rejects the challenge and **withholds its manifest**. The server later observes a timeout. The player-facing timeout text tells users to honor an "untrusted Guardian server" warning from Cerberus and contact staff rather than weakening this boundary with a manifest-bearing fallback.

## Filesystem/admin-input posture

Administrator YAML, key files, artifact imports, and JAR resources are treated as bounded inputs. Sensitive readers use stable pre/post attributes and no-follow semantics on ordinary filesystem paths. JAR trust-anchor resources use provider-aware read-only access because JDK ZIPFS does not accept `LinkOption.NOFOLLOW_LINKS` as a channel-open option.

Artifact import never classloads, executes, installs, or extracts supplied mod JARs.

## Protocol/platform prohibitions

Guardian intentionally avoids NMS/CraftBukkit implementation reflection, server Mixins, ProtocolLib/PacketEvents, and private-packet workarounds. The standalone hybrid CONFIGURATION + bounded PLAY quarantine and Velocity awaited-CONFIGURATION paths are built from supported APIs.

## Residual risks operators must own

- direct backend exposure can undermine proxy topology assumptions;
- compromised server/key storage can defeat the corresponding server-side trust domain;
- social engineering can persuade users to ignore Cerberus warnings;
- misconfigured profiles/permissions can intentionally or accidentally permit clients/mods;
- a hostile modified client may fabricate a compliant report;
- Guardian Protection is not a substitute for permission configuration in the plugins whose commands it filters.

Release decisions should be based on these documented limits, not on claims that Guardian can prove the state of hostile player hardware.


## Planned Phase 9: client-disclosure and platform boundary

**Planning addendum (2026-12-08); v2 is not implemented.** For the existing v1 pinned client, server authentication precedes manifest collection, while the unpinned mode intentionally lacks that trust gate. Coarse Presence may be sent before authentication. The client reads local Loader-known metadata and hashes eligible Loader-reported archive paths; it has no general server-directed path/command/file-transfer facility in the reviewed runtime. These assertions are scope-limited source observations, not a comprehensive audit of the installed game, launcher or other mods.

The 26.4/Protocol v2 project adds an explicit client-side security acceptance gate: per-connection client nonce and bounded monotonic lifetime, one authenticated response, no downgrade, field allowlist and stable bounded local artifact reads, no credentials/paths/raw files/telemetry, explicit pinned trust failure, no extra disclosure via vanilla/Fabric mod-list channels, and negative tests for malformed/hostile peers. Host/runtime and third-party-mod vulnerabilities are independent residual risks; a Fabric mod is not a sandbox. PQC agility is a future design constraint, not a claim that this release implements quantum-resistant encryption or signatures.

See [Phase 9 handoff](PHASE_9_HANDOFF.md) for the evidence and planned invariants and [Phase 9 verification](PHASE_9_VERIFICATION.md) for release blockers. The existing v1 documentation remains applicable until v2 implementation and release are verified.

### Phase 9.0 review clarification (2026-12-30)

The [entering baseline review](PHASE_9_0_BASELINE.md#4-phase-9-refinements-from-current-source-review) confirms source-level concerns requiring the 9.2 design gate and later implementation/test evidence. Existing v1 absent/unavailable/empty (including comment-only) server trust roots can select unpinned mode; retained signed 1.0.3 contains a verified nonempty pin bundle. That is not proof of installed trust or remote exploitability. V2 official distribution must have explicit required-pin identity, rather than interpreting bundle absence as opt-out. Confirm the expected pin independently, and prioritize separate remediation if a concrete maintained-release defect is established.

Nonce-bearing Presence must not become a retained inspection record; avoid lingering raw manifests in terminal tasks/futures, enforce monotonic expiry at decision boundaries even under scheduling delays, retain quarantine until actual denied-player disconnect (including kick cancellation), and verify supported exact-connection handoff. Bound aggregate manifest work and own-JAR scans before expensive I/O, validate local origin identity conservatively, sanitize diagnostic exceptions. Review both Minecraft mod_list and Fabric Mod Protocol API on exact released artifacts and synthetic local captures; independent upstream/other-mod behavior is outside Cerberus's guarantee. These are source/design findings and outstanding tests, not an assertion that v2 is implemented or the current deployed client is vulnerable.

**26.4.1 upstream source checkpoint (2026-12-31):** the supplied Fabric Loader/API release sources contain no vanilla mod_list population path. The opt-in Fabric Mod Protocol API instead exchanges declared compatible protocol IDs/versions (and possibly missing required server IDs), independently of Guardian authentication. Cerberus does not opt in; never treat these messages as authoritative manifest data, interfere with their transport, or claim that Cerberus prevents third-party or runtime disclosures. Source findings and limitations are in [PHASE_9_1_COMPATIBILITY.md](PHASE_9_1_COMPATIBILITY.md); observed wire behavior and actual installed runtime security remain unverified.
