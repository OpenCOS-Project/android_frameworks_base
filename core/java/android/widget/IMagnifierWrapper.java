package android.widget;

@android.annotation.Hide
public interface IMagnifierWrapper {
    default void activateActionModeAsyncAfterMagnifierAnimationEnd(java.lang.Runnable arg0) {
    }
    default void dismiss() {
    }
    default void fixMagnifierVisibleBounds(android.content.Context arg0, android.graphics.Rect arg1) {
    }
    default android.widget.IMagnifierExt getMagnifierExtImpl() {
        return null;
    }
    default void requestUpdate() {
    }
    default void setContentPositionForNextDraw(int arg0, int arg1) {
    }
    default void setCursorPosition(float arg0, float arg1, float arg2, float arg3) {
    }
    default void setExtraSourceToMagnifierOffset(int arg0, int arg1) {
    }
    default void show(float arg0, float arg1) {
    }
}
