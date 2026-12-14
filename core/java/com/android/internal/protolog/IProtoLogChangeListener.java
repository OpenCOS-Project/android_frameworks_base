package com.android.internal.protolog;

@android.annotation.Hide
public interface IProtoLogChangeListener {
    default void onLogStateChanged(boolean arg0, boolean arg1, com.android.internal.protolog.common.ILogger arg2, java.lang.String[] arg3) {
    }
}
