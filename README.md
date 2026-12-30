# 🧩 vxmp Patches

> Custom patches for [Morphe](https://morphe.software), by [996drvg](https://github.com/vzxm).

## About

Patches for apps I actually use. Built from the [Morphe patches template](https://github.com/MorpheApp/morphe-patches-template). Not affiliated with the Morphe project.

## Up next

Apps I plan on trying to patch. No specific order, nothing promised.

## Get started

Add this repo as a patch source in Morphe Manager:

```bash
https://github.com/vzxm/vxmp-patches
```

Or click the button:

<a href="https://morphe.software/add-source?github=vzxm/vxmp-patches">
  <img src=".github/assets/add-to-morphe.svg" alt="Add to Morphe" height="48">
</a>

That pulls in the current patches automatically. Pre-releases from the `dev` branch show up if you enable pre-release patch sources in Morphe Manager.

## Developing

Work happens on the `dev` branch. Build the patch bundle with:

```bash
./gradlew buildAndroid
```

The built `.mpp` file lands in `patches/build/libs/patches-*.mpp`. Apply it with [Morphe Desktop](https://github.com/MorpheApp/morphe-desktop) or Morphe Manager like any other patch bundle. You need JDK 21 or newer and the Android SDK.

Releases are automatic, see [docs/release-versioning.md](docs/release-versioning.md). Short version: use semantic commit messages, `feat:` and `fix:` cut releases, `chore:` does not.

## 🩹 Patches list

<!-- PATCHES_START -->

#### A list of patches will automatically be shown here after the first release is created.

<!-- PATCHES_END -->

## Contributing

Got patches for other apps? Host them in your own repo and link them, no need to shove them in here. If you do open a PR, read [CONTRIBUTING.md](CONTRIBUTING.md) first.

## 📜 License

vxmp Patches are licensed under the [GNU General Public License v3.0](LICENSE), with the extra conditions in [NOTICE](NOTICE) under GPLv3 Section 7. Derivative works need their own distinct name and branding, and may not use the Morphe name or branding as their own.
