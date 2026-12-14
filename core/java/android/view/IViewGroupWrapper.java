package android.view;

@android.annotation.Hide
public interface IViewGroupWrapper {
    default void dispatchGetDisplayList() {
    }
    default void drawRectCorners(android.graphics.Canvas arg0, int arg1, int arg2, int arg3, int arg4, android.graphics.Paint arg5, int arg6, int arg7) {
    }
    default boolean isTransformedTouchPointInView(float arg0, float arg1, android.view.View arg2, android.graphics.PointF arg3) {
        return false;
    }
}
