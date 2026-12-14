package android.widget;

@android.annotation.Hide
public interface IEditorExt {
    default void activateActionModeAsyncAfterWindowAnimationEnd(java.lang.Runnable arg0) {
    }
    default void cancelToggleInsertionActionMode() {
    }
    default void editorDetachFromWindow(android.widget.Editor arg0) {
    }
    default int getExtraCursorWidth(android.widget.Editor arg0) {
        return 0;
    }
    default int getExtraFloatingToolbarShowDelay() {
        return 0;
    }
    default int getExtraLeftOffset(android.widget.Editor arg0) {
        return 0;
    }
    default boolean getIsOplusInsertionActionModeStartPending() {
        return false;
    }
    default android.graphics.RectF getNativeCursorBounds() {
        return null;
    }
    default android.view.View.DragShadowBuilder getOplusTextThumbnailBuilder(android.view.View arg0, java.lang.String arg1) {
        return null;
    }
    default android.graphics.RectF getOverDragCursorBounds() {
        return null;
    }
    default boolean getShouldDrawOverDragCursor(android.view.View arg0) {
        return false;
    }
    default boolean[] handleCursorControllersEnabled(boolean arg0, boolean arg1) {
        return null;
    }
    default void handleKeyCodeDelDown(android.widget.Editor arg0, android.view.KeyEvent arg1) {
    }
    default void handleKeyCodeDelUp(android.widget.Editor arg0, android.view.KeyEvent arg1) {
    }
    default void hookBeforeDrawTextBlock(android.widget.TextView arg0, android.graphics.Canvas arg1) {
    }
    default void hookDrawCursor(android.graphics.Canvas arg0, android.graphics.drawable.Drawable arg1) {
    }
    default void hookFireIntent(android.widget.TextView arg0, android.content.Intent arg1) {
    }
    default boolean hookFixDiscardNextActionUpState(boolean arg0) {
        return false;
    }
    default android.graphics.drawable.Drawable hookGetSelectHandleCenter(android.graphics.drawable.Drawable arg0) {
        return null;
    }
    default android.graphics.drawable.Drawable hookGetSelectHandleLeft(android.graphics.drawable.Drawable arg0) {
        return null;
    }
    default android.graphics.drawable.Drawable hookGetSelectHandleRight(android.graphics.drawable.Drawable arg0) {
        return null;
    }
    default void hookHandleViewMovingUpdateMagnifier(java.lang.Runnable arg0) {
    }
    default boolean hookHideFloatingToolbar(android.view.MotionEvent arg0, int arg1) {
        return false;
    }
    default boolean hookIgnoreSelectionHighlight(boolean arg0) {
        return false;
    }
    default boolean hookIsPositionOnTextWhenDetectingDoubleTap(boolean arg0) {
        return false;
    }
    default void hookLastInsertionOffsetBeforeLongClick(int arg0) {
    }
    default void hookLoadCursorDrawable(android.graphics.drawable.Drawable arg0) {
    }
    default boolean hookLongPressInEmptySpace(boolean arg0, float arg1, float arg2, float arg3, float arg4, int arg5) {
        return false;
    }
    default void hookOnFocusChanged(boolean arg0) {
    }
    default void hookOnTouchEvent(android.view.MotionEvent arg0) {
    }
    default void hookSetSelectionBounds(android.graphics.RectF arg0, int arg1) {
    }
    default boolean hookSkipOnTouchUpEvent() {
        return false;
    }
    default void hookStartInsertionActionModeTouchUp(boolean arg0, boolean arg1, boolean arg2) {
    }
    default void hookStartInsertionActionModeWhenEditorEmpty(boolean arg0, boolean arg1) {
    }
    default boolean isCursorBeyondLine(android.view.View arg0) {
        return false;
    }
    default boolean isFromStylus(android.widget.Editor arg0, android.view.MotionEvent arg1) {
        return false;
    }
    default boolean isOplusReorderActionMenu(android.content.Intent arg0) {
        return false;
    }
    default boolean isOverDragCursorDirty() {
        return false;
    }
    default boolean isSelectionHandleBeyondLine(android.view.View arg0, int arg1, float arg2) {
        return false;
    }
    default void layout(int arg0, int arg1, java.lang.CharSequence arg2, android.widget.TextView arg3) {
    }
    default boolean needAllSelected() {
        return false;
    }
    default boolean needHook() {
        return false;
    }
    default void onInitializeReorderActionMenu(android.view.Menu arg0, android.content.Context arg1, android.widget.TextView arg2) {
    }
    default void onPostPrepareActionMode(android.content.Context arg0, android.view.Menu arg1) {
    }
    default boolean performVibrateForCursorDragging(boolean arg0, android.widget.TextView arg1) {
        return false;
    }
    default boolean performVibrateForCursorOffsetChange(boolean arg0, boolean arg1, android.widget.TextView arg2) {
        return false;
    }
    default boolean performVibrateForSelectionUpdate(boolean arg0, boolean arg1, android.widget.TextView arg2, int arg3) {
        return false;
    }
    default boolean raiseOplusMenuPriority(int arg0, java.lang.CharSequence arg1, android.content.Intent arg2, android.content.pm.ResolveInfo arg3, android.view.Menu arg4) {
        return false;
    }
    default boolean refreshCursorRenderTime(android.widget.Editor arg0) {
        return false;
    }
    default void scaleCursorAnchorInfo(android.view.View arg0, android.view.inputmethod.CursorAnchorInfo.Builder arg1, float arg2, float arg3, float arg4, float arg5, int arg6) {
    }
    default boolean selectAllText(android.widget.TextView arg0) {
        return false;
    }
    default void setBackground(android.widget.ListView arg0, android.graphics.drawable.ColorDrawable arg1) {
    }
    default void setEditorUtils(android.widget.Editor arg0) {
    }
    default android.graphics.drawable.Drawable setIcon(android.content.Context arg0, android.graphics.drawable.Drawable arg1) {
        return null;
    }
    default void setIsDraggingCursor(boolean arg0) {
    }
    default void setIsOplusInsertionActionModeStartPending(boolean arg0) {
    }
    default void setLastOffset(int arg0) {
    }
    default void setOverDragCursorDirty(boolean arg0) {
    }
    default boolean setSearchMenuItem(int arg0, android.content.Intent arg1, java.lang.CharSequence arg2, android.content.pm.ResolveInfo arg3, android.view.Menu arg4) {
        return false;
    }
    default boolean setSpeechAssistMenuItem(int arg0, android.content.Intent arg1, java.lang.CharSequence arg2, android.content.pm.ResolveInfo arg3, android.view.Menu arg4) {
        return false;
    }
    default android.graphics.drawable.Drawable setSystemMenuIcon(android.content.Context arg0, int arg1, android.graphics.drawable.Drawable arg2) {
        return null;
    }
    default boolean shouldUseOplusInsertionHandleStyle() {
        return false;
    }
    default boolean shouldUseOplusSelectionHandleStyle() {
        return false;
    }
    default boolean skipTouchPadButtonState(android.view.MotionEvent arg0) {
        return false;
    }
    default void snapToNativeBounds(boolean arg0) {
    }
    default void startInsertionActionMode(android.view.ActionMode arg0, int arg1, android.widget.Editor arg2) {
    }
    default void toHandleItemClicked(int arg0, android.widget.TextView arg1, android.widget.Editor arg2) {
    }
    default void tryGetInsertionHandleTint() {
    }
    default void updateFakeBounds(float arg0, float arg1, float arg2, float arg3, boolean arg4) {
    }
    default void updateNativeBounds(float arg0, float arg1, float arg2, float arg3) {
    }
    default void updateSelectAllItem(android.view.Menu arg0, android.widget.TextView arg1) {
    }
}
