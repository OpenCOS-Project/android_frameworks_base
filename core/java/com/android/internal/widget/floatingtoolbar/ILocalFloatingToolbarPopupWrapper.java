package com.android.internal.widget.floatingtoolbar;

@android.annotation.Hide
public interface ILocalFloatingToolbarPopupWrapper {
    default com.android.internal.widget.floatingtoolbar.ILocalFloatingToolbarPopupExt getLocalFloatingToolbarPopupExt() {
        return null;
    }
    default com.android.internal.widget.floatingtoolbar.ILocalFloatingToolbarPopupHelperExt getLocalFloatingToolbarPopupHelperExt() {
        return null;
    }
    default boolean getOpenOverflowUpwards() {
        return false;
    }
    default boolean hasOverflow() {
        return false;
    }
    default boolean hookGetIsOverflowOpen() {
        return false;
    }
    default void hookSetIsOverflowOpen(boolean arg0) {
    }
    default void hookSetSize(android.view.View arg0, android.util.Size arg1) {
    }
    default void setContentAreaAsTouchableSurface() {
    }
    default void setPanelsStatesAtRestingPosition() {
    }
    default void updateOpenOverflowUpwards(boolean arg0) {
    }
    default void updateOverflowHeight(int arg0) {
    }
}
