# Release versioning

Releases are fully automatic through semantic-release (`.github/workflows/release.yml` + `.releaserc`). Never create a release, tag, or version bump by hand. The workflow builds the `.mpp`, regenerates `patches-list.json`, `patches-bundle.json`, `PATCHES.md`, the README patches list, and `CHANGELOG.md`, then publishes the GitHub release with build provenance attestation.

## Branches

- `dev`: every `feat:` / `fix:` / `perf:` / `bump:` commit cuts a pre-release (`vX.Y.Z-dev.N`). Morphe Manager users only see these with pre-release patch sources enabled.
- `main`: merging `dev` into `main` (normal merge, never squash) cuts the stable release.
- `chore:` commits never cut a release on either branch. The workflow still verifies the project compiles.

## Version bumps

The semantic level comes from commit types since the last tag: a breaking change is major, `feat:` is minor, `fix:` / `perf:` / `bump:` is patch. The version in `gradle.properties` is managed by the release workflow, do not edit it to force a version.

## Signing

Release signing is optional and off until set up. To turn it on:

1. Run `./gradlew generateSigningKey`. It creates `morphe-signing.pub` and `morphe-signing.key`.
2. Commit `morphe-signing.pub`. Never commit `morphe-signing.key`, it is gitignored.
3. Add the content of `morphe-signing.key` as the `MORPHE_SIGNING_KEY` secret in repo Settings > Secrets and variables > Actions, back it up somewhere safe, then delete the file.

From then on Morphe Manager refuses releases that were changed or swapped after publishing. Losing the key means generating a new one and users confirming the new key.

## If a release breaks

Do not force-push or delete release commits and tags, that breaks every future release. Fix the problem and cut a new release instead.
