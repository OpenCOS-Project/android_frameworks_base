package android.widget;

@android.annotation.Hide
public interface IInternalPopupWindowExt {
    default void createRenderNodeForShadow(int arg0, int arg1, int arg2, int arg3) {
    }
    default int getWindowCoordsExtraX() {
        return 0;
    }
    default int getWindowCoordsExtraY() {
        return 0;
    }
    default void hookDrawBitmap(android.graphics.Canvas arg0, android.graphics.Bitmap arg1, android.graphics.Rect arg2, android.graphics.Rect arg3, android.graphics.Paint arg4, boolean arg5, int arg6) {
    }
    default void hookDrawOverlayInnerShadow(android.graphics.Canvas arg0, int arg1, int arg2, int arg3, int arg4) {
    }
    default void hookDrawOverlayStroke(android.graphics.Canvas arg0, int arg1, int arg2, int arg3, int arg4) {
    }
    default void hookForShadowDraw(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
    }
    default int hookGetOffsetX(android.content.Context arg0, int arg1) {
        return 0;
    }
    default int hookGetOffsetY(android.content.Context arg0, int arg1) {
        return 0;
    }
    default int hookGetWindowPositionX(int arg0) {
        return 0;
    }
    default int hookGetWindowPositionY(int arg0) {
        return 0;
    }
    default boolean hookInterceptRequestUpdate(java.lang.Runnable arg0) {
        return false;
    }
    default void hookOutlineSetSmoothRoundRect(android.graphics.Outline arg0, int arg1, int arg2, int arg3, int arg4, float arg5) {
    }
    default void hookPrepareShadowRenderNode(android.graphics.Canvas arg0) {
    }
    default void hookUpdateBitmapOutline(android.graphics.RenderNode arg0, int arg1, int arg2, int arg3, int arg4) {
    }
    default void initParams(android.content.Context arg0) {
    }
    default void setAlpha(float arg0) {
    }
    default void setDynamicBounds(android.graphics.RectF arg0) {
    }
    default void setHorizontalOffset(float arg0) {
    }
    default void setVerticalOffset(float arg0) {
    }
    default void verifyParams(android.content.Context arg0, int arg1, int arg2, float arg3) {
    }
}
