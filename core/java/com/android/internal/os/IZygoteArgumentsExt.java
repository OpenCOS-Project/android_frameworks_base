package com.android.internal.os;

@android.annotation.Hide
public interface IZygoteArgumentsExt {
    default boolean canParseArg(java.lang.String arg0) {
        return false;
    }
    default void doParseArg(java.lang.String arg0) {
    }
    default java.lang.String[] getOplusHiddenApiExemptions() {
        return null;
    }
}
