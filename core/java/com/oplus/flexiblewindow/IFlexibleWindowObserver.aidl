package com.oplus.flexiblewindow;

/** @hide */
interface IFlexibleWindowObserver {
    void onBackPressedOnTaskRoot(in android.app.ActivityManager.RunningTaskInfo arg0);
    void onTaskAppeared(in android.app.ActivityManager.RunningTaskInfo arg0, in android.view.SurfaceControl arg1);
    void onTaskInfoChanged(in android.app.ActivityManager.RunningTaskInfo arg0, in android.view.SurfaceControl arg1);
    void onTaskVanished(in android.app.ActivityManager.RunningTaskInfo arg0);
    void onTaskReparent(in android.app.ActivityManager.RunningTaskInfo arg0, in android.view.SurfaceControl arg1);
    void onTaskRectOrientationChanged(in android.app.ActivityManager.RunningTaskInfo arg0, in android.graphics.Rect arg1);
}
