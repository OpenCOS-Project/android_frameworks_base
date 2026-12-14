package android.graphics;

@android.annotation.Hide
public interface IPathExt {
    float WEIGHT_DEFAULT = 0f;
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
    default float getWeight() {
        return 0f;
    }
    default void hookAddRect() {
    }
    default void hookAddRoundRect(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, android.graphics.Path.Direction arg6) {
    }
    default void hookAddRoundRect(float arg0, float arg1, float arg2, float arg3, float[] arg4, android.graphics.Path.Direction arg5) {
    }
    default void hookPath(android.graphics.IPathExt arg0) {
    }
    default boolean isAddArea() {
        return false;
    }
}
