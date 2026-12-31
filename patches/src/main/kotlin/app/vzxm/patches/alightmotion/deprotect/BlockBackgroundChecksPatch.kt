package app.vzxm.patches.alightmotion.deprotect

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.patch.patch
import app.vzxm.patches.alightmotion.shared.ALIGHT_MOTION

private val RECEIVERS = listOf(
    "Landroidx/core/content/pm/ShortcutManagerCompat\$1;",
    "Landroidx/work/impl/background/systemalarm/ConstraintProxy;",
    "Landroidx/compose/ui/adaptive/MediaQuery_androidKt\$obtainUiMediaScope\$4\$1\$receiver\$1;",
    "Lcom/google/android/gms/ads/internal/util/zzcf;",
    "Lcom/google/android/exoplayer2/audio/AudioCapabilitiesReceiver\$R;",
    "Lcom/fyber/inneractive/sdk/flow/storepromo/ui/b;",
    "Lcom/google/android/gms/measurement/AppMeasurementReceiver;",
    "Landroidx/appcompat/app/AppCompatDelegateImpl\$AutoNightModeManager\$1;",
    "Lcom/google/android/gms/ads/internal/util/zzp;",
    "Lcom/fyber/inneractive/sdk/util/y;",
    "Landroidx/work/impl/constraints/trackers/BroadcastReceiverConstraintTracker\$1;",
    "Landroidx/media3/exoplayer/StreamVolumeManager\$VolumeChangeReceiver;",
    "Lcom/google/android/exoplayer2/StreamVolumeManager\$F;",
    "Landroidx/media3/exoplayer/scheduler/RequirementsWatcher\$DeviceStatusChangeReceiver;",
    "Lcom/facebook/AuthenticationTokenManager\$CurrentAuthenticationTokenChangedBroadcastReceiver;",
    "Landroidx/media3/common/util/NetworkTypeObserver\$Receiver;",
    "Lcom/facebook/CustomTabActivity\$F;",
    "Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher\$F;"
)

private val WORKERS = listOf(
    "Landroidx/work/impl/workers/CombineContinuationsWorker;",
    "Lcom/google/android/gms/ads/internal/offline/buffering/OfflinePingSender;"
)

@Suppress("unused")
val blockBackgroundChecksPatch = patch(
    name = "Block background checks",
    description = "Stops PairIP verification dispatched through SDK receivers and workers."
) {
    compatibleWith(ALIGHT_MOTION)

    execute {
        val receiverParams = listOf("Landroid/content/Context;", "Landroid/content/Intent;")

        for (type in RECEIVERS) {
            mutableClassDefBy(type).methods.first {
                it.name == "onReceive" && it.parameterTypes == receiverParams && it.returnType == "V"
            }.addInstructions(0, "return-void")
        }

        for (type in WORKERS) {
            mutableClassDefBy(type).methods.first {
                it.name == "doWork" && it.parameterTypes == emptyList<String>() &&
                    it.returnType == "Landroidx/work/ListenableWorker\$Result;"
            }.addInstructions(0, "const/4 v0, 0x0\nreturn-object v0")
        }

        mutableClassDefBy("Lcom/pairip/VMRunner\$1;").methods.first {
            it.name == "run" && it.parameterTypes == emptyList<String>() && it.returnType == "V"
        }.addInstructions(0, "return-void")
    }
}
