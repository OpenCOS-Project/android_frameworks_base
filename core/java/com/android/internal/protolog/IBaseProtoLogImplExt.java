package com.android.internal.protolog;

@android.annotation.Hide
public interface IBaseProtoLogImplExt {
    default boolean isProtoEnabled() {
        return false;
    }
    default void log(com.android.internal.protolog.common.LogLevel arg0, com.android.internal.protolog.common.IProtoLogGroup arg1, int arg2, int arg3, java.lang.String arg4, java.lang.Object[] arg5) {
    }
    default void onLogStateChanged(boolean arg0, boolean arg1, com.android.internal.protolog.common.ILogger arg2, java.lang.String[] arg3) {
    }
    default void setLogListener(com.android.internal.protolog.IProtoLogChangeListener arg0) {
    }
    default void setLogMonitor(com.android.internal.protolog.IBaseProtoLogImplExt.LogMonitor arg0) {
    }
    default java.lang.String[] updateGroupList(java.lang.String[] arg0) {
        return null;
    }
    public interface LogMonitor {
        default void log(com.android.internal.protolog.common.LogLevel arg0, com.android.internal.protolog.common.IProtoLogGroup arg1, int arg2, int arg3, java.lang.String arg4, java.lang.Object[] arg5) {
        }
    }
}
