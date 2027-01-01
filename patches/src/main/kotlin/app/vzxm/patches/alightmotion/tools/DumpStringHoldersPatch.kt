package app.vzxm.patches.alightmotion.tools

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.patch.patch
import app.vzxm.patches.all.misc.extension.sharedExtensionPatch
import app.vzxm.patches.alightmotion.shared.ALIGHT_MOTION

@Suppress("unused")
val dumpStringHoldersPatch = patch(
    name = "Dump string holders (dev tool)",
    description = "Temporary recon tool. Logs restored string constants to logcat tag VXMPDUMP. Do not ship.",
    default = false
) {
    compatibleWith(ALIGHT_MOTION)
    dependsOn(sharedExtensionPatch)

    execute {
        mutableClassDefBy("Lcom/pairip/application/Application;").methods.first {
            it.name == "attachBaseContext" &&
                it.parameterTypes == listOf("Landroid/content/Context;") &&
                it.returnType == "V"
        }.addInstructions(0, "invoke-static {}, Lapp/vzxm/extension/alightmotion/StringDump;->dump()V")
    }
}
