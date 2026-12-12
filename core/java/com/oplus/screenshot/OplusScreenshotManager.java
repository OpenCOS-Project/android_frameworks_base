package com.oplus.screenshot;

/** @hide */
public class OplusScreenshotManager {
    private static final OplusScreenshotManager sInstance =
            new OplusScreenshotManager();

    private OplusScreenshotManager() {
    }

    public static OplusScreenshotManager getInstance() {
        return sInstance;
    }

    public boolean isScreenshotEdit() {
        return false;
    }
}
