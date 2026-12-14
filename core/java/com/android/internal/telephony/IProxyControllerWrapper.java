package com.android.internal.telephony;

@android.annotation.Hide
public interface IProxyControllerWrapper {
    default boolean isCapabilitySwitching() {
        return false;
    }
}
