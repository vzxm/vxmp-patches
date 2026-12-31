package app.vzxm.patches.alightmotion.deprotect

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.patch.patch
import app.vzxm.patches.alightmotion.shared.ALIGHT_MOTION

private const val LICENSE_CLIENT = "Lcom/pairip/licensecheck/LicenseClient;"
private const val TRIAL_CLIENT = "Lcom/pairip/licensecheck/TrialClient;"
private const val LICENSE_CHECK_EXCEPTION = "Lcom/pairip/licensecheck/LicenseCheckException;"
private const val REPEATED_CHECK_METADATA = "Lcom/pairip/licensecheck/RepeatedCheckMetadata;"

@Suppress("unused")
val bypassLicenseCheckPatch = patch(
    name = "Bypass license check",
    description = "Disables PairIP license verification, paywall, error dialogs, and trial shutdown."
) {
    compatibleWith(ALIGHT_MOTION)

    execute {
        val licenseClient = mutableClassDefBy(LICENSE_CLIENT)

        fun kill(name: String, parameters: List<String>) {
            licenseClient.methods.first {
                it.name == name && it.parameterTypes == parameters && it.returnType == "V"
            }.addInstructions(0, "return-void")
        }

        kill("checkLicense", listOf("Landroid/content/Context;"))
        kill("initializeLicenseCheck", emptyList())
        kill("checkLicenseInternal", listOf("Landroid/os/IBinder;"))
        kill("bindToLicensingService", listOf("Z"))
        kill("initiateFreshLicensingServiceConnection", listOf("Z"))
        kill("processResponse", listOf("I", "Landroid/os/Bundle;"))
        kill("startPaywallActivity", listOf("Landroid/app/PendingIntent;"))
        kill("startErrorDialogActivity", emptyList())
        kill("handleError", listOf(LICENSE_CHECK_EXCEPTION))
        kill("retryOrThrow", listOf(LICENSE_CHECK_EXCEPTION))
        kill("retryOrThrow", listOf(LICENSE_CHECK_EXCEPTION, "Z", "Z"))
        kill("onLicenseCheckTimeout", listOf("I"))
        kill("scheduleAppShutdown", emptyList())
        kill("scheduleRepeatedLicenseCheck", listOf(REPEATED_CHECK_METADATA))
        kill("handleTrialEnd", emptyList())
        kill("stopTrial", listOf("Landroid/content/Context;"))

        mutableClassDefBy(TRIAL_CLIENT).methods.first {
            it.name == "stopTrial" &&
                it.parameterTypes == listOf("Landroid/content/Context;") &&
                it.returnType == "V"
        }.addInstructions(0, "return-void")
    }
}
