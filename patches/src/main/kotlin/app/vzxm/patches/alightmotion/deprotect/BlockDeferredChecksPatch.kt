package app.vzxm.patches.alightmotion.deprotect

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.patch.patch
import app.vzxm.patches.alightmotion.shared.ALIGHT_MOTION

@Suppress("unused")
val blockDeferredChecksPatch = patch(
    name = "Block deferred VM checks",
    description = "Stops PairIP's delayed verification runnable while keeping startup string restore intact."
) {
    compatibleWith(ALIGHT_MOTION)

    execute {
        mutableClassDefBy("Lcom/pairip/VMRunner\$1;").methods.first {
            it.name == "run" && it.parameterTypes == emptyList<String>() && it.returnType == "V"
        }.addInstructions(0, "return-void")
    }
}
