package com.android.internal.widget.floatingtoolbar;

@android.annotation.Hide
public interface IOverflowPanelViewHelperExt {
    com.android.internal.widget.floatingtoolbar.IOverflowPanelViewHelperExt DEFAULT = null;
    default int getSuggestLineHeight(android.view.View arg0, int arg1) {
        return 0;
    }
    default int hookGetMenuItemCalculatorWidthMeasureSpec(android.content.Context arg0, int arg1) {
        return 0;
    }
    default int hookGetSidePaddingRes(int arg0) {
        return 0;
    }
    default void hookGetView(android.view.View arg0, int arg1, int arg2) {
    }
    default void hookSetButtonPadding(android.view.View arg0, int arg1, int arg2, int arg3, int arg4) {
    }
    default void hookSetOverflowMenuIconVisible(android.view.View arg0, int arg1) {
    }
    default boolean hookShouldShowIcon(android.view.MenuItem arg0, boolean arg1) {
        return false;
    }
    default void setConvertViewPosition(int arg0) {
    }
    default void setOverflowDirection(boolean arg0) {
    }
    default void setOverflowMenuCount(int arg0) {
    }
}
