package com.oplus.splitscreen;

/** @hide */
interface IOplusSplitScreenSession {
    void registerStackDivider(in com.oplus.splitscreen.IOplusStackDividerConnection arg0);
    void setSplitControlBarRegion(in android.graphics.Rect arg0, boolean arg1);
    void notifySplitRootTaskId(int arg0, int arg1, int arg2);
    void startZoomWindowFromSplit(int arg0, in android.graphics.Rect arg1, float arg2);
    void setWallpaperVisible(boolean arg0);
    void setSplitRootTaskAlwaysOnTop(boolean arg0);
    void transferTouchToStatusBar();
    boolean moveChildrenTaskToBack(int arg0);
    List getRecentUsedApp(int arg0, long arg1, boolean arg2, in List arg3);
    List getRecentUsedAppWithMultiApp(int arg0, long arg1, boolean arg2, in List arg3);
    void setSplitRequestedOrientation(int arg0);
    void maintainSplitToZoomTaskState(int arg0, boolean arg1);
    boolean requestToAppInnerSplit(int arg0);
    boolean requestSwitchToSplitScreen(IBinder arg0, in com.oplus.app.SplitScreenParams arg1);
    boolean requestSwitchToFullScreen(IBinder arg0);
    void registerActivityMultiWindowAllowanceObserver(IBinder arg0, IBinder arg1);
    void unregisterActivityMultiWindowAllowanceObserver(IBinder arg0, IBinder arg1);
    void removeSelfSplitTaskIfNeed(int arg0, int arg1);
    void setOverrideRemoteAnimations(in android.view.RemoteAnimationDefinition arg0);
    void notifyFoldUpdatingComplete();
    android.view.SurfaceControl getWallpaperDisplayAreaSurface();
    void setSplitTasksState(int arg0, int arg1, boolean arg2);
    Map getCurrentEmbeddedRects(int arg0);
    Map calculateThreeLayoutRects(int arg0, in android.content.Intent arg1, int arg2);
    Map calculateReplaceLayoutRects(int arg0, in android.content.Intent arg1, int arg2, boolean arg3);
    android.graphics.Rect getCurrentRectForTask(int arg0, int arg1);
    void startThreeSplitFromNormal(int arg0, in android.content.Intent arg1, int arg2);
    void startReplaceSplitWhenNormal(int arg0, in android.content.Intent arg1, int arg2, int arg3);
    boolean isTopActivityFinishDraw(int arg0);
    int getLastLayerForTask(int arg0);
    void hideTargetSplashScreen(int arg0);
    void updateEnterNormalType(int arg0);
    void notifyAnimationStateChange(in android.os.Bundle arg0);
}
