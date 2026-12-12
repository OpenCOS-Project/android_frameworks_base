package android.view;

/** @hide */
interface ITargetTaskCallBack {
    oneway void onTaskFind(in android.app.ActivityManager.RunningTaskInfo arg0, in android.view.SurfaceControl arg1);
}
