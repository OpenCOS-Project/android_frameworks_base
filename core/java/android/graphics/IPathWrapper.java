package android.graphics;

@android.annotation.Hide
public interface IPathWrapper {
    default void addSmoothRoundRect(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, android.graphics.Path.Direction arg7) {
    }
    default void addSmoothRoundRect(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, android.graphics.Path.Direction arg6) {
    }
    default void addSmoothRoundRect(android.graphics.RectF arg0, float[] arg1, android.graphics.Path.Direction arg2, float arg3) {
    }
    default void addSmoothRoundRect16(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, android.graphics.Path.Direction arg7) {
    }
    default void addSmoothRoundRect16(android.graphics.RectF arg0, float[] arg1, android.graphics.Path.Direction arg2, float arg3) {
    }
    default android.graphics.IPathExt getPathExt() {
        return null;
    }
}
