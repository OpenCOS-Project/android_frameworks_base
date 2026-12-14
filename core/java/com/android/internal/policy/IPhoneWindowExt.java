package com.android.internal.policy;

@android.annotation.Hide
public interface IPhoneWindowExt extends android.view.IWindowExt {
    default void checkUIThread() {
    }
    default java.lang.String getActivityName() {
        return null;
    }
    default android.view.ViewGroup getContentParent() {
        return null;
    }
    default int getRecoverNavigationColor(int arg0) {
        return 0;
    }
    default java.lang.CharSequence getWindowTitle() {
        return null;
    }
    default boolean hookEnforceEdgeToEdge(boolean arg0) {
        return false;
    }
    default void hookForInputLogV(java.lang.String arg0) {
    }
    default void hookGenerateLayout(com.android.internal.policy.PhoneWindow arg0, android.content.res.TypedArray arg1, android.content.Context arg2) {
    }
    default void hookUIThread() {
    }
    default void init(android.content.Context arg0) {
    }
    default boolean isFlexibleWindow() {
        return false;
    }
    default boolean isUseDefaultNavigationBarColor() {
        return false;
    }
    default void setSystemBarColor(int arg0) {
    }
    default void updateActivityName(java.lang.String arg0) {
    }
}
