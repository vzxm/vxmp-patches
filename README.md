# 🧩 vxmp patches

> Custom patches for [Morphe](https://morphe.software), by [996drvg](https://github.com/vzxm).

## About

Patches for apps I actually use... mostly. Some are thrown in just for population. Built from the [Morphe patches template](https://github.com/MorpheApp/morphe-patches-template). Not affiliated with the official Morphe project; only relation is use in their [Morphe Manager](https://github.com/MorpheApp/morphe-manager), they are presumably unaware of these patches as a result.

## Currently...

Alight Motion.

## Up next

Apps I plan on trying to patch. No specific order, nothing promised. May or may not be inpsired by [lustx patches](https://codeberg.org/10kx/lustx-patches).
-# Note: if one of these is NOT able to be patched, I plan on adding it to a 'blacklist' list to show that I will not, and most likely never, attempt to patch it. However, just because *I* can't doesn't mean someone else better can't.

- Adobe Premiere
- Edits (by Instagram)
- Keyflow
- After Motion
  > After Effects / Alight Motion rip-off? looks promising, we'll see when it comes the day for me to tempt it.
- VN
- Blurrr
- VivaCut
- Funimate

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
> **[v1.1.0-dev.8](https://github.com/vzxm/vxmp-patches/releases/tag/v1.1.0-dev.8)**&nbsp;&nbsp;&middot;&nbsp;&nbsp;`dev`&nbsp;&nbsp;&middot;&nbsp;&nbsp;**9 patches** across **1 app**&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Full details](PATCHES.md)

| # | App | Patches | Version | Package |
|---|---|---|---|---|
| 1 | [**Alight Motion**](PATCHES.md#alight-motion-comalightcreativemotion) | 8 | `5.0.273.1028433` | [`com.alightcreative.motion`](https://play.google.com/store/apps/details?id=com.alightcreative.motion) |
| 2 | [**Universal**](PATCHES.md#universal) | 1 | — | — |
<!-- PATCHES_END -->

## Contributing

Got patches for other apps? Host them in your own repo and link them, no need to shove them in here. If you do open a PR, read [CONTRIBUTING.md](CONTRIBUTING.md) first.

## 📜 License

vxmp patches are licensed under the [GNU General Public License v3.0](LICENSE), with the extra conditions in [NOTICE](NOTICE) under GPLv3 Section 7. Derivative works need their own distinct name and branding, and may not use the Morphe name or branding as their own.
