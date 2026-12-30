# Contributing

## Branches

- `dev` is where work happens. Open PRs against `dev`.
- `main` is stable. It only gets merges from `dev`, never direct commits.
- Merging `dev` into `main` is a normal merge, never a squash. Squashing breaks semantic-release.

## Commits

Use semantic commit messages. The type decides the release:

- `feat:` new patch or feature, minor release
- `fix:` bug fix, patch release
- `perf:` improvement, patch release
- `bump:` updated app version support, patch release
- `chore:` anything that should not cut a release

On `dev`, `feat:` and `fix:` cut pre-releases. On `main` they cut stable releases. See [docs/release-versioning.md](docs/release-versioning.md).

## Patches

- One patch per folder under `patches/src/main/kotlin/app/vzxm/patches/<app>/`, fingerprints in `Fingerprints.kt` next to it.
- Declare the exact app version you developed against in the compatibility targets.
- Test on the minimum and maximum supported versions before opening a PR, and say so in the PR template.
- Extension code that runs inside the patched app goes under `extensions/`.

## Generated files

Do not hand-edit `patches-list.json`, `patches-bundle.json`, `PATCHES.md`, or `CHANGELOG.md`. The release workflow regenerates them.

## License

By contributing you agree your work is licensed under GPLv3 with the Section 7 conditions in [NOTICE](NOTICE).
