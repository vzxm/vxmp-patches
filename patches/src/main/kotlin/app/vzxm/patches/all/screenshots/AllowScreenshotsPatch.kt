package app.vzxm.patches.all.screenshots

import app.morphe.patcher.extensions.InstructionExtensions.getInstruction
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.methodCall
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.matchAllMethodIndicesForEach
import app.morphe.patcher.util.registersUsed
import app.vzxm.patches.all.misc.extension.sharedExtensionPatch

private const val EXTENSION_CLASS = "Lapp/vzxm/extension/all/AllowScreenshotsPatch;"

/**
 * Universal patch, no compatibleWith() so it can be applied to any app.
 * Off by default, because it should only run on apps the user chooses.
 *
 * Android blocks screenshots and screen recordings of a window that has FLAG_SECURE.
 * Apps set it with Window.addFlags() or Window.setFlags(), and the same calls also
 * set other flags, so the calls cannot just be removed. Every call is replaced with
 * a call to the extension, which clears FLAG_SECURE and passes the rest through.
 */
@Suppress("unused")
val allowScreenshotsPatch = patch(
    name = "Allow screenshots",
    description = "Allows screenshots and screen recordings in any app.",
    default = false
) {
    dependsOn(sharedExtensionPatch)

    execute {
        methodCall(
            smali = "Landroid/view/Window;->addFlags(I)V"
        ).matchAllMethodIndicesForEach { index ->
            // The extension calls setFlags() itself. Never rewrite its own calls,
            // or it would call itself until the app crashes.
            if (definingClass == EXTENSION_CLASS) return@matchAllMethodIndicesForEach

            val (windowRegister, flagsRegister) = getInstruction(index).registersUsed

            replaceInstruction(
                index,
                "invoke-static { v$windowRegister, v$flagsRegister }, " +
                        "$EXTENSION_CLASS->addFlags(Landroid/view/Window;I)V"
            )
        }

        methodCall(
            smali = "Landroid/view/Window;->setFlags(II)V"
        ).matchAllMethodIndicesForEach { index ->
            if (definingClass == EXTENSION_CLASS) return@matchAllMethodIndicesForEach

            val (windowRegister, flagsRegister, maskRegister) = getInstruction(index).registersUsed

            replaceInstruction(
                index,
                "invoke-static { v$windowRegister, v$flagsRegister, v$maskRegister }, " +
                        "$EXTENSION_CLASS->setFlags(Landroid/view/Window;II)V"
            )
        }
    }
}
