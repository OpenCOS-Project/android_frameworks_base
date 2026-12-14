package com.android.internal.pm.parsing.pkg;

@android.annotation.Hide
public interface IPackageImplExt {
    default boolean getHasOnBackInvokedValue() {
        return false;
    }
    default boolean getPackageImmutable() {
        return false;
    }
    default void setHasOnBackInvokedValue(boolean arg0) {
    }
    default void setPackageImmutable(boolean arg0) {
    }
}
