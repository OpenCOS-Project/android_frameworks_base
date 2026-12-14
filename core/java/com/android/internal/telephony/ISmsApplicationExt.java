package com.android.internal.telephony;

@android.annotation.Hide
public interface ISmsApplicationExt {
    int MAIN_USER_ID = 0;
    default int getUserId() {
        return 0;
    }
    default boolean isUserIdEqualMainUserId() {
        return false;
    }
    default java.lang.String[] oemPackageName() {
        return null;
    }
    default void setUserId(int arg0) {
    }
    default boolean shouldWriteMessageForPackage(java.lang.String arg0) {
        return false;
    }
}
