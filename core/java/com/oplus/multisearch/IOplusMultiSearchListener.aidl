package com.oplus.multisearch;

/** @hide */
interface IOplusMultiSearchListener {
    oneway void onBackPressedOnTaskRoot(in android.app.ActivityManager.RunningTaskInfo arg0);
    void onTaskAppeared(in android.app.ActivityManager.RunningTaskInfo arg0, in android.view.SurfaceControl arg1);
    void onTaskInfoChanged(in android.app.ActivityManager.RunningTaskInfo arg0);
    void onTaskVanished(in android.app.ActivityManager.RunningTaskInfo arg0);
}
