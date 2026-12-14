package com.android.internal.widget;

@android.annotation.Hide
public interface IPointerLocationViewExt {
    default boolean enableInputLogV() {
        return false;
    }
    default boolean inputLogd(java.lang.String arg0, java.lang.String arg1) {
        return false;
    }
}
