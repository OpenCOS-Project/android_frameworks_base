package com.android.internal.policy;

@android.annotation.Hide
public interface IDecorViewWrapper {
    default com.android.internal.policy.IDecorViewExt getExtImpl() {
        return null;
    }
    default int getNavbarSize() {
        return 0;
    }
    default int getNavigationBarColor() {
        return 0;
    }
    default com.android.internal.policy.PhoneWindow getWindow() {
        return null;
    }
    default boolean isNavigationBarBgViewScaleWithZero() {
        return false;
    }
    default void updateColorViewsWrapper() {
    }
}
