package com.oplus.splitscreen;

/** @hide */
interface IOplusStackDividerConnection {
    oneway void startTask(int arg0, int arg1, in android.os.Bundle arg2);
    void dismissSplitScreenMode(int arg0);
    void startPairIntent(in android.content.Intent arg0, in android.content.Intent arg1, int arg2, int arg3, in android.os.Bundle arg4);
    boolean needInterceptStartForSplitScreen(String arg0, String arg1, boolean arg2);
    void moveTasksToSplitStages(int arg0, int arg1, int arg2, int arg3);
    void moveTaskToSplitStage(int arg0, boolean arg1);
    void setDividerShow(boolean arg0);
    void moveToSplitScreen(int arg0, in android.app.PendingIntent arg1, in android.content.Intent arg2, in android.os.Bundle arg3, int arg4);
    void showNotSupportSplitWarn(in CharSequence arg0, boolean arg1);
    void toggleSplitScreen(int arg0);
    void moveTaskAndIntentActivityToSplitScreen(in android.app.ActivityManager.RunningTaskInfo arg0, in android.hardware.HardwareBuffer arg1, int arg2, boolean arg3, int arg4, in android.app.PendingIntent arg5, in android.content.Intent arg6, in android.os.Bundle arg7, int arg8);
    void exitSplitScreen(int arg0, int arg1);
    void startIntent(in android.app.PendingIntent arg0, in android.content.Intent arg1, int arg2, in android.os.Bundle arg3);
    void matainSplitState(boolean arg0);
    void breakPairedTaskInRecent(int arg0, int arg1);
    void showSplitToast(int arg0, in android.os.Bundle arg1);
    void showEnterMinimizedToast();
    void enterSplitScreenNormal();
    void showSplitRecommendationIfNeed(String arg0, String arg1, in com.oplus.splitscreen.ISplitRecommendationCallback arg2, in android.os.Bundle arg3);
    void removeSplitRecommendation(IBinder arg0);
}
