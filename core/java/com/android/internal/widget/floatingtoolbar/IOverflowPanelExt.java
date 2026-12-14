package com.android.internal.widget.floatingtoolbar;

@android.annotation.Hide
public interface IOverflowPanelExt {
    default boolean hookDispatchTouchEvent() {
        return false;
    }
    default boolean hookOverflowPanel() {
        return false;
    }
    default void hookSetScrollerbar(android.view.View arg0) {
    }
    default boolean hookShouldExcludeOverflowButton() {
        return false;
    }
}
