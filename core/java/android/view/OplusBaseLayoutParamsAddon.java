package android.view;

import android.view.WindowManager.LayoutParams;

/** @hide */
@android.annotation.Hide
public final class OplusBaseLayoutParamsAddon {
    private OplusBaseLayoutParamsAddon() {
    }

    public static void setDropSysAnimation(LayoutParams params, boolean drop) {
        if (drop) {
            params.oplusFlags |= OplusBaseLayoutParams.FLAG_NO_DROP_ANIMATION;
        } else {
            params.oplusFlags &= ~OplusBaseLayoutParams.FLAG_NO_DROP_ANIMATION;
        }
    }

    public static void setBackGestureRestriction(LayoutParams params, int restriction) {
        params.backGestureRestriction = restriction;
    }

    public static void setOplusFlags(LayoutParams params, int flags) {
        params.oplusFlags = flags;
    }

    public static final android.view.OplusBaseLayoutParamsAddon INSTANCE = new OplusBaseLayoutParamsAddon();
}
