package com.oplus.app;

/** @hide */
interface IOplusTaskStackListener {
    oneway void onRecentTaskRemovedForAddTask(int arg0, in android.app.ActivityManager.RunningTaskInfo arg1);
}
