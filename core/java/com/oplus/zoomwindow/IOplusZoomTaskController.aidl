package com.oplus.zoomwindow;

/** @hide */
interface IOplusZoomTaskController {
    boolean registerZoomTaskListener(in com.oplus.zoomwindow.IOplusZoomTaskListener arg0);
    boolean unregisterZoomTaskListener(in com.oplus.zoomwindow.IOplusZoomTaskListener arg0);
    void onZoomStateChanged(in com.oplus.zoomwindow.OplusZoomTaskInfo arg0);
    void onZoomRotateChanged(int arg0, int arg1, in com.oplus.zoomwindow.OplusZoomTaskInfo arg2);
    void requestChangeZoomTask(in android.window.WindowContainerToken arg0, int arg1, boolean arg2);
    void onTransitionEnd(int arg0);
    void setInputToken(in android.window.WindowContainerToken arg0, IBinder arg1);
    void onTransitionStart();
    boolean recentAnimationFinished(int arg0, int arg1, in android.graphics.Rect arg2, int arg3, in android.os.Bundle arg4, boolean arg5, boolean arg6);
    void getCurrentZoomInfo(int arg0, in com.oplus.zoomwindow.IOplusZoomTaskInfoCallback arg1);
}
