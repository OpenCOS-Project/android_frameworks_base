package com.android.server.oplus;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.WindowManager;

import com.android.internal.util.ScreenshotHelper;
import com.oplus.screenshot.OplusLongshotDump;
import com.oplus.screenshot.OplusLongshotEvent;

public class OplusScreenshotManagerImpl
        extends com.oplus.screenshot.IOplusScreenshotManager.Stub {
    private final Context mContext;
    private boolean mScreenshotEnabled = true;
    private boolean mLongshotEnabled = true;
    private boolean mScreenshotMode;
    private boolean mLongshotMode;
    private ScreenshotHelper mScreenshotHelper;

    public OplusScreenshotManagerImpl(Context context) {
        mContext = context;
    }

    @Override
    public void takeScreenshot(Bundle bundle) {
        if (!mScreenshotEnabled) {
            return;
        }
        synchronized (this) {
            if (mScreenshotHelper == null) {
                mScreenshotHelper = new ScreenshotHelper(mContext);
            }
        }
        mScreenshotMode = true;
        mScreenshotHelper.takeScreenshot(
                WindowManager.ScreenshotSource.SCREENSHOT_VENDOR_GESTURE,
                new Handler(Looper.getMainLooper()),
                uri -> mScreenshotMode = false);
    }

    @Override
    public boolean isScreenshotMode() {
        return mScreenshotMode;
    }

    @Override
    public boolean isScreenshotEdit() {
        return false;
    }

    @Override
    public void takeLongshot(boolean z, boolean z2) {
        mLongshotMode = mLongshotEnabled;
    }

    @Override
    public void stopLongshot() {
        mLongshotMode = false;
    }

    @Override
    public boolean isLongshotMode() {
        return mLongshotMode;
    }

    @Override
    public boolean isLongshotDisabled() {
        return !mLongshotEnabled;
    }

    @Override
    public void reportLongshotDumpResult(OplusLongshotDump dump) {
    }

    @Override
    public boolean isScreenshotSupported() {
        return true;
    }

    @Override
    public void setScreenshotEnabled(boolean enabled) {
        mScreenshotEnabled = enabled;
    }

    @Override
    public boolean isScreenshotEnabled() {
        return mScreenshotEnabled;
    }

    @Override
    public void setLongshotEnabled(boolean enabled) {
        mLongshotEnabled = enabled;
        if (!enabled) {
            mLongshotMode = false;
        }
    }

    @Override
    public boolean isLongshotEnabled() {
        return mLongshotEnabled;
    }

    @Override
    public void notifyOverScroll(OplusLongshotEvent event) {
    }
}
