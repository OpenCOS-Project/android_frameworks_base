package com.android.internal.content;

@android.annotation.Hide
public interface IPackageMonitorExt {
    int RESTRICT_IGNORE_ADD_NOREPLACING = 8;
    int RESTRICT_IGNORE_ADD_REPLACING = 4;
    int RESTRICT_IGNORE_CHANGED_NO_ENTIRE = 1;
    int RESTRICT_IGNORE_CHANGED_WM = 2;
    int RESTRICT_IGNORE_RMV_NOREPLACING = 32;
    int RESTRICT_IGNORE_RMV_REPLACING = 16;
    default boolean registerPackageMonitorCallbackWithFlag(android.os.IRemoteCallback arg0, int arg1, android.content.pm.PackageManager arg2) {
        return false;
    }
    default void setRestrictFlag(int arg0) {
    }
}
