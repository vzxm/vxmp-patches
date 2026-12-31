package app.vzxm.patches.alightmotion.deprotect

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.patch.patch
import app.vzxm.patches.alightmotion.shared.ALIGHT_MOTION

@Suppress("unused")
val disableStartupLockPatch = patch(
    name = "Disable startup lock",
    description = "Skips the PairIP startup program so the app opens directly."
) {
    compatibleWith(ALIGHT_MOTION)

    execute {
        mutableClassDefBy("Lcom/pairip/StartupLauncher;").methods.first {
            it.name == "launch" && it.parameterTypes == emptyList<String>() && it.returnType == "V"
        }.addInstructions(0, "return-void")
    }
}
