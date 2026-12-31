package app.vzxm.extension.all;

import android.view.Window;
import android.view.WindowManager;

@SuppressWarnings("unused")
public final class AllowScreenshotsPatch {

    private static final int FLAG_SECURE = WindowManager.LayoutParams.FLAG_SECURE;

    /**
     * Injection point. Called instead of {@link Window#addFlags(int)}.
     * The mask includes FLAG_SECURE, so a secure flag set earlier is cleared too.
     */
    public static void addFlags(Window window, int flags) {
        window.setFlags(flags & ~FLAG_SECURE, flags | FLAG_SECURE);
    }

    /**
     * Injection point. Called instead of {@link Window#setFlags(int, int)}.
     * The mask always includes FLAG_SECURE, so it is cleared even when the
     * app did not include it in the mask.
     */
    public static void setFlags(Window window, int flags, int mask) {
        window.setFlags(flags & ~FLAG_SECURE, mask | FLAG_SECURE);
    }
}
