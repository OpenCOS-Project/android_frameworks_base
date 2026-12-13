package com.oplus.screenshot;

import android.app.ActivityThread;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.WindowManager;

import com.android.internal.util.ScreenshotHelper;

/** @hide */
public class OplusScreenshotManager {
    private static final OplusScreenshotManager sInstance =
            new OplusScreenshotManager();

    private boolean mScreenshotEnabled = true;
    private boolean mLongshotEnabled = true;
    private boolean mScreenshotMode;
    private boolean mLongshotMode;
    private ScreenshotHelper mScreenshotHelper;

    private OplusScreenshotManager() {
    }

    public static OplusScreenshotManager getInstance() {
        return sInstance;
    }

    public boolean isScreenshotEdit() {
        return false;
    }

    public boolean isScreenshotSupported() {
        return true;
    }

    public boolean isScreenshotEnabled() {
        return mScreenshotEnabled;
    }

    public void setScreenshotEnabled(boolean enabled) {
        mScreenshotEnabled = enabled;
    }

    public boolean isScreenshotMode() {
        return mScreenshotMode;
    }

    public boolean isLongshotEnabled() {
        return mLongshotEnabled;
    }

    public void setLongshotEnabled(boolean enabled) {
        mLongshotEnabled = enabled;
    }

    public boolean isLongshotDisabled() {
        return !mLongshotEnabled;
    }

    public boolean isLongshotMode() {
        return mLongshotMode;
    }

    public void takeScreenshot(Bundle bundle) {
        if (!mScreenshotEnabled) {
            return;
        }
        Application application = ActivityThread.currentApplication();
        if (application == null) {
            return;
        }
        synchronized (this) {
            if (mScreenshotHelper == null) {
                mScreenshotHelper = new ScreenshotHelper(application);
            }
        }
        mScreenshotMode = true;
        mScreenshotHelper.takeScreenshot(
                WindowManager.ScreenshotSource.SCREENSHOT_VENDOR_GESTURE,
                new Handler(Looper.getMainLooper()),
                uri -> mScreenshotMode = false);
    }

    public void takeLongshot(boolean z, boolean z2) {
        mLongshotMode = mLongshotEnabled;
    }

    public void stopLongshot() {
        mLongshotMode = false;
    }

    public static final java.lang.String GLOBAL_ACTION_VISIBLE = "global_action_visible";

    public static final java.lang.String NAVIGATIONBAR_VISIBLE = "navigationbar_visible";

    public static final java.lang.String SCREENSHOT_DIRECTION = "screenshot_direction";

    public static final java.lang.String SCREENSHOT_ORIENTATION = "screenshot_orientation";

    public static final java.lang.String SCREENSHOT_SOURCE = "screenshot_source";

    public static final java.lang.String STATUSBAR_VISIBLE = "statusbar_visible";

    public void notifyOverScroll(com.oplus.screenshot.OplusLongshotEvent arg0) {
    }

    public void reportLongshotDumpResult(com.oplus.screenshot.OplusLongshotDump arg0) {
    }
}
