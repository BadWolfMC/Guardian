# Phase 9 verification — 26.4, Protocol v2, privacy and lifecycle

**Status: OPEN / all checks below are pending.** This is a planned acceptance record, not a completed test report. See [Phase 9 handoff](PHASE_9_HANDOFF.md). Fill in observed evidence, exact commands/versions, reproducible run IDs and any justified N/A at each subphase. Do not use production player accounts, manifests, secrets, or unsafe exploit samples for testing.

## A. Baseline and external dependency evidence (9.0–9.2)

- [ ] Confirm source commit, retained release JARs/checksums, deployment configs, backups, existing Java 25 CI results and prior 26.3 live evidence. Record any remaining historical verification gap rather than inventing a closeout.
- [ ] Record Minecraft, Paper test builds, Velocity runtime/API, Fabric Loader/API/Loom, JDK vendor/full version, launchers, Geyser/Floodgate, LuckPerms, Gradle wrapper, and relevant advisory status. Verify actual JVMs used by proxy, Paper containers, clients, build and signing tools, not only a host-shell Java version. Apply vendor-supported security updates and restart affected processes as appropriate.
- [ ] Review official 26.4 network changes (CONFIGURATION, mod-list, login options/acknowledgments, channel registration, reconnect/transfer/reconfigure), current Fabric supported networking and Loader origin APIs, Paper/Velocity public API contracts and observed behavior.
- [ ] Check official and supported alternate launcher clean/cached instances for patched Java/native libraries; do not require Cerberus to collect launcher/runtime paths or report hardware/version fingerprints to Guardian.
- [ ] Build the private 26.4 v1 baseline; compare known-good Vanilla/Fabric/Bedrock, standalone and Velocity, before changing wire protocol. No public v1 26.4 release.
- [ ] Record primary-path versus discovery counts and timing in the transport decision record. If the fallback is routine, choose a supported explicit discovery flow or stop. Record rationale, not just successful logins.
- [ ] Approve the v2 signed transcript/wire/state design, client pinned/unpinned distribution contract, exact budgets and privacy allowlist. Confirm no unresolved security defect in maintained 26.3 requires immediate separate treatment.

## B. Shared codec/cryptographic tests (9.3)

| Case | Required result |
|---|---|
| Correct v2 canonical transcript, both nonces, UUID, valid Ed25519 key | Verify; one allowed response after policy |
| One bit changed in either nonce, UUID, version, signed capabilities, profile, domain, signature | No verification/disclosure |
| Missing/incorrect trust anchor, wrong key, malformed key or signature, unknown or disallowed suite | Fail closed; no downgrade |
| v1/unsigned challenge or old response supplied to required v2 auth | Incompatible/rejected; no inventory |
| Client clock ±30 seconds, ±5 minutes, ±24 hours, wall-clock step during v2 | Auth outcome unchanged while elapsed deadline is valid |
| Local monotonic deadline just before/at/after expiry | Accept only live attempt; no reset or race with timeout |
| Same-UUID reconnect with prior challenge or prior response | No disclosure or admission from recorded old packets |
| Replay/duplicate in the same session, concurrent callbacks, conflicting Presence | At most one response, no repeated collector execution; deterministic rejection of conflicting data |
| Unknown message/capability/direction, oversized/truncated/trailing bytes, malformed UTF-8 or control chars | Strict bounded rejection, sanitized reason |
| Byte arrays with same values but distinct references; changed caller arrays | Value equality and immutable defensive copies |
| Valid policy, disallowed mod/version/hash, required mod absent, malformed/ambiguous origin, oversized manifest | Existing canonical policy and explicit denial semantics preserved; no silent truncation |
| Valid/invalid signed Cerberus release, trust-anchor rotation overlap, wrong/missing proxy HMAC | Existing separate trust and fail-closed semantics preserved |

Add deterministic golden and negative vectors, injected monotonic clocks for boundary tests and behavioral unit tests around the collector and response sender (not solely source-string architecture checks). Do not assert a newly invented test count; retain executed XML and skips.

