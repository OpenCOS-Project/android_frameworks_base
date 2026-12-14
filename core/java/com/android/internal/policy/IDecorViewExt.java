package com.android.internal.policy;

@android.annotation.Hide
public interface IDecorViewExt {
    default void adjustLayoutParamsForNavigationBar(android.view.WindowManager.LayoutParams arg0) {
    }
    default android.graphics.drawable.Drawable changeWinBackgroundInFlexibleIfNeed(android.graphics.drawable.Drawable arg0) {
        return null;
    }
    default void draw(android.graphics.Canvas arg0, int arg1, int arg2) {
    }
    default void drawOrPunchHoleNavBarBgRect(android.graphics.Canvas arg0, int arg1, int arg2, int arg3, java.lang.String arg4) {
    }
    default android.graphics.Insets fixMarginTopForFlexibleWindow(android.content.Context arg0, int arg1, int arg2, int arg3, android.graphics.Insets arg4) {
        return null;
    }
    default int forceConsumerForNavBarTranslucent(android.view.WindowManager.LayoutParams arg0, android.view.WindowInsets arg1, boolean arg2, int arg3, int arg4, int arg5) {
        return 0;
    }
    default android.graphics.Insets forceMarginByTaskBar(android.graphics.Insets arg0, android.view.WindowInsets arg1, com.android.internal.policy.DecorView arg2) {
        return null;
    }
    default boolean getInputState() {
        return false;
    }
    default int getLegacyNavBarBackgroundColor() {
        return 0;
    }
    default int hookCalculateNavigationBarColor(int arg0, boolean arg1, int arg2, int arg3, int arg4) {
        return 0;
    }
    default boolean hookDecorView(android.content.Context arg0, boolean arg1) {
        return false;
    }
    default int hookNavBarBackgroundColor(com.android.internal.policy.PhoneWindow arg0, android.content.Context arg1) {
        return 0;
    }
    default void hookOnDestroyActionMode(android.animation.ObjectAnimator arg0) {
    }
    default void hookSetColorViewAlpha(android.view.View arg0, int arg1, boolean arg2) {
    }
    default boolean hookSetColorViewAnimate(int arg0, boolean arg1, boolean arg2) {
        return false;
    }
    default void hookSetHandledPrimaryActionMode(android.animation.ObjectAnimator arg0) {
    }
    default void initDarkModeBackgroundColor() {
    }
    default void inputLog(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, android.view.MotionEvent arg3) {
    }
    default void inputLogDebug(java.lang.String arg0) {
    }
    default void inputLogError(java.lang.String arg0) {
    }
    default boolean isClosedSuperFirewall() {
        return false;
    }
    default boolean isDebugSystemBar() {
        return false;
    }
    default boolean isInCompactSplitMode(android.content.Context arg0) {
        return false;
    }
    default boolean isInputDebugLogOn() {
        return false;
    }
    default boolean isInputErrorLogOn() {
        return false;
    }
    default boolean isLastClearNavRect() {
        return false;
    }
    default void markOnDecorLayout(com.android.internal.policy.DecorView arg0, int arg1, int arg2, int arg3, int arg4) {
    }
    default void markOnDecorMeasure(com.android.internal.policy.DecorView arg0, int arg1, int arg2) {
    }
    default void markOnDecorSetFrame(com.android.internal.policy.DecorView arg0, int arg1, int arg2, int arg3, int arg4) {
    }
    default void onConfigurationChanged(android.content.res.Configuration arg0) {
    }
    default void onConfigurationChanged(android.content.res.Configuration arg0, android.content.Context arg1) {
    }
    default void requestLayoutForDarkModeBackgroundView() {
    }
    default void requestUpdateColorViewsForFlexibleWindow(android.content.Context arg0, com.android.internal.policy.DecorView arg1) {
    }
    default void requestUpdateColorViewsForPocketStudio(android.content.Context arg0, com.android.internal.policy.DecorView arg1, android.content.res.Configuration arg2) {
    }
    default void setInputState(android.view.MotionEvent arg0) {
    }
    default void setWindow(android.view.IWindow arg0) {
    }
    default void updateInputState(boolean arg0) {
    }
    default void updateNavigationBarDefaultColor(boolean arg0) {
    }
    default void updatePhoneWindow(com.android.internal.policy.PhoneWindow arg0) {
    }
}
