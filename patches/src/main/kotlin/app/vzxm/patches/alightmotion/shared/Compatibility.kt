package app.vzxm.patches.alightmotion.shared

import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

internal val ALIGHT_MOTION = Compatibility(
    name = "Alight Motion",
    packageName = "com.alightcreative.motion",
    targets = listOf(
        AppTarget(version = "5.0.273.1028433", versionCode = 1028433)
    )
)
