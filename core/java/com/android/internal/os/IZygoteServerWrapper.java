package com.android.internal.os;

@android.annotation.Hide
public interface IZygoteServerWrapper {
    default void setUsapPoolRefillDelayMs(int arg0) {
    }
    default void setUsapPoolRefillThreshold(int arg0) {
    }
    default void setUsapPoolSizeMax(int arg0) {
    }
    default void setUsapPoolSizeMin(int arg0) {
    }
}
