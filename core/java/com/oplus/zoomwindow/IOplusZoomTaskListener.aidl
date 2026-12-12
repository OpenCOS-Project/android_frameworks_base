package com.oplus.zoomwindow;

/** @hide */
interface IOplusZoomTaskListener {
    oneway void onZoomEnter(in com.oplus.zoomwindow.OplusZoomTaskInfo arg0, in android.app.ActivityManager.RunningTaskInfo arg1, in android.view.SurfaceControl arg2);
    void onZoomTaskChanged(in com.oplus.zoomwindow.OplusZoomTaskInfo arg0);
    void onZoomExit(in com.oplus.zoomwindow.OplusZoomTaskInfo arg0, in android.app.ActivityManager.RunningTaskInfo arg1);
    void notifyZoomTaskEvent(int arg0, int arg1);
    void notifySystemEvent(int arg0);
    void requestChangeZoomState(int arg0, int arg1, boolean arg2);
    void onRemoteTransitionStart(int arg0, in android.view.RemoteAnimationTarget[] arg1);
    void onRemoteTransitionCancel(int arg0, in android.view.IRemoteAnimationFinishedCallback arg1);
    void notifyShowCompatibilityToast(int arg0, int arg1, String arg2, String arg3, in android.os.Bundle arg4);
    void getCurrentZoomInfo(int arg0, in com.oplus.zoomwindow.IOplusZoomTaskInfoCallback arg1);
}
