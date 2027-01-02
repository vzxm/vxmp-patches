package app.vzxm.patches.alightmotion.tools

import app.morphe.patcher.patch.resourcePatch
import app.vzxm.patches.alightmotion.shared.ALIGHT_MOTION
import org.w3c.dom.Element

@Suppress("unused")
val makeDebuggablePatch = resourcePatch(
    name = "Make debuggable (dev tool)",
    description = "Temporary. Sets android:debuggable so adb can heap-dump. Do not ship.",
    default = false
) {
    compatibleWith(ALIGHT_MOTION)
    execute {
        document("AndroidManifest.xml").use { manifest ->
            val app = manifest.getElementsByTagName("application").item(0) as Element
            app.setAttribute("android:debuggable", "true")
        }
    }
}
