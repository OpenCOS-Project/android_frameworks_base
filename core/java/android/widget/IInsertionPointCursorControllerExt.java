package android.widget;

@android.annotation.Hide
public interface IInsertionPointCursorControllerExt extends android.widget.ICursorControllerExt {
    default void hookOnTouchEvent(android.view.MotionEvent arg0) {
    }
    default boolean hookSkipUpdateCursorPosition(int arg0, int arg1, int arg2, int arg3) {
        return false;
    }
    default void hookStartCursorDrag(android.view.MotionEvent arg0) {
    }
    default void setIsDraggingCursor(android.widget.IEditorExt arg0, boolean arg1) {
    }
    default void setTextView(android.widget.TextView arg0) {
    }
    default void updateOverDragCursor() {
    }
}
