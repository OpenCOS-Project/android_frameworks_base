package com.android.internal.os;

@android.annotation.Hide
public interface IApplicationSharedMemoryWrapper {
    default void enableOplusState(boolean arg0, boolean arg1) {
    }
    default long getOplusState(boolean arg0) {
        return 0L;
    }
    default int[] readOplusFeaturesCache(boolean arg0) {
        return null;
    }
    default void writeOplusFeaturesCache(int[] arg0, boolean arg1) {
    }
}