## C. Cerberus client privacy and hostile-peer regression (9.2–9.5)

Run with test-only fake manifests, canary files and instrumented sender/collector. Verify both local access and all outbound packets, not merely server denial. Use a disposable local server fixture or benign harness; never publish a live exploit or collect credentials.

| Case | Required evidence |
|---|---|
| Vanilla/unrelated server with no Guardian; random server advertising channels; discovery request | No Cerberus inventory, no raw release metadata or paths sent; only bounded intended coarse Presence where necessary |
| Invalid signature, wrong UUID/nonce, unsolicited challenge, unauthenticated request, malformed/oversized data | Collector and manifest serialization/sender never invoked; cached manifest never disclosed |
| Missing, invalid or conflicting embedded pins on expected pinned official build | Packaging fails or runtime refuses disclosure, no automatic unpinned mode |
| Explicit local unpinned development/operator build (if supported) | Clearly selected and documented, no accidental substitution for official pinned build; still bounded, state-bound, nonce-valid v2 |
| Synthetic request containing file names, URL-like text, unrelated paths, command-like fields, unknown flags | Rejected without remote-directed reads, writes, execution, redirects, HTTP or extra disclosures |
| Normal top-level, nested, builtin, directory, mixed origins; legitimate external mod-install path | Exact expected metadata/digests only; valid origin classification; no raw bytes or paths on wire/log |
| Symlink final file, intermediate symlink/junction, changing file, invalid provider, unreadable artifact, special device/non-archive | Conservative refusal/classification; no scan outside approved Loader origin, no path leaks |
| Oversized counts before hashing, per-artifact limit, aggregate byte/time budget, many archives/shared origins, corrupt own release JAR | Bounded allocation/reads/time/concurrency; no partial misleading allow; repeat challenge cannot bypass budget |
| Timeout, disconnect, rapid reconnect, phase handoff, async completion | No stale sender, manifest response after deadline, cached nonce reuse, or cross-connection disclosure |
| Structured/invalid diagnostic content, exceptions, DEBUG/admin inspection | Redacted/sanitized; no real credentials, tokens, absolute paths, nonce bytes, raw payloads, or persistent inventory; inspect remains active-authority-only |
| 26.4 `minecraft:mod_list` and mod-protocol channels (Vanilla, clean Fabric, Fabric+Cerberus) | Capture only synthetic/local test traffic, compare with/without Cerberus, verify Cerberus does not populate or use an unauthenticated list or create new disclosure. Document any independent upstream or other-mod disclosure. |
| Signed archive/package check | No unexpected runtime entrypoints, native hooks, test flags/resources, private keys, telemetry endpoints, or unrelated read/write permissions implied by new code. |

Any detected path to inventory collection/disclosure without the required trust decision, arbitrary I/O under server control, or accidental auth downgrade is a release blocker. Review dependency changes and static/runtime source together. The application-level test is not a sandbox or proof that every installed mod or game runtime is safe.

## D. Transport and live matrix (9.1 baseline and 9.4–9.5 v2)

| Test | Expected |
|---|---|
| Normal signed Fabric with valid approved manifest (cold and warm cache) | Admit exactly once with no gameplay/admission privileges before decision; standalone PLAY remains quarantined if required; capture timings |
| Vanilla, OptiFine where available, supported Geyser/Floodgate Bedrock, unknown brand | Existing policy/classification; no spurious Cerberus requirement on permitted non-Fabric/Bedrock clients |
| Fabric without Cerberus; detected but incomplete; incompatible v1; invalid or unapproved manifest | Distinct meaningful deny states where evidence supports them; never allow by default |
| Proxy CONFIGURATION startup before/after backend available, missing/late channel registration, initial Presence observed/unobserved | Correct documented primary path or one bounded discovery; no indefinite waits, no timeout extension or duplicate manifest |
| Standalone Paper CONFIGURATION-only if public APIs support it; otherwise proven quarantined PLAY | No gameplay/Protection/quarantine regression before allow, no duplicate disclosure |
| Velocity proxy/Alpha/Beta/etc switch, repeated CONFIGURATION, disconnected/replaced/reconnected same UUID | One authoritative network admission, no duplicate client attestation on backend switching, assertion only to each backend |
| Wrong server signer, pinned trust rotated with overlap, untrusted unrelated server | Cerberus withholds manifest; explicit local diagnostics and meaningful server timeout |
| Load, permission provider delay/failure, expired/invalid/replayed backend assertion, proxy/backend direct exposure | Preserve fail-closed authority, resource bounds and historical invariants |
| Protection commands, suggestions, bypass and namespace rules | Behavior unchanged |

