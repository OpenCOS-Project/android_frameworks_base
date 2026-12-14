package android.graphics;

@android.annotation.Hide
public interface IBaseCanvasWrapper {
    default void drawG2SmoothRoundRectPathShadowEdge(android.graphics.Path arg0, android.graphics.Paint arg1, int arg2, float arg3, float arg4, float arg5, int arg6, float arg7, float arg8, float arg9) {
    }
    default void drawG2SmoothRoundRectShadowEdge(android.graphics.RectF arg0, android.graphics.Paint arg1, float arg2, float arg3, float arg4, int arg5, float arg6, float arg7, float arg8, int arg9, float arg10, float arg11, float arg12) {
    }
    default void drawSmoothRoundRect(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, android.graphics.Paint arg6) {
    }
    default void drawSmoothRoundRect(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, android.graphics.Paint arg6, float arg7) {
    }
    default void drawSmoothRoundRect16(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, android.graphics.Paint arg6, float arg7) {
    }
    default android.graphics.IBaseCanvasExt getExtImpl() {
        return null;
    }
}
