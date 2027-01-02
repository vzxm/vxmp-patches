# Patches

> Generated from `patches-list.json` — **v1.1.0-dev.8** (`dev`) · **9 patches** across **1 app** · back to [README](README.md)

---

## Alight Motion (com.alightcreative.motion)

**Supported versions:** `5.0.273.1028433`

| Patch | Details |
|---|---|
| **Block background checks** | Stops PairIP verification dispatched through SDK receivers and workers. |
| **Block deferred VM checks** | Stops PairIP's delayed verification runnable while keeping startup string restore intact. |
| **Bypass license check** | Disables PairIP license verification, paywall, error dialogs, and trial shutdown. |
| **Bypass signature check** | Stops PairIP from rejecting the re-signed APK. |
| **Disable force update** | Stops the Bending Spoons force-update screen from blocking the app. |
| **Disable startup lock** | Skips the PairIP startup program so the app opens directly. |
| **Dump string holders (dev tool)** | Temporary recon tool. Logs restored string constants to logcat tag VXMPDUMP. Do not ship. |
| **Make debuggable (dev tool)** | Temporary. Sets android:debuggable so adb can heap-dump. Do not ship. |

---

## Universal

| Patch | Details |
|---|---|
| **Allow screenshots** | Allows screenshots and screen recordings in any app. |