Use at least 20 join attempts per primary proxy configuration in representative cold/warm/mixed conditions. Report initial Presence observed/total, discovery requested/total and recovered/total, successful/failed attempts, duplicate messages, and elapsed handshake p50/p95/max (aggregate only). Repeat under isolated simulated 250, 500, 1,000 ms RTT, jitter and modest packet loss; include severe stalls just inside and beyond deadline, client stall, and proxy/backend lag. Do not infer success from ping alone. Compare against 26.4 v1 and the normal 26.3 baseline where useful. Verify the configured 15-second deployment deadline and supported 1–30 second config range, including proxy read-timeout interactions. All healthy known-good sessions in agreed realistic test conditions should be admitted; deliberately beyond-deadline attempts must fail closed. Investigate systematic fallback before finalizing transport, rather than treating successful fallback as proof of a reliable primary path.

## E. Build, packaging, release and rollback gate (9.5–9.6)

Run on the project-supported, patched Java runtime (current source targets 25) with the checked-in wrapper. Linux CI and Windows release tooling smoke must both pass.

```powershell
.\gradlew.bat clean test `
  :guardian-paper:jar `
  :guardian-velocity:jar `
  :cerberus-fabric:build `
  :cerberus-fabric:releaseToolJar
```

- [ ] Record actual test totals/failures/errors/justified skips and CI commit/run IDs. Verify paired Minecraft/API target, protocol v2, semantic release label and all artifacts' versions.
- [ ] Run existing release-candidate workflow; use exact CI-built JARs and release tool with offline signing; verify checksums/provenance and expected pinned trust anchors. Verify no private keys or secrets leak; smoke test wrong-key and malformed/missing pin cases. No local rebuild replacing official unsigned input.
- [ ] Update current README, DEVELOPMENT, GUARDIAN_ADMISSION, SECURITY_THREAT_MODEL, installation guides, UPGRADING, RELEASE_PROCESS, PRODUCTION_RUNBOOK and relevant help/config/locale text to reflect actual selected transport, data fields, v2-only compatibility and new diagnostics. Preserve historical phase evidence. Remove stale clock-resync requirement for v2 server authentication; retain separate NTP guidance for proxy assertions/runtime.
- [ ] Document privacy notice in player-facing release/update instructions: what is and is not reported, intended recipient, active-memory retention, trusted pins and no requirement to ignore authentication warnings. Prohibit support sharing of unredacted logs/manifests.
- [ ] Confirm 26.4 platform stable enough for production; deploy coordinated Guardian-Velocity/Guardian-Paper/Cerberus release at the 26.4 maintenance window, using staging/backup test worlds until then. No mixed wire-version bridge or security downgrade. Keep a separate patched 26.3 rollback set with matching Cerberus, config/policy, keys and world/backups; do not roll a 26.4 world back in place.
- [ ] Verify post-cutover known-good Fabric/Vanilla/Bedrock, denial distinctions, backend switching, quarantine if applicable, and Protection on staging/live. Monitor sanitized failure/fallback categories; if unresolved privacy or repeated transport failure appears, roll back coherently rather than bypassing server authentication or extending limits blindly.
- [ ] Close the authoritative plan with measured evidence/selected transport and release provenance; identify any remaining optional future crypto agility research without claiming PQC implementation.
