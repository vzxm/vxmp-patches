package app.vzxm.patches.alightmotion.deprotect

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.patch.patch
import app.vzxm.patches.alightmotion.shared.ALIGHT_MOTION

@Suppress("unused")
val disableForceUpdatePatch = patch(
    name = "Disable force update",
    description = "Stops the Bending Spoons force-update screen from blocking the app."
) {
    compatibleWith(ALIGHT_MOTION)

    execute {
        mutableClassDefBy("Lcom/bendingspoons/forceupdater/internal/ForceUpdateActivity\$t9;").methods.first {
            it.name == "X" &&
                it.parameterTypes == listOf("Landroid/content/Context;", "Z") &&
                it.returnType == "V"
        }.addInstructions(0, "return-void")

        mutableClassDefBy("Lcom/bendingspoons/forceupdater/internal/ForceUpdateActivity;").methods.first {
            it.name == "onCreate" &&
                it.parameterTypes == listOf("Landroid/os/Bundle;") &&
                it.returnType == "V"
        }.addInstructions(
            0,
            "invoke-super { p0, p1 }, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V\n" +
                "invoke-virtual { p0 }, Landroid/app/Activity;->finish()V\n" +
                "return-void"
        )
    }
}
