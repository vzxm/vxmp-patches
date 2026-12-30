package app.vzxm.patches.all.misc.extension

import app.morphe.patches.all.misc.extension.sharedExtensionPatch

/**
 * Adds the extension code to the app. Every patch that calls extension code depends on this patch.
 *
 * Adds two extension files:
 * - extensions/shared.mpe is always added. It has Logger, Utils and the settings classes.
 * - extensions/extension.mpe has the code of this project. See extensions/extension.
 *
 * No activity hooks are registered yet, because no extension code needs the app context.
 * Add activityOnCreateExtensionHook() hooks here when one does.
 */
internal val sharedExtensionPatch = sharedExtensionPatch("extension")
