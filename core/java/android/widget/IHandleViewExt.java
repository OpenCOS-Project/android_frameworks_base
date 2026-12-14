package android.widget;

@android.annotation.Hide
public interface IHandleViewExt {
    java.lang.String CALCULATOR_PACKAGE_NAME = "com.coloros.calculator";
    default int getOffsetMagnifierShowCoordinateVertical(android.graphics.drawable.Drawable arg0) {
        return 0;
    }
    default void hookContainer(android.widget.PopupWindow arg0) {
    }
    default void hookGetHandleBounds(android.graphics.Rect arg0, android.graphics.drawable.Drawable arg1) {
    }
    default boolean hookGetHotspotX(android.graphics.drawable.Drawable arg0) {
        return false;
    }
    default float hookGetIdealVerticalOffset(float arg0, float arg1) {
        return 0f;
    }
    default float hookGetMagnifierShowCoordinateLeftBounds(float arg0, android.widget.TextView arg1, float arg2) {
        return 0f;
    }
    default float hookGetMagnifierShowCoordinateRightBounds(float arg0, android.widget.TextView arg1, float arg2) {
        return 0f;
    }
    default int hookGetMinWidth(int arg0) {
        return 0;
    }
    default int hookGetPositionYWhenCursorOffset(int arg0, android.text.Layout arg1, int arg2) {
        return 0;
    }
    default float hookGetTouchOffsetY(float arg0, float arg1) {
        return 0f;
    }
    default void hookOnTouchEvent(android.view.MotionEvent arg0, android.widget.Editor arg1, android.widget.IHandleViewWrapper arg2, android.graphics.drawable.Drawable arg3) {
    }
    default void hookPositionAtCursorOffset(int arg0, int arg1) {
    }
    default boolean hookShouldShow(boolean arg0, android.widget.Editor arg1, float arg2, float arg3) {
        return false;
    }
    default boolean hookShouldUpdatePosition(android.widget.Editor arg0) {
        return false;
    }
    default void hookUpdateHandleLineHeight(android.widget.TextView arg0, int arg1, android.graphics.drawable.Drawable arg2, android.graphics.drawable.Drawable arg3) {
    }
    default void hookUpdatePosition(android.graphics.drawable.Drawable arg0, int[] arg1, int arg2, int arg3, int arg4, android.widget.TextView arg5, android.widget.IEditorExt arg6, android.widget.IHandleViewWrapper arg7) {
    }
    default boolean keepHandleInvisible(android.widget.TextView arg0) {
        return false;
    }
    default boolean keepSuspendBlink(android.widget.Editor arg0) {
        return false;
    }
    default float transformTouchX(float arg0, android.view.MotionEvent arg1, int arg2, int arg3) {
        return 0f;
    }
    default void updateHandleTypeToMagnifier(android.widget.Magnifier arg0) {
    }
    default void updateLineAndOffset(int arg0, int arg1) {
    }
}
