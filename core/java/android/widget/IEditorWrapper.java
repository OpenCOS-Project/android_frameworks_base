package android.widget;

@android.annotation.Hide
public interface IEditorWrapper {
    default int clampHorizontalPosition(float arg0) {
        return 0;
    }
    default android.widget.IEditorExt getEditorExt() {
        return null;
    }
    default java.lang.Runnable getInvalidateActionModeAsync() {
        return null;
    }
    default android.widget.IMagnifierMotionAnimatorWrapper getMagnifierAnimatorWrapper() {
        return null;
    }
    default long getShowCursor() {
        return 0L;
    }
    default android.view.ActionMode getTextActionMode() {
        return null;
    }
    default android.widget.TextView getTextView() {
        return null;
    }
    default void resumeBlink() {
    }
    default void setShowCursor(long arg0) {
    }
    default void suspendBlink() {
    }
    default void toggleInsertionActionMode() {
    }
    public interface ICursorControllerWrapper {
        default android.widget.ICursorControllerExt getCursorControllerExt() {
            return null;
        }
    }
    public interface IInsertionPointCursorControllerWrapper extends android.widget.IEditorWrapper.ICursorControllerWrapper {
        @Override
        default IInsertionPointCursorControllerExt getCursorControllerExt() {
            return null;
        }
        default android.graphics.drawable.Drawable getCursorDrawable() {
            return null;
        }
        default android.widget.Editor getEditor() {
            return null;
        }
        default void setOverDragCursorDirty(boolean arg0) {
        }
        default void setTextView(android.widget.TextView arg0) {
        }
        default void startCursorDrag(android.view.MotionEvent arg0) {
        }
        default void updateCursorBounds(float arg0, float arg1, float arg2, float arg3) {
        }
    }
    public interface ISelectionModifierCursorControllerWrapper extends android.widget.IEditorWrapper.ICursorControllerWrapper {
        default void activateActionModeAsyncAfterMagnifierAnimationEnd(java.lang.Runnable arg0) {
        }
        default android.widget.Editor.SelectionHandleView getEndHandle() {
            return null;
        }
        default android.widget.Editor.SelectionHandleView getStartHandle() {
            return null;
        }
        default void reloadHandleDrawables() {
        }
        default void setMaxTouchOffset(int arg0) {
        }
        default void setMinTouchOffset(int arg0) {
        }
        default void updateHandleView(android.widget.Editor.SelectionHandleView arg0, android.widget.Editor.SelectionHandleView arg1) {
        }
    }
}
