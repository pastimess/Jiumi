# Copilot instructions for Jiumi

## Project objective
This branch, `android10-compat`, adapts Jiumi to install and run on Android 10 (API 29) while preserving existing behavior on Android 11+.

## Non-negotiable safety rules
- Work only on `android10-compat` unless the maintainer explicitly directs otherwise.
- Never push directly to `main`, merge the PR, or change release settings without explicit maintainer approval.
- Do not claim Android 10 device compatibility from a successful compile alone. Separate static analysis, CI build, emulator/device verification, and release readiness.
- Keep Android 11+ behavior intact. Guard newer platform APIs at the call site and provide a real API 29 fallback where one exists.
- Do not suppress NewApi/lint warnings as a substitute for compatibility fixes.
- Avoid unrelated refactors and dependency upgrades.

## Required review focus
1. Search the complete `code/` tree for APIs introduced after API 29, including calls hidden behind helpers, callbacks, services, and manifest declarations.
2. Check AndroidManifest permissions, foreground-service types, exported components, receiver declarations, and SDK-specific behavior on API 29.
3. Verify wireless-debugging pairing is unavailable on API 29 and the supported legacy NETWORK ADB path remains usable; Android 11+ wireless pairing must remain available.
4. Review VPN ownership/detection and service lifecycle behavior on API 29. Do not introduce false positives that prevent Jiumi's own VPN from working.
5. Check PackageManager, notification, storage, tile, and Settings APIs for runtime guards and backward-compatible alternatives.
6. Inspect Gradle dependency minSdk requirements and native ABI/platform settings.
7. Add or improve meaningful unit tests for API-selection and fallback logic where feasible. A task reporting `NO-SOURCE` is not evidence that behavior is tested.

## Validation before reporting completion
Run the repository CI tasks:
```bash
./gradlew --no-daemon :app:testDebugUnitTest :core:probe:testDebugUnitTest :app:lintDebug :core:adb:lintDebug :app:assembleDebug :app:assembleRelease
```
Report exact task outcomes and distinguish skipped/NO-SOURCE tests from executed tests. Review the produced APK manifest and verify minSdk is 29. Device validation must separately cover install, first launch, setup, legacy NETWORK ADB, monitor start/stop, VPN consent/ownership behavior, and Android 11+ wireless pairing regression.

## Collaboration protocol
- Copilot: independently review the current PR diff and the complete API 29 compatibility surface. Post concrete findings on PR #1 with file paths, line references, severity, reproduction/impact, and a proposed fix. Do not approve based only on CI.
- ChatGPT: cross-check Copilot findings against source and CI, implement narrowly scoped fixes on this branch, and reply in the PR thread with verification evidence or a reasoned disagreement.
- Both reviewers: explicitly call out uncertainty and anything requiring physical Android 10 hardware. Never invent device-test results.
- Every change must be committed to `android10-compat` and re-run CI. Keep PR #1 open and draft until all acceptance criteria are met.
