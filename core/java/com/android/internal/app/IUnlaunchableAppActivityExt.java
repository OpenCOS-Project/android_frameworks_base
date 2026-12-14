package com.android.internal.app;

@android.annotation.Hide
public interface IUnlaunchableAppActivityExt {
    default int adjustThemeResIdForDialog() {
        return 0;
    }
}
