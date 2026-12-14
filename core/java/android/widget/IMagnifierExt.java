package android.widget;

@android.annotation.Hide
public interface IMagnifierExt {
    default void activateActionModeAsyncAfterMagnifierAnimationEnd(java.lang.Runnable arg0) {
    }
    default boolean dismiss() {
        return false;
    }
    default void fixMagnifierVisibleBounds(android.content.Context arg0, android.graphics.Rect arg1) {
    }
    default float getAlpha() {
        return 0f;
    }
    default void getDynamicBounds(android.content.Context arg0, android.graphics.RectF arg1) {
    }
    default int getExtraVerticalSourceToMagnifierOffset() {
        return 0;
    }
    default float getHorizontalOffset() {
        return 0f;
    }
    default int getWindowCoordsExtraX(android.content.Context arg0) {
        return 0;
    }
    default int getWindowCoordsExtraY(android.content.Context arg0) {
        return 0;
    }
    default android.widget.Magnifier.Builder hookCreateBuilderWithOldMagnifierDefaults(android.view.View arg0, android.widget.Magnifier.Builder arg1) {
        return null;
    }
    default android.widget.Magnifier.Builder hookCreateBuilderWithOldMagnifierForOplus(android.view.View arg0, android.widget.Magnifier.Builder arg1) {
        return null;
    }
    default boolean hookFilterPerformPixelCopy(boolean arg0) {
        return false;
    }
    default int hookGetWindowHeight(android.content.Context arg0, int arg1) {
        return 0;
    }
    default int hookGetWindowWidth(android.content.Context arg0, int arg1) {
        return 0;
    }
    default boolean hookPerformDisplayCapture(android.view.View arg0, boolean arg1, android.graphics.Rect arg2, int[] arg3, android.view.SurfaceControl arg4, java.util.function.Consumer arg5) {
        return false;
    }
    default void setCursorPosition(float arg0, float arg1, float arg2, float arg3) {
    }
    default void setExtraSourceToMagnifierOffset(int arg0, int arg1) {
    }
    default boolean show(float arg0, float arg1) {
        return false;
    }
    default void updateClampedCenterZoomCoordsAndOffset(android.graphics.Point arg0) {
    }
    default void updateCurrentClampedWindowCoordinates(int arg0, int arg1) {
    }
    default void updateHandleType(int arg0) {
    }
    default void updatePrevShowSourceCoords(android.graphics.PointF arg0) {
    }
    default boolean verifyNativeParams(android.content.Context arg0, int arg1, int arg2, float arg3, float arg4, float arg5, float arg6, int arg7, int arg8) {
        return false;
    }
    default void verifyOplusParams(android.content.Context arg0, int arg1, int arg2, float arg3, float arg4, boolean arg5) {
    }
}
