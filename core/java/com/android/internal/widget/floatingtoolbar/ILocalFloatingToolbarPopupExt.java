package com.android.internal.widget.floatingtoolbar;

@android.annotation.Hide
public interface ILocalFloatingToolbarPopupExt {
    int MAX_OVERFLOW_SIZE = 4;
    int MIN_OVERFLOW_SIZE = 2;
    float NUM_0_5 = 0f;
    float NUM_1_5 = 0f;
    default void addRoundCornerAnimation(android.view.animation.AnimationSet arg0, android.view.animation.Interpolator arg1, int arg2, boolean arg3, android.view.ViewGroup arg4) {
    }
    default int hookCalOverflowGridMaximumWidth(android.content.Context arg0, int arg1) {
        return 0;
    }
    default int hookCalOverflowTotalItemHeight(android.content.Context arg0, int arg1, int arg2) {
        return 0;
    }
    default int hookCalculateOverflowExtension(android.view.ViewGroup arg0, int arg1) {
        return 0;
    }
    default void hookClearPanels(com.android.internal.widget.floatingtoolbar.IOverflowPanelViewHelperExt arg0, int arg1) {
    }
    default android.view.ViewGroup hookCreateContentContainer(android.content.Context arg0) {
        return null;
    }
    default android.view.View hookCreateMenuItemButton(android.content.Context arg0) {
        return null;
    }
    default android.widget.ImageButton hookCreateOverflowButton(android.content.Context arg0, int arg1) {
        return null;
    }
    default void hookCreateOverflowPanelAfterOverflowPanel(android.widget.ListView arg0) {
    }
    default void hookCreateOverflowPanelAtAdapterGetView(com.android.internal.widget.floatingtoolbar.IOverflowPanelViewHelperExt arg0, int arg1, boolean arg2) {
    }
    default void hookFloatingToolbarPopupAfterOverflowPanelViewHelper(com.android.internal.widget.floatingtoolbar.IOverflowPanelViewHelperExt arg0) {
    }
    default android.graphics.drawable.Drawable hookFloatingToolbarPopupForArrow(android.content.Context arg0, int arg1) {
        return null;
    }
    default int hookFloatingToolbarPopupForLineHeight(android.content.Context arg0, int arg1) {
        return 0;
    }
    default android.graphics.drawable.Drawable hookFloatingToolbarPopupForOverflow(android.content.Context arg0, int arg1) {
        return null;
    }
    default android.graphics.drawable.AnimatedVectorDrawable hookFloatingToolbarPopupForToArrow(android.content.Context arg0, int arg1) {
        return null;
    }
    default android.graphics.drawable.AnimatedVectorDrawable hookFloatingToolbarPopupForToOverflow(android.content.Context arg0, int arg1) {
        return null;
    }
    default int hookGetFirstItemPaddingStart(android.content.Context arg0, int arg1) {
        return 0;
    }
    default int hookGetLastItemPaddingEnd(android.content.Context arg0, int arg1) {
        return 0;
    }
    default int hookGetMainPanelPaddingEnd(android.content.Context arg0, int arg1) {
        return 0;
    }
    default int hookGetMarginHorizontal(int arg0) {
        return 0;
    }
    default int hookGetMarginVertical(int arg0) {
        return 0;
    }
    default int hookGetOverflowBtnExtraStartX(android.view.View arg0) {
        return 0;
    }
    default int hookGetShadowSize(android.content.Context arg0) {
        return 0;
    }
    default void hookLayoutOverflowPanelItems(com.android.internal.widget.floatingtoolbar.IOverflowPanelViewHelperExt arg0, int arg1) {
    }
    default java.lang.Integer hookMaxOverflowSize() {
        return null;
    }
    default java.lang.Integer hookMinOverflowSize() {
        return null;
    }
    default void hookSetBlurDrawable(android.view.View arg0) {
    }
    default void hookSetElevation(android.view.View arg0) {
    }
    default boolean hookSetPopupBackground() {
        return false;
    }
    default android.widget.ImageView hookUpdateMenuItemButtonForIcon(android.view.View arg0) {
        return null;
    }
    default android.widget.TextView hookUpdateMenuItemButtonForText(android.view.View arg0) {
        return null;
    }
    default boolean isAiWriterMenu(android.view.MenuItem arg0) {
        return false;
    }
    default void loadAppIcon(android.view.MenuItem arg0, android.widget.ImageView arg1, android.widget.TextView arg2) {
    }
    default void loadSystemDefaultIcon(android.content.Context arg0, android.view.MenuItem arg1, java.util.Map arg2) {
    }
}
