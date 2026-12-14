package android.widget;

@android.annotation.Hide
public interface ISelectionHandleViewExt extends android.widget.IHandleViewExt {
    default int fixOffsetBeforeCross(float arg0, int arg1, int arg2, int arg3, int arg4, android.graphics.drawable.Drawable arg5, android.widget.TextView arg6) {
        return 0;
    }
    default void hookCrossingHandles() {
    }
    default int hookFixOffsetIfHandleCrossed(int arg0, int arg1) {
        return 0;
    }
    default int hookGetUpdateSelectionEnd(int arg0, int arg1, android.widget.TextView arg2) {
        return 0;
    }
    default int hookGetUpdateSelectionStart(int arg0, int arg1, android.widget.TextView arg2) {
        return 0;
    }
    default boolean hookPositionCursor(boolean arg0) {
        return false;
    }
    default boolean hookSkipWordSelection() {
        return false;
    }
    default void hookUpdateHandleCrossed(boolean arg0) {
    }
    default void hookUpdatePosition(float arg0, float arg1) {
    }
    default void notifyCursorPositionToMagnifier(int arg0, int arg1) {
    }
    default void setSwapCallback(java.lang.Runnable arg0) {
    }
}
