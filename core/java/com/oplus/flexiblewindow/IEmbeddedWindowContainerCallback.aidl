package com.oplus.flexiblewindow;

/** @hide */
interface IEmbeddedWindowContainerCallback {
    oneway void adjustFlexiblePositionForIme(boolean arg0, int arg1);
    void onRecentsAnimationExecuting(boolean arg0, int arg1);
    void autoScaleToOriginPosition();
    void startThreeSplitFromNormalSplit(in android.content.Intent arg0, int arg1);
    void startReplaceSplitWhenNormalSplit(int arg0, in android.content.Intent arg1, int arg2, int arg3);
    void notifyFlexibleTaskVanish(in android.app.ActivityManager.RunningTaskInfo arg0);
    void notifyCanvasContainerReleaseTasks();
    void onCanvasPositionChanged();
    void notifyDragStart();
    void notifyTaskToFullScreen(int arg0);
    void notifyTaskRectOrientationChange(in android.app.ActivityManager.RunningTaskInfo arg0, in android.graphics.Rect arg1);
    void notifyTaskEmbeddedStatus(in android.app.ActivityManager.RunningTaskInfo arg0, boolean arg1);
    void notifyWindowStateHasDrawn(in android.app.ActivityManager.RunningTaskInfo arg0);
    void notifyCanvasUpdateControlBar(in android.app.ActivityManager.RunningTaskInfo arg0, boolean arg1);
    void notifyCanvasTaskEvent(int arg0, in android.os.Bundle arg1);
}
