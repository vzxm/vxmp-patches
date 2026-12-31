# AGENTS.md

Context for AI agents working in this repo. Read this first, then
[CONTRIBUTING.md](CONTRIBUTING.md) and [docs/release-versioning.md](docs/release-versioning.md).

## What this is

vxmp patches: custom patches for [Morphe](https://morphe.software), by 996drvg.
Built from the official Morphe patches template. Not affiliated with the Morphe project.

- GitHub: https://github.com/vzxm/vxmp-patches (source of truth, releases happen here)
- Codeberg: https://codeberg.org/vxmp/vxmp-patches (mirror, keep it in sync)
- Patch package: `app.vzxm`, extension package: `app.vzxm.extension`
- License: GPLv3 with the extra conditions in [NOTICE](NOTICE). Derivative works need
  their own distinct name and branding.

## Current state

- One patch so far, deliberately universal to prove the pipeline works:
  **Allow screenshots** (`patches/src/main/kotlin/app/vzxm/patches/all/screenshots/`),
  off by default, no `compatibleWith()` so it applies to any app. It rewrites
  `Window.addFlags`/`Window.setFlags` calls through the extension in
  `extensions/extension/src/main/java/app/vzxm/extension/all/`, which strips
  `FLAG_SECURE`. The patch skips rewriting the extension's own calls, do not remove
  that guard or the extension recurses until the app crashes.
- First prerelease `v1.0.0-dev.1` is published from `dev` and confirmed showing in
  Morphe Manager. `main` has no patches yet.
- PR #1 (`dev` to `main`) is open on purpose. **Do not merge it** until the owner
  says so. Merging cuts the first stable release.
- First real target app: **Alight Motion** (`com.alightcreative.motion`), starting
  small with premium and no forced updates. Reference: anxyis/anxy-patches
(GPL-3.0, locked to Alight 5.0.270, broken on newer, crashes in use, and its
  effects pack crashes too, so do not port that part as-is). After Motion Z/X are
  closed-source mods, feature checklist only. Target the current Alight release
  unless the owner pins a version.

## Branch and release workflow

This is the part that breaks things if ignored.

- Work on `dev`. Never commit directly to `main`.
- Semantic commit messages drive releases: `feat:` and `fix:` on `dev` cut a
  prerelease, `chore:`/`docs:` cut nothing. Merging `dev` into `main` (never squash)
  cuts a stable release. A PR from `dev` to `main` is opened automatically.
- Never hand-edit generated files: `patches-list.json`, `patches-bundle.json`,
  `PATCHES.md`, `CHANGELOG.md`, or the patches list section of `README.md` between
  the `PATCHES_START`/`PATCHES_END` markers. The release workflow owns them.
- Never force-push `dev` or `main`, and never rewrite release commits or tags.
- After pushing to GitHub, mirror the same branches and tags to Codeberg.
  Releases themselves only happen on GitHub.
- Release signing is not set up yet. Do not add signing keys or secrets without
  the owner asking.

## Building

```bash
./gradlew buildAndroid
```

- Needs JDK 21 or newer and the Android SDK. Output is
  `patches/build/libs/patches-*.mpp`.
- CI Java is pinned to 21 on purpose, matching upstream template testing.
- `gradle.properties` caps the Gradle and Kotlin daemon heap. Keep those caps low,
  the owner builds on modest hardware.
- If you cannot build locally, say so plainly. The first CI run after a push is
  the real build test, check it before calling work done.

## Versions, do not bump blindly

Pinned as latest compatible, not latest available:

- Morphe patcher 2.9.2, patches/extensions library 2.4.1, Gradle plugin
  `software.morphe.patches` 2.3.1, Gradle wrapper 9.9.4. Dev builds of the Morphe
  libraries exist and are deliberately not used.
- `semantic-release` is pinned to 25.0.9 because 26 breaks the Gradle semantic
  release plugin's peer range. `conventional-changelog-conventionalcommits` is
  likewise held back. Dependabot is configured to ignore both, keep it that way.
- Other Dependabot PRs still need a peer-dependency check before merging.

## Adding a patch

- App-specific patches go in `patches/src/main/kotlin/app/vzxm/patches/<app>/`,
  universal patches in `.../patches/all/<feature>/`.
- Declare `compatibleWith(...)` for app-specific patches. Universal patches omit
  it and should default to `default = false` so they never apply unasked.
- Extension code lives in `extensions/extension/src/main/java/app/vzxm/extension/`.
  Patches that call it must `dependsOn(sharedExtensionPatch)` from
  `app.vzxm.patches.all.misc.extension`. No activity hooks are registered yet
  because nothing needs the app context, add hooks there when something does.
- App classes the extension compiles against go in `extensions/extension/stub/`
  as `compileOnly`, never bundled into the app.
- One `feat:` commit per patch on `dev`, then verify the prerelease CI run and
  the generated `patches-list.json` entry.
- The repo shape was inspired by codeberg.org/10kx/lustx-patches. Take layout
  ideas freely, but write original code and check licensing before copying
  anything from another patches repo.
