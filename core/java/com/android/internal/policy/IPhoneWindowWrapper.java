package com.android.internal.policy;

@android.annotation.Hide
public interface IPhoneWindowWrapper extends android.view.IWindowWrapper {
    @Override
    default IPhoneWindowExt getExtImpl() {
        return null;
    }
    default android.view.View getContentView() {
        return null;
    }
    default com.android.internal.policy.DecorView getDecorView() {
        return null;
    }
    default java.lang.CharSequence getTitle() {
        return null;
    }
    default boolean isForcedNavigationBarColor() {
        return false;
    }
    default void setForcedNavigationBarColor(boolean arg0) {
    }
    default void setForcedStatusBarColor(boolean arg0) {
    }
}
