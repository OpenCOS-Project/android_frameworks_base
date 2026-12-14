package com.android.internal.widget.floatingtoolbar;

@android.annotation.Hide
public interface ILocalFloatingToolbarPopupHelperExt {
    default int getMenuItemButtonLimitedWidth(boolean arg0, int arg1, int arg2) {
        return 0;
    }
    default void hookAddOverflowButton(boolean arg0) {
    }
    default int hookCalculateOverflowHeight(android.content.Context arg0, int arg1, int arg2, int arg3) {
        return 0;
    }
    default void hookCancelDismissAnimation() {
    }
    default void hookCancelHideAnimation() {
    }
    default void hookCloseOverflow() {
    }
    default android.util.Size hookGetContainerSize() {
        return null;
    }
    default boolean hookIsOverflowAnimating() {
        return false;
    }
    default int hookMaxItemSize(int arg0, int arg1, int arg2) {
        return 0;
    }
    default void hookOpenOverflow() {
    }
    default void hookOverflowButtonSetOnClickListener(android.view.View arg0) {
    }
    default boolean hookPreparePopupContent() {
        return false;
    }
    default boolean hookRefreshCoordinatesAndOverflowDirection(android.content.Context arg0, android.graphics.Rect arg1, android.graphics.Rect arg2, int arg3, int arg4, android.view.View arg5, int[] arg6, android.graphics.Point arg7, android.widget.PopupWindow arg8) {
        return false;
    }
    default void hookRunDismissAnimation(android.view.View arg0) {
    }
    default void hookRunHideAnimation() {
    }
    default void hookRunShowAnimation() {
    }
    default boolean hookSetContentAreaAsTouchableSurface(android.graphics.Region arg0) {
        return false;
    }
    default void hookSetContentContainer(android.view.ViewGroup arg0) {
    }
    default void hookSetMainPanel(android.view.ViewGroup arg0) {
    }
    default void hookSetMainPanelButtonStyle(android.view.View arg0, boolean arg1) {
    }
    default void hookSetMainPanelSize(android.util.Size arg0) {
    }
    default void hookSetOverflowButton(android.widget.ImageButton arg0) {
    }
    default void hookSetOverflowPanel(android.view.View arg0) {
    }
    default void hookSetOverflowPanelSize(android.util.Size arg0) {
    }
    default boolean hookSetPanelsStatesAtRestingPosition(android.content.Context arg0, android.graphics.Point arg1) {
        return false;
    }
    default void hookSetPopupWindow(android.widget.PopupWindow arg0, android.content.Context arg1) {
    }
    default boolean hookShouldShowPopupWindow(android.graphics.Point arg0) {
        return false;
    }
    default void setRunnableAfterWindowDismissed(java.lang.Runnable arg0) {
    }
}
