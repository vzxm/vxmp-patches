package app.vzxm.patches.alightmotion.deprotect

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.patch.patch
import app.vzxm.patches.alightmotion.shared.ALIGHT_MOTION

@Suppress("unused")
val bypassSignatureCheckPatch = patch(
    name = "Bypass signature check",
    description = "Stops PairIP from rejecting the re-signed APK."
) {
    compatibleWith(ALIGHT_MOTION)

    execute {
        val signatureCheck = mutableClassDefBy("Lcom/pairip/SignatureCheck;")

        signatureCheck.methods.first {
            it.name == "verifyIntegrity" &&
                it.parameterTypes == listOf("Landroid/content/Context;") &&
                it.returnType == "V"
        }.addInstructions(0, "return-void")

        signatureCheck.methods.first {
            it.name == "verifySignatureMatches" &&
                it.parameterTypes == listOf("Ljava/lang/String;") &&
                it.returnType == "Z"
        }.addInstructions(0, "const/4 v0, 0x1\nreturn v0")
    }
}
