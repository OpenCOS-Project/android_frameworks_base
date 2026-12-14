package com.android.internal.util;

@android.annotation.Hide
public interface IScreenshotHelperExt {
    default boolean takeScreenshotNeedReturn(android.content.Context arg0, int arg1, com.android.internal.util.ScreenshotRequest arg2, android.os.Handler arg3) {
        return false;
    }
}
