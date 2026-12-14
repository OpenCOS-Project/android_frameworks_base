package com.android.internal.os;

@android.annotation.Hide
public interface IPowerProfileExt {
    default boolean readPowerValuesFromXml(java.util.HashMap arg0, java.util.HashMap arg1) {
        return false;
    }
}
