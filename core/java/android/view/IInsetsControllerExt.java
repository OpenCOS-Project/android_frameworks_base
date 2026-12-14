package android.view;

@android.annotation.Hide
public interface IInsetsControllerExt {
    default boolean getUseInsetsAnimationThread() {
        return false;
    }
    default boolean isIgnoreStatusBarAnim(boolean arg0, int arg1, int arg2, android.view.InsetsController.Host arg3) {
        return false;
    }
    default boolean isIgnoreTaskBarAnim(int arg0, android.util.SparseArray arg1) {
        return false;
    }
    default boolean isLogToolRun() {
        return false;
    }
    default void setUseInsetsAnimationThread(boolean arg0, android.content.Context arg1) {
    }
    default boolean shouldSkipImeAnimationCallbacksForFlexible(int arg0, boolean arg1, android.view.InsetsController.Host arg2) {
        return false;
    }
    public interface IStaticExt {
        default void imeAnimatorCancelled(int arg0) {
        }
        default long imeAnimatorFinished(int arg0, long arg1) {
            return 0L;
        }
        default void imeAnimatorStart(int arg0, int arg1, long arg2) {
        }
        default void imeAnimatorUpdate(int arg0, int arg1) {
        }
        default boolean isLogToolRun() {
            return false;
        }
        default long replaceIMEDurationMs(boolean arg0, int arg1) {
            return 0L;
        }
        default android.view.animation.Interpolator replaceIMEInterpolator(android.view.animation.Interpolator arg0) {
            return null;
        }
        default void setAnimationControls(android.util.SparseArray arg0) {
        }
        default void setAnimationFrameRate(int arg0, boolean arg1) {
        }
        default boolean setInsetAnimationTid(int arg0) {
            return false;
        }
    }
}
