package com.android.internal.telephony;

@android.annotation.Hide
public interface IServiceStateTrackerWrapper {
    default boolean hasPendingRadioPowerOff() {
        return false;
    }
}
