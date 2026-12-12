package com.oplus.screenshot;

/** @hide */
interface IOplusScreenshotManager {
    oneway void takeScreenshot(in android.os.Bundle arg0);
    boolean isScreenshotMode();
    boolean isScreenshotEdit();
    void takeLongshot(boolean arg0, boolean arg1);
    void stopLongshot();
    boolean isLongshotMode();
    boolean isLongshotDisabled();
    void reportLongshotDumpResult(in com.oplus.screenshot.OplusLongshotDump arg0);
    boolean isScreenshotSupported();
    void setScreenshotEnabled(boolean arg0);
    boolean isScreenshotEnabled();
    void setLongshotEnabled(boolean arg0);
    boolean isLongshotEnabled();
    void notifyOverScroll(in com.oplus.screenshot.OplusLongshotEvent arg0);
}
