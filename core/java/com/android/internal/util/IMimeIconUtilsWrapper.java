package com.android.internal.util;

@android.annotation.Hide
public interface IMimeIconUtilsWrapper {
    default android.content.ContentResolver.MimeTypeInfo buildTypeInfo(java.lang.String arg0, int arg1, int arg2, int arg3) {
        return null;
    }
    default android.util.ArrayMap getCache() {
        return null;
    }
}
