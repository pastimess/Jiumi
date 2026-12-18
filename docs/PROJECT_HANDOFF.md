# Jiumi Android 10 Compatibility — Project Handoff

Last updated: 2026-12-18

## Source of truth
- Repository: https://github.com/pastimess/Jiumi
- Work branch: `android10-compat`
- Pull request: https://github.com/pastimess/Jiumi/pull/1
- PR #1 must remain **Draft / open / unmerged**. Do not merge it or modify `main` without explicit user approval.

## Goal
Deliver a complete, installable Jiumi Android app that supports Android 10 (API 29), while preserving Android 11+ behavior. Final release is gated on CI, APK inspection, Android 10 device validation, and Android 11+ regression validation.

## Implemented work
- Lowered relevant app/core minSdk requirements from 30 to 29.
- Android 10 defaults to NETWORK ADB; WIRELESS pairing is hidden/unavailable on API 29.
- Android 11+ retains WIRELESS pairing.
- Added SDK-aware filtering for access-method settings.
- Guarded Android 11 PackageManager install-source APIs with Android 10 fallback.
- Guarded API 30 VPN owner UID access and provided an Android 10 fallback.
- Declared `POST_NOTIFICATIONS` in the app manifest; SetupScreen requests it on Android 13+ and the manifest declaration is required for the runtime grant flow.
- Updated README and CHANGELOG for Android 10 support.
- Added GitHub Actions CI for unit-test tasks, lint, Debug and Release assembly, and Debug APK artifact upload.
- Added `.github/copilot-instructions.md` with review expectations and compatibility audit checklist.
- Extracted access-method policy and added Android 10/11 policy tests.
- Fixed `.gitignore` so Android unit tests are not excluded from repository/CI checks.

## Relevant commits
Earlier milestones:
- `6acab55d0581796c007d69d370b880e797fd2182`
- `54ae0debd79edf3f2d56016523e85469022cb4f1`
- `214c6a107d01278a20d56522cfdcfaa2f190a81b`
- `6ffbd04666c1d13e17664d740c772ebf9cf2fb4c`

Subsequent policy/test commits:
- `1cf984e` — extract access-method policy
- `5122e78` — add Android 10/11 policy tests
- `316c65a` — wire existing access-method logic to the policy
- `9c1e983` — fix ignore rules so tests are included
- `17d270f` — declare POST_NOTIFICATIONS for Android 13+ runtime permission flow

Always query the current branch head before making further changes; this list is a handoff snapshot, not a substitute for live GitHub state.

## CI status at handoff
- Earlier run `50325881551` completed successfully for commit `6ffbd04`.
- Run `50329529703` failed at the repository-contract step because the test file was still matched by the ignore rules on the earlier `316c65a` merge ref. This predates the `9c1e983` ignore-rule fix and must not be misreported as a current failure.
- On commit `a15b0f8`, the repository-contract step passed; Gradle unit tests, lint, Debug and Release assembly were still running when last checked.
- The notification-permission fix is commit `17d270f`; its push CI run `50331726604` was queued when last checked. Query the current branch head and newest push/PR runs before claiming a result.
- Earlier test tasks reported `NO-SOURCE`; newly added tests must be confirmed as actually discovered and executed, not merely as successful Gradle task names.

## Copilot status
- Copilot review instructions are present in `.github/copilot-instructions.md`.
- A PR comment requested an independent API 29 compatibility audit.
- No formal Copilot review result had been observed at handoff. Do not claim Copilot accepted or completed a review unless a real review/comment is visible on PR #1.

## Remaining engineering audit
1. Inspect the complete manifest and service declarations, especially foreground-service types / specialUse and notification permissions across API 29, 30+, and target SDK 35.
2. Audit all API 30+ calls and runtime guards, including PackageManager, VPN owner UID, StatusBarManager, storage, notifications, Quick Settings Tile, and service lifecycle.
3. Validate Android 10 classic NETWORK ADB behavior and user-authorized setup; do not assume all OEM ROMs expose identical behavior.
4. Recheck Android 10 VPN fallback semantics, including avoiding false detection of the app's own VPN.
5. Audit dependency minSdk, native ABI packaging, and NDK build platform.
6. Confirm tests execute (not NO-SOURCE), then run lint, Debug assembly, and Release assembly.
7. Inspect produced APK manifest/permissions/minSdk and verify install/launch/core workflows on Android 10 hardware.
8. Run Android 11+ regression checks before release.

## Acceptance and release gates
Do not declare the project complete or publish a final release until:
- Compatibility audit findings are resolved or explicitly documented.
- Relevant automated tests are discovered and executed.
- CI lint, Debug, and Release builds pass.
- APK metadata and permissions are inspected.
- Android 10 device install, launch, and core workflows pass.
- Android 11+ regression checks pass.

## Continuation protocol for every new ChatGPT conversation
1. Read this file from `android10-compat`.
2. Query current PR #1 metadata, latest commits, workflow runs/jobs/logs, issue comments, review submissions, and review threads.
3. Treat live GitHub state as authoritative if it differs from this snapshot.
4. Continue work on `android10-compat` only; keep PR #1 Draft/open/unmerged and leave `main` untouched.
5. Make evidence-based fixes, commit them, and verify the resulting CI run.
6. Report only verified outcomes; clearly distinguish CI success from real-device validation.
7. Never imply background work or periodic polling continues after the chat ends. Resume when the user returns; event-triggered GitHub Actions may run independently.
