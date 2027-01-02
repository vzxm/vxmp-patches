package app.vzxm.patches.alightmotion.tools

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.mutableClassDefByOrNull
import app.morphe.patcher.patch.patch
import app.vzxm.patches.alightmotion.shared.ALIGHT_MOTION
import app.vzxm.patches.all.misc.extension.sharedExtensionPatch
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction

@Suppress("unused")
val dumpStringHoldersPatch = patch(
    name = "Dump string holders (dev tool)",
    description = "Temporary recon tool. Logs restored string constants to logcat tag VXMPDUMP. Do not ship.",
    default = false
) {
    compatibleWith(ALIGHT_MOTION)
    dependsOn(sharedExtensionPatch)

    execute {
        val hook = "invoke-static {}, Lapp/vzxm/extension/alightmotion/StringDump;->dump()V"
        val targets = listOf(
            "Landroidx/core/app/CoreComponentFactory;",
            "Landroid/app/AppComponentFactory;"
        )
        var hooked = false
        for (type in targets) {
            val cls = mutableClassDefByOrNull(type) ?: continue
            val clinit = cls.methods.firstOrNull { it.name == "<clinit>" } ?: continue
            val instrs = clinit.implementation?.instructions?.toList() ?: continue
            val launchIdx = instrs.indexOfFirst {
                it.opcode == Opcode.INVOKE_STATIC &&
                    (it as? ReferenceInstruction)?.reference?.toString()?.contains("StartupLauncher;->launch") == true
            }
            if (launchIdx >= 0) {
                clinit.addInstructions(launchIdx + 1, hook)
                hooked = true
            }
        }
        if (!hooked) {
            throw app.morphe.patcher.patch.PatchException("Could not hook StartupLauncher call in ComponentFactory")
        }
    }
}
