package com.oplus.flexiblewindow;

/** @hide */
interface IFlexibleTaskListener {
    oneway void notifySystemEvent(in android.app.ActivityManager.RunningTaskInfo arg0, int arg1);
}
