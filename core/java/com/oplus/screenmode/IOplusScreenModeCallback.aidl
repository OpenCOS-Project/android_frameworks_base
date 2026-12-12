package com.oplus.screenmode;

/** @hide */
interface IOplusScreenModeCallback {
    oneway void requestRefreshRate(String arg0, int arg1);
    void OnNotificationChange(boolean arg0);
    void notifyRequestNewRefresh(int arg0, boolean arg1, int arg2);
    void notifyMemcStatus(boolean arg0);
    void notifyRefreshRatePriorityChanged(int arg0, int arg1, in android.os.Bundle arg2);
}
