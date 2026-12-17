package com.android.server.oplus;

public class OplusActivityTaskManagerImpl extends android.app.IOplusActivityTaskManager.Stub {
    private java.util.List<android.app.ActivityManager.RunningTaskInfo> getRunningTasks(
            int displayId) {
        long identity = android.os.Binder.clearCallingIdentity();
        try {
            return android.app.ActivityTaskManager.getService().getTasks(
                    Integer.MAX_VALUE, false, false, displayId);
        } catch (android.os.RemoteException e) {
            return new java.util.ArrayList<>();
        } finally {
            android.os.Binder.restoreCallingIdentity(identity);
        }
    }

    private android.app.ActivityManager.RunningTaskInfo getTopTask() {
        java.util.List<android.app.ActivityManager.RunningTaskInfo> tasks =
                getRunningTasks(android.view.Display.INVALID_DISPLAY);
        for (android.app.ActivityManager.RunningTaskInfo task : tasks) {
            if (task.topActivity != null) {
                return task;
            }
        }
        return null;
    }

    @Override
    public boolean addBracketWindowConfigChangedListener(com.oplus.bracket.IOplusBracketModeChangedListener arg0) {
        return false;
    }

    @Override
    public boolean addFreeformConfigChangedListener(com.oplus.app.IOplusFreeformConfigChangedListener arg0) {
        return false;
    }

    @Override
    public void addInsensibleVirtualDisplayId(int arg0, android.os.Bundle arg1) {
    }

    @Override
    public boolean addZoomWindowConfigChangedListener(com.oplus.app.IOplusZoomWindowConfigChangedListener arg0) {
        return false;
    }

    @Override
    public android.graphics.Rect adjustEndAbsForFlexibleMinimize() {
        return new android.graphics.Rect();
    }

    @Override
    public android.graphics.Rect adjustEndAbsForFlexibleMinimizeIfNeed(android.window.TransitionInfo.Change arg0) {
        return new android.graphics.Rect();
    }

    @Override
    public boolean adjustFlexibleTask(android.os.Bundle arg0) {
        return false;
    }

    @Override
    public void adjustWindowFrame(android.view.WindowManager.LayoutParams arg0, int arg1, android.graphics.Rect arg2, android.graphics.Rect arg3) {
    }

    @Override
    public void adjustWindowFrameForZoom(android.view.WindowManager.LayoutParams arg0, int arg1, android.graphics.Rect arg2, android.graphics.Rect arg3) {
    }

    @Override
    public void bindQuickReplyService(com.oplus.quickreply.IQuickReplyCallback arg0) {
    }

    @Override
    public java.util.List calculateCanvasLayoutRect(java.util.List arg0, int arg1, int arg2, boolean arg3) {
        return new java.util.ArrayList<>();
    }

    @Override
    public android.os.Bundle calculateFlexibleWindowBoundList(java.util.List arg0, int arg1, android.os.Bundle arg2) {
        return new android.os.Bundle();
    }

    @Override
    public android.os.Bundle calculateFlexibleWindowBounds(android.content.Intent arg0, int arg1, int arg2) {
        return new android.os.Bundle();
    }

    @Override
    public java.util.List calculateReplaceCanvasLayoutRect(java.util.List arg0, int arg1, int arg2, int arg3, boolean arg4) {
        return new java.util.ArrayList<>();
    }

    @Override
    public android.os.Bundle callMethod(java.lang.String arg0, java.lang.String arg1, int arg2, boolean arg3, java.lang.String arg4, android.os.Bundle arg5) {
        return new android.os.Bundle();
    }

    @Override
    public void clearEmbeddedContainerTask(int[] arg0, int arg1) {
    }

    @Override
    public void clientTransactionComplete(android.os.IBinder arg0, int arg1) {
    }

    @Override
    public void closeSplitTask(int arg0, android.os.Bundle arg1) {
    }

    @Override
    public int createMirageDisplay(android.view.Surface arg0) {
        return 0;
    }

    @Override
    public com.oplus.miragewindow.IOplusMirageWindowSession createMirageWindowSession(com.oplus.miragewindow.IOplusMirageSessionCallback arg0) {
        return null;
    }

    @Override
    public int createVirtualDisplayDevice(android.os.Bundle arg0) {
        return 0;
    }

    @Override
    public boolean dismissSplitScreenMode(int arg0) {
        return false;
    }

    @Override
    public int exitCompactWindow() {
        return 0;
    }

    @Override
    public void exitFlexibleEmbeddedTask(int arg0) {
    }

    @Override
    public void exitSplitTask(int arg0, android.os.Bundle arg1) {
    }

    @Override
    public void expandToFullScreen() {
    }

    @Override
    public void feedbackUserSelection(int arg0, int arg1, android.os.Bundle arg2) {
    }

    @Override
    public void findTargetTaskByIntent(android.content.Intent arg0, int arg1, android.os.Bundle arg2, android.view.ITargetTaskCallBack arg3) {
    }

    @Override
    public android.os.Bundle getActivityConfigs(android.os.IBinder arg0, java.lang.String arg1) {
        return new android.os.Bundle();
    }

    @Override
    public java.util.List getAllTopAppInfos() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.lang.String getAppThemeVersion(java.lang.String arg0, boolean arg1) {
        return null;
    }

    @Override
    public int getConfineMode() {
        return 0;
    }

    @Override
    public android.graphics.Bitmap getCurrentBlurWallpaper() {
        return null;
    }

    @Override
    public int getCurrentZoomToSplitState(int arg0) {
        return 0;
    }

    @Override
    public com.oplus.zoomwindow.OplusZoomWindowInfo getCurrentZoomWindowState() {
        return null;
    }

    @Override
    public java.util.List getEmbeddedChildren(int arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public android.window.TaskSnapshot getEmbeddedChildrenSnapshot(int arg0, boolean arg1, boolean arg2) {
        return null;
    }

    @Override
    public android.window.TaskSnapshot getEmbeddedTaskSnapshot(android.content.Intent arg0, android.window.WindowContainerToken arg1, boolean arg2, boolean arg3, android.graphics.Rect arg4) {
        return null;
    }

    @Override
    public java.util.List getEnterPuttAppInfos() {
        return new java.util.ArrayList<>();
    }

    @Override
    public int getFlexibleMinimizedTaskId() {
        return 0;
    }

    @Override
    public java.util.List getFlexibleWindowConfigList(int arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public android.graphics.Rect getFocusBounds(boolean arg0) {
        return new android.graphics.Rect();
    }

    @Override
    public android.content.ComponentName getFocusComponent(boolean arg0) {
        return getTopActivityComponentName();
    }

    @Override
    public int getFocusMode() {
        return 0;
    }

    @Override
    public java.util.List getFreeformConfigList(int arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public int getGetDisplayIdForPackageName(java.lang.String arg0) {
        return 0;
    }

    @Override
    public com.oplus.globaldrag.OplusGlobalDragAndDropRUSConfig getGlobalDragAndDropConfig() {
        return null;
    }

    @Override
    public java.util.List getLastEvent() {
        return new java.util.ArrayList<>();
    }

    @Override
    public android.os.Bundle getLeftRightBoundsForIme() {
        return new android.os.Bundle();
    }

    @Override
    public android.graphics.Rect getMinimizedBounds(int arg0) {
        return new android.graphics.Rect();
    }

    @Override
    public int getMirageDisplayCastMode(int arg0) {
        return 0;
    }

    @Override
    public com.oplus.miragewindow.OplusMirageWindowInfo getMirageWindowInfo() {
        return null;
    }

    @Override
    public com.oplus.multisearch.IOplusMultiSearchManagerSession getMultiSearchSession() {
        return null;
    }

    @Override
    public java.util.Map getPWAppInfo() {
        return new java.util.HashMap<>();
    }

    @Override
    public java.util.Map getPackagesState() {
        return new java.util.HashMap<>();
    }

    @Override
    public java.util.List getPauseInRecentsAnimPkgList() {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.Map getPocketStudioTaskRegion(int arg0) {
        return new java.util.HashMap<>();
    }

    @Override
    public android.graphics.Point getRealSize() {
        return new android.graphics.Point();
    }

    @Override
    public java.util.List getRecentEmbeddedTasksForContainer(int arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public int getRenderThreadTid(int arg0) {
        return 0;
    }

    @Override
    public boolean getSecurityFlagCurrentPage() {
        return false;
    }

    @Override
    public com.oplus.splitscreen.IOplusSplitScreenSession getSplitScreenSession() {
        return null;
    }

    @Override
    public int getSplitScreenState(android.content.Intent arg0) {
        return 0;
    }

    @Override
    public android.os.Bundle getSplitScreenStatus(java.lang.String arg0) {
        return new android.os.Bundle();
    }

    @Override
    public android.os.Bundle getSystemCapabilities(int arg0) {
        return new android.os.Bundle();
    }

    @Override
    public java.lang.String getTaskDescriptionLabel(int arg0) {
        return null;
    }

    @Override
    public android.os.Bundle getTaskInfo(android.content.ComponentName arg0) {
        return new android.os.Bundle();
    }

    @Override
    public android.content.ComponentName getTopActivityComponentName() {
        android.app.ActivityManager.RunningTaskInfo task = getTopTask();
        if (task != null) {
            return task.topActivity;
        }
        return new android.content.ComponentName("android", "android.app.Activity");
    }

    @Override
    public android.content.pm.ApplicationInfo getTopApplicationInfo() {
        android.app.ActivityManager.RunningTaskInfo task = getTopTask();
        if (task == null || task.topActivity == null) {
            return new android.content.pm.ApplicationInfo();
        }
        long identity = android.os.Binder.clearCallingIdentity();
        try {
            android.content.pm.ApplicationInfo info =
                    android.app.AppGlobals.getPackageManager().getApplicationInfo(
                            task.topActivity.getPackageName(), 0, task.userId);
            return info != null ? info : new android.content.pm.ApplicationInfo();
        } catch (android.os.RemoteException e) {
            return new android.content.pm.ApplicationInfo();
        } finally {
            android.os.Binder.restoreCallingIdentity(identity);
        }
    }

    @Override
    public java.lang.String getUriForFlexibleWindow(java.lang.String arg0) {
        return null;
    }

    @Override
    public java.util.List getVisibleTasks(int arg0) {
        return getRunningTasks(arg0);
    }

    @Override
    public java.util.List getZoomAppConfigList(int arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public android.graphics.Rect getZoomBounds(boolean arg0, int arg1) {
        return new android.graphics.Rect();
    }

    @Override
    public android.graphics.Rect getZoomBoundsByTaskId(int arg0, int arg1) {
        return new android.graphics.Rect();
    }

    @Override
    public com.oplus.zoomwindow.IOplusZoomTaskController getZoomTaskController() {
        return null;
    }

    @Override
    public com.oplus.zoomwindow.OplusZoomWindowRUSConfig getZoomWindowConfig() {
        return null;
    }

    @Override
    public boolean handleShowCompatibilityToast(java.lang.String arg0, int arg1, java.lang.String arg2, android.os.Bundle arg3, int arg4) {
        return false;
    }

    @Override
    public boolean hasColorSplitFeature() {
        return false;
    }

    @Override
    public boolean hasLargeScreenFeature() {
        return false;
    }

    @Override
    public void hideZoomWindow(int arg0) {
    }

    @Override
    public boolean injectText(java.lang.CharSequence arg0, boolean arg1) {
        return false;
    }

    @Override
    public void invalidateSnapshotForSurfacePreview(java.lang.String arg0, java.lang.String arg1, int arg2) {
    }

    @Override
    public android.os.Bundle invokeSync(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, android.os.Bundle arg3) {
        return new android.os.Bundle();
    }

    @Override
    public boolean isAppSupportPocketStudio(android.content.Intent arg0, int arg1) {
        return false;
    }

    @Override
    public boolean isClickAtPocketStudioArea(int arg0, int arg1, int arg2) {
        return false;
    }

    @Override
    public boolean isConnectedDisplaySupported() {
        return false;
    }

    @Override
    public boolean isCurrentAppSupportCompactMode() {
        return false;
    }

    @Override
    public boolean isFlexibleTaskEnabled(int arg0) {
        return false;
    }

    @Override
    public boolean isFolderInnerScreen() {
        return false;
    }

    @Override
    public boolean isFreeformEnabled() {
        return false;
    }

    @Override
    public boolean isInAppInnerSplitScreen(int arg0) {
        return false;
    }

    @Override
    public boolean isInPocketStudio(int arg0) {
        return false;
    }

    @Override
    public boolean isInPocketStudioForStandard(int arg0) {
        return false;
    }

    @Override
    public boolean isInSplitScreenMode() {
        return false;
    }

    @Override
    public boolean isLockDeviceMode() {
        return false;
    }

    @Override
    public boolean isMinimizedPocketStudio(int arg0) {
        return false;
    }

    @Override
    public boolean isMirageWindowShow() {
        return false;
    }

    @Override
    public boolean isNeedDisableWindowLayoutInfo(android.content.ComponentName arg0) {
        return false;
    }

    @Override
    public boolean isPanoramaWorkBranchEnabled() {
        return false;
    }

    @Override
    public boolean isPowerKeyPressed() {
        return false;
    }

    @Override
    public boolean isSupportEdgeTouchPrevent() {
        return false;
    }

    @Override
    public boolean isSupportMirageWindowMode() {
        return false;
    }

    @Override
    public boolean isSupportMultiInstance(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean isSupportPuttMode(int arg0, java.lang.String arg1, int arg2, java.lang.String arg3, android.os.Bundle arg4) {
        return false;
    }

    @Override
    public boolean isSupportZoomMode(java.lang.String arg0, int arg1, java.lang.String arg2, android.os.Bundle arg3) {
        return false;
    }

    @Override
    public boolean isSupportZoomWindowMode() {
        return false;
    }

    @Override
    public boolean isTaskExist(int arg0, int arg1, int arg2, android.content.Intent arg3, android.os.Bundle arg4) {
        return false;
    }

    @Override
    public boolean isTouchNodeSupport(int arg0, int arg1) {
        return false;
    }

    @Override
    public boolean isZoomSimpleModeEnable() {
        return false;
    }

    @Override
    public boolean isZoomSupportMultiWindow(java.lang.String arg0, android.content.ComponentName arg1) {
        return false;
    }

    @Override
    public boolean lockRotationInGame(int arg0, java.lang.String[] arg1) {
        return false;
    }

    @Override
    public void moveActivityTaskToBack(int arg0, boolean arg1) {
    }

    @Override
    public int moveCompactWindowToLeft() {
        return 0;
    }

    @Override
    public int moveCompactWindowToRight() {
        return 0;
    }

    @Override
    public void moveTaskToDisplay(int arg0, int arg1, boolean arg2) {
    }

    @Override
    public void notifyEmbeddedTasksChangeFocus(boolean arg0, int arg1) {
    }

    @Override
    public void notifyFlexibleBlurAttachEvent(android.content.Intent arg0, int arg1, int arg2, java.lang.String arg3, android.view.SurfaceControl arg4) {
    }

    @Override
    public void notifyFlexibleSplitScreenStateChanged(java.lang.String arg0, android.os.Bundle arg1, int arg2) {
    }

    @Override
    public void notifyFlexibleTaskEvent(int arg0, int arg1, android.os.Bundle arg2) {
    }

    @Override
    public boolean notifyFullscreenTaskIndicatorStatus(int arg0, android.os.Bundle arg1) {
        return false;
    }

    @Override
    public boolean notifyMinimizedReady(int arg0, android.os.Bundle arg1, com.oplus.flexiblewindow.IMinimizedCallback arg2) {
        return false;
    }

    @Override
    public void notifySplitScreenStateChanged(java.lang.String arg0, android.os.Bundle arg1, boolean arg2) {
    }

    @Override
    public boolean notifyTouchNodeChange(int arg0, long arg1, int arg2, int arg3, int arg4, java.lang.String arg5) {
        return false;
    }

    @Override
    public void notifyUiSwitched(java.lang.String arg0, int arg1) {
    }

    @Override
    public boolean notifyWmsLauncherStatus(int arg0, android.os.Bundle arg1) {
        return false;
    }

    @Override
    public void notifyZoomStateChange(java.lang.String arg0, int arg1) {
    }

    @Override
    public void onControlViewChanged(com.oplus.zoomwindow.OplusZoomControlViewInfo arg0) {
    }

    @Override
    public void onFloatHandleViewChanged(com.oplus.zoomwindow.OplusZoomFloatHandleViewInfo arg0) {
    }

    @Override
    public void onInputEvent(com.oplus.zoomwindow.OplusZoomInputEventInfo arg0) {
    }

    @Override
    public boolean onProtocolUpdated(java.lang.String arg0) {
        return false;
    }

    @Override
    public void pauseInRecentsAnim(int arg0) {
    }

    @Override
    public void preStartActivity(android.content.Intent arg0, android.os.Bundle arg1, android.view.SurfaceControl arg2, android.os.IBinder arg3) {
    }

    @Override
    public java.lang.String readNodeFile(int arg0) {
        return null;
    }

    @Override
    public java.lang.String readNodeFileByDevice(int arg0, int arg1) {
        return null;
    }

    @Override
    public boolean rebindDisplayIfNeeded(int arg0, int arg1) {
        return false;
    }

    @Override
    public boolean registerAppSwitchObserver(java.lang.String arg0, com.oplus.app.IOplusAppSwitchObserver arg1, com.oplus.app.OplusAppSwitchConfig arg2) {
        return false;
    }

    @Override
    public boolean registerCompactWindowObserver(com.oplus.compactwindow.IOplusCompactWindowObserver arg0) {
        return false;
    }

    @Override
    public boolean registerConfineModeObserver(com.oplus.confinemode.IOplusConfineModeObserver arg0) {
        return false;
    }

    @Override
    public void registerDragAndDropListener(java.lang.String arg0, com.oplus.globaldrag.IDragAndDropListener arg1) {
    }

    @Override
    public void registerEmbeddedWindowContainerCallback(com.oplus.flexiblewindow.IEmbeddedWindowContainerCallback arg0, int arg1) {
    }

    @Override
    public boolean registerEventCallback(com.oplus.os.IOplusTouchNodeCallback arg0) {
        return false;
    }

    @Override
    public boolean registerExtraBundleForNextActivityStart(java.lang.String arg0, java.lang.String arg1, android.os.Bundle arg2, long arg3) {
        return false;
    }

    @Override
    public void registerFlexibleTaskListener(com.oplus.flexiblewindow.IFlexibleTaskListener arg0) {
    }

    @Override
    public boolean registerFlexibleWindowObserver(com.oplus.flexiblewindow.IFlexibleWindowObserver arg0, int arg1) {
        return false;
    }

    @Override
    public boolean registerKeyEventInterceptor(java.lang.String arg0, android.os.IOplusKeyEventObserver arg1, java.util.Map arg2) {
        return false;
    }

    @Override
    public boolean registerKeyEventObserver(java.lang.String arg0, android.os.IOplusKeyEventObserver arg1, int arg2) {
        return false;
    }

    @Override
    public boolean registerLockScreenCallback(com.oplus.lockscreen.IOplusLockScreenCallback arg0) {
        return false;
    }

    @Override
    public boolean registerMatrixEventListener(com.oplus.app.IOplusMatrixEventListener arg0, android.os.Bundle arg1) {
        return false;
    }

    @Override
    public boolean registerMirageDisplayObserver(com.oplus.miragewindow.IOplusMirageDisplayObserver arg0) {
        return false;
    }

    @Override
    public boolean registerMirageWindowObserver(com.oplus.miragewindow.IOplusMirageWindowObserver arg0) {
        return false;
    }

    @Override
    public boolean registerOplusTaskStackListener(com.oplus.app.IOplusTaskStackListener arg0, int[] arg1, int arg2) {
        return false;
    }

    @Override
    public boolean registerPuttEventObserver(com.oplus.putt.IPuttEventObserver arg0) {
        return false;
    }

    @Override
    public boolean registerPuttObserver(com.oplus.putt.IPuttObserver arg0) {
        return false;
    }

    @Override
    public boolean registerRegionScreenshot(java.lang.String arg0, android.os.ILongPressScreenshotCallback arg1) {
        return false;
    }

    @Override
    public boolean registerSecurityPageCallback(com.oplus.app.ISecurityPageController arg0) {
        return false;
    }

    @Override
    public boolean registerSplitScreenObserver(int arg0, com.oplus.app.IOplusSplitScreenObserver arg1) {
        return false;
    }

    @Override
    public void registerStartingWindowObserver(com.oplus.app.IOplusStartingWindowObserver arg0) {
    }

    @Override
    public boolean registerSysStateChangeObserver(java.lang.String arg0, com.oplus.datasync.ISysStateChangeCallback arg1) {
        return false;
    }

    @Override
    public boolean registerTaskInfoChangeListener(com.oplus.app.IOplusTaskInfoChangeListener arg0, int arg1, int arg2) {
        return false;
    }

    @Override
    public boolean registerWindowChangeListener(java.lang.String arg0, java.lang.String arg1, com.oplus.app.OplusWindowChangeRegisterParam arg2, com.oplus.app.IOplusWindowChangeObserver arg3) {
        return false;
    }

    @Override
    public boolean registerZoomAppObserver(com.oplus.zoomwindow.IOplusZoomAppObserver arg0) {
        return false;
    }

    @Override
    public boolean registerZoomStateListener(com.oplus.zoomwindow.IOplusZoomStateListener arg0) {
        return false;
    }

    @Override
    public boolean registerZoomWindowObserver(com.oplus.zoomwindow.IOplusZoomWindowObserver arg0) {
        return false;
    }

    @Override
    public boolean releaseScreenshotRegion() {
        return false;
    }

    @Override
    public void releaseVirtualDisplayDevice(int arg0) {
    }

    @Override
    public boolean removeBracketWindowConfigChangedListener(com.oplus.bracket.IOplusBracketModeChangedListener arg0) {
        return false;
    }

    @Override
    public void removeEmbeddedContainerTask(int arg0, int arg1) {
    }

    @Override
    public boolean removeFreeformConfigChangedListener(com.oplus.app.IOplusFreeformConfigChangedListener arg0) {
        return false;
    }

    @Override
    public boolean removePuttTask(int arg0, java.lang.String arg1, int arg2) {
        return false;
    }

    @Override
    public boolean removeZoomWindowConfigChangedListener(com.oplus.app.IOplusZoomWindowConfigChangedListener arg0) {
        return false;
    }

    @Override
    public void replaceLockTaskPackages(java.lang.String[] arg0) {
    }

    @Override
    public void replaceSplitTask(int arg0, android.content.Intent arg1, int arg2, android.os.Bundle arg3) {
    }

    @Override
    public void reportStaticStartPocketStudio(java.lang.String arg0, java.util.List arg1) {
    }

    @Override
    public void reportViewExtractResult(android.os.Bundle arg0) {
    }

    @Override
    public boolean requestSplitWindowOperation(int arg0, int arg1, android.os.Bundle arg2) {
        return false;
    }

    @Override
    public void requestViewExtractData(android.app.IAssistDataReceiver arg0, android.os.Bundle arg1, android.os.IBinder arg2, int arg3) {
    }

    @Override
    public boolean resetDefaultEdgeTouchPreventParam(java.lang.String arg0) {
        return false;
    }

    @Override
    public void resetFlexibleTask(int arg0, boolean arg1, boolean arg2, boolean arg3) {
    }

    @Override
    public void resetInsensibleVirtualDisplayFrameRate(int arg0) {
    }

    @Override
    public void resetNoReparentTask(int arg0) {
    }

    @Override
    public boolean sendMessage(android.app.PendingIntent arg0, java.lang.String arg1) {
        return false;
    }

    @Override
    public void sendMirageEvents(int arg0, android.os.Bundle arg1) {
    }

    @Override
    public void setBackInvokePolicyForPredictive(android.os.IBinder arg0, android.os.Bundle arg1) {
    }

    @Override
    public void setCarrierActivityName(java.lang.String arg0) {
    }

    @Override
    public void setConfineMode(int arg0, boolean arg1, android.os.IBinder arg2) {
    }

    @Override
    public void setDefaultEdgeTouchPreventParam(java.lang.String arg0, java.util.List arg1) {
    }

    @Override
    public void setEdgeTouchCallRules(java.lang.String arg0, java.util.Map arg1) {
    }

    @Override
    public void setEmbeddedContainerTask(int arg0, int arg1) {
    }

    @Override
    public void setFlexibleFrame(int arg0, android.os.Bundle arg1) {
    }

    @Override
    public int setFlexibleTaskDimmer(int arg0, android.os.Bundle arg1) {
        return 0;
    }

    @Override
    public void setFlexibleTaskEmbedding(int arg0, boolean arg1) {
    }

    @Override
    public boolean setFlexibleTaskEnabled(int arg0, boolean arg1) {
        return false;
    }

    @Override
    public void setFocusAppForEmbeddedTask(int arg0) {
    }

    @Override
    public void setGimbalLaunchPkg(java.lang.String arg0) {
    }

    @Override
    public void setGlobalDragAndDropConfig(com.oplus.globaldrag.OplusGlobalDragAndDropRUSConfig arg0) {
    }

    @Override
    public void setInputConsumerEnabled(boolean arg0) {
    }

    @Override
    public void setInsensibleVirtualDisplayFrameRate(int arg0, int arg1) {
    }

    @Override
    public void setIsInFocusAnimating(boolean arg0) {
    }

    @Override
    public void setMinimizedPocketStudio(boolean arg0, int arg1) {
    }

    @Override
    public void setMirageDisplaySurfaceById(int arg0, android.view.Surface arg1) {
    }

    @Override
    public void setMirageDisplaySurfaceByMode(int arg0, android.view.Surface arg1) {
    }

    @Override
    public void setMirageDisplayUserRotation(int arg0, int arg1, android.os.Bundle arg2) {
    }

    @Override
    public void setMirageWindowSilent(java.lang.String arg0) {
    }

    @Override
    public void setPackagesState(java.util.Map arg0) {
    }

    @Override
    public void setPermitList(int arg0, int arg1, java.util.List arg2, boolean arg3) {
    }

    @Override
    public void setPreBindContainerTask(android.os.IBinder arg0, boolean arg1, int arg2) {
    }

    @Override
    public void setRegionScreenshot(boolean arg0) {
    }

    @Override
    public void setSecureController(android.app.IActivityController arg0) {
    }

    @Override
    public boolean setSplitScreenObserver(com.oplus.app.IOplusSplitScreenObserver arg0) {
        return false;
    }

    @Override
    public void setTaskInsensibleParams(android.content.Intent arg0, int arg1, int arg2, android.os.Bundle arg3) {
    }

    @Override
    public int setTaskWindowingModeSplitScreen(int arg0) {
        return 0;
    }

    @Override
    public boolean setUserAction(int arg0, boolean arg1) {
        return false;
    }

    @Override
    public void setZoomWindowConfig(com.oplus.zoomwindow.OplusZoomWindowRUSConfig arg0) {
    }

    @Override
    public boolean shouldInterceptBackKeyForMultiSearch(android.os.IBinder arg0, boolean arg1) {
        return false;
    }

    @Override
    public boolean shouldSkipStartPocketStudio(java.util.List arg0, int[] arg1, int[] arg2, android.os.Bundle arg3, android.os.Bundle arg4) {
        return false;
    }

    @Override
    public boolean splitScreenForApplication(android.app.PendingIntent arg0, int arg1) {
        return false;
    }

    @Override
    public int splitScreenForEdgePanel(android.content.Intent arg0, int arg1) {
        return 0;
    }

    @Override
    public boolean splitScreenForEdgePanelExt(android.content.Intent arg0, boolean arg1, int arg2) {
        return false;
    }

    @Override
    public boolean splitScreenForRecentTasks(int arg0) {
        return false;
    }

    @Override
    public boolean splitScreenForTopApp(int arg0) {
        return false;
    }

    @Override
    public int startActivityFromRecentsForFlexible(int arg0, android.os.Bundle arg1) {
        return 0;
    }

    @Override
    public void startActivityInTask(android.content.Intent arg0, int arg1) {
    }

    @Override
    public int startAnyActivity(android.content.Intent arg0, android.os.Bundle arg1) {
        return 0;
    }

    @Override
    public int startCompactWindow() {
        return 0;
    }

    @Override
    public void startDragFullscreenAnimation(android.os.Bundle arg0, com.oplus.flexiblewindow.IFullscreenDragAnimationFinishedCallback arg1) {
    }

    @Override
    public boolean startFlexibleWindowForRecentTasks(int arg0, android.graphics.Rect arg1) {
        return false;
    }

    @Override
    public void startLockDeviceMode(java.lang.String arg0, java.lang.String[] arg1) {
    }

    @Override
    public void startLockDeviceModeWithFlag(java.lang.String arg0, java.lang.String[] arg1, int arg2) {
    }

    @Override
    public void startMiniZoomFromZoom(int arg0) {
    }

    @Override
    public int startMirageWindowMode(android.content.Intent arg0, android.os.Bundle arg1) {
        return 0;
    }

    @Override
    public void startMirageWindowModeWithName(android.content.ComponentName arg0, int arg1, int arg2, android.os.Bundle arg3) {
    }

    @Override
    public boolean startPutt(com.oplus.putt.PuttParams arg0) {
        return false;
    }

    @Override
    public void startTaskToSplit(android.content.Intent arg0, int arg1, android.os.Bundle arg2) {
    }

    @Override
    public int startZoomWindow(android.content.Intent arg0, android.os.Bundle arg1, int arg2, java.lang.String arg3) {
        return 0;
    }

    @Override
    public int startZoomWindowByPendingIntent(android.app.PendingIntent arg0, android.os.Bundle arg1, int arg2, java.lang.String arg3) {
        return 0;
    }

    @Override
    public void stopLockDeviceMode() {
    }

    @Override
    public void stopMirageWindowMode(android.os.Bundle arg0) {
    }

    @Override
    public void stopMirageWindowModeOld() {
    }

    @Override
    public boolean stopPutt(java.lang.String arg0, int arg1, android.os.Bundle arg2) {
        return false;
    }

    @Override
    public android.view.SurfaceControl takeScreenshot(android.window.WindowContainerToken arg0, android.view.SurfaceControl arg1) {
        return null;
    }

    @Override
    public boolean toggleFlexibleWindow(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean toggleFlexibleWindowByApp(android.os.IBinder arg0, int arg1, boolean arg2, boolean arg3) {
        return false;
    }

    @Override
    public boolean toggleMultiFlexibleWindowFromCanvas(int[] arg0, java.util.List arg1, float[] arg2, android.os.Bundle arg3) {
        return false;
    }

    @Override
    public boolean unRegisterRegionScreenshot(java.lang.String arg0, boolean arg1) {
        return false;
    }

    @Override
    public void unbindQuickReplyService() {
    }

    @Override
    public boolean unregisterAppSwitchObserver(java.lang.String arg0, com.oplus.app.OplusAppSwitchConfig arg1) {
        return false;
    }

    @Override
    public boolean unregisterCompactWindowObserver(com.oplus.compactwindow.IOplusCompactWindowObserver arg0) {
        return false;
    }

    @Override
    public boolean unregisterConfineModeObserver(com.oplus.confinemode.IOplusConfineModeObserver arg0) {
        return false;
    }

    @Override
    public void unregisterDragAndDropListener(java.lang.String arg0, com.oplus.globaldrag.IDragAndDropListener arg1) {
    }

    @Override
    public void unregisterEmbeddedWindowContainerCallback(com.oplus.flexiblewindow.IEmbeddedWindowContainerCallback arg0, int arg1) {
    }

    @Override
    public boolean unregisterEventCallback(com.oplus.os.IOplusTouchNodeCallback arg0) {
        return false;
    }

    @Override
    public void unregisterFlexibleTaskListener(com.oplus.flexiblewindow.IFlexibleTaskListener arg0) {
    }

    @Override
    public boolean unregisterFlexibleWindowObserver(com.oplus.flexiblewindow.IFlexibleWindowObserver arg0) {
        return false;
    }

    @Override
    public boolean unregisterKeyEventInterceptor(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean unregisterKeyEventObserver(java.lang.String arg0) {
        return false;
    }

    @Override
    public boolean unregisterLockScreenCallback(com.oplus.lockscreen.IOplusLockScreenCallback arg0) {
        return false;
    }

    @Override
    public boolean unregisterMatrixEventListener(com.oplus.app.IOplusMatrixEventListener arg0) {
        return false;
    }

    @Override
    public boolean unregisterMirageDisplayObserver(com.oplus.miragewindow.IOplusMirageDisplayObserver arg0) {
        return false;
    }

    @Override
    public boolean unregisterMirageWindowObserver(com.oplus.miragewindow.IOplusMirageWindowObserver arg0) {
        return false;
    }

    @Override
    public boolean unregisterOplusTaskStackListener(com.oplus.app.IOplusTaskStackListener arg0) {
        return false;
    }

    @Override
    public boolean unregisterPuttEventObserver(com.oplus.putt.IPuttEventObserver arg0) {
        return false;
    }

    @Override
    public boolean unregisterPuttObserver(com.oplus.putt.IPuttObserver arg0) {
        return false;
    }

    @Override
    public boolean unregisterSecurityPageCallback(com.oplus.app.ISecurityPageController arg0) {
        return false;
    }

    @Override
    public boolean unregisterSplitScreenObserver(int arg0, com.oplus.app.IOplusSplitScreenObserver arg1) {
        return false;
    }

    @Override
    public void unregisterStartingWindowObserver(com.oplus.app.IOplusStartingWindowObserver arg0) {
    }

    @Override
    public boolean unregisterSysStateChangeObserver(java.lang.String arg0, com.oplus.datasync.ISysStateChangeCallback arg1) {
        return false;
    }

    @Override
    public boolean unregisterTaskInfoChangeListener(com.oplus.app.IOplusTaskInfoChangeListener arg0) {
        return false;
    }

    @Override
    public boolean unregisterWindowChangeListener(java.lang.String arg0, java.lang.String arg1) {
        return false;
    }

    @Override
    public boolean unregisterZoomAppObserver(com.oplus.zoomwindow.IOplusZoomAppObserver arg0) {
        return false;
    }

    @Override
    public boolean unregisterZoomStateListener(com.oplus.zoomwindow.IOplusZoomStateListener arg0) {
        return false;
    }

    @Override
    public boolean unregisterZoomWindowObserver(com.oplus.zoomwindow.IOplusZoomWindowObserver arg0) {
        return false;
    }

    @Override
    public boolean updateAppData(java.lang.String arg0, android.os.Bundle arg1) {
        return false;
    }

    @Override
    public boolean updateCarModeMultiLaunchWhiteList(java.lang.String arg0) {
        return false;
    }

    @Override
    public void updateDeferStartingWindowApps(java.util.List arg0, boolean arg1) {
    }

    @Override
    public void updateExistingDisplayInfo(android.os.Bundle arg0) {
    }

    @Override
    public void updateInsensibleVirtualDisplayBundle(android.os.Bundle arg0) {
    }

    @Override
    public void updateLayoutTypeForSurfacePreview(java.lang.String arg0, int arg1) {
    }

    @Override
    public void updateLockTaskFeatures(int arg0, int arg1) {
    }

    @Override
    public void updateLockTaskPackages(int arg0, java.lang.String[] arg1) {
    }

    @Override
    public boolean updateMirageWindowCastFlag(int arg0, android.os.Bundle arg1) {
        return false;
    }

    @Override
    public boolean updatePrivacyProtectionList(java.util.List arg0, boolean arg1) {
        return false;
    }

    @Override
    public boolean updatePrivacyProtectionListWithBundle(java.util.List arg0, boolean arg1, boolean arg2, android.os.Bundle arg3) {
        return false;
    }

    @Override
    public void updateRecordSurfaceViewState(android.os.IBinder arg0, boolean arg1, boolean arg2) {
    }

    @Override
    public void updateTaskVisibility(android.window.WindowContainerToken arg0, int arg1, boolean arg2, boolean arg3, boolean arg4, android.os.Bundle arg5) {
    }

    @Override
    public void updateUntrustedTouchConfig(java.lang.String arg0, boolean arg1) {
    }

    @Override
    public boolean writeEdgeTouchPreventParam(java.lang.String arg0, java.lang.String arg1, java.util.List arg2) {
        return false;
    }

    @Override
    public boolean writeNodeFile(int arg0, java.lang.String arg1) {
        return false;
    }

    @Override
    public boolean writeNodeFileByDevice(int arg0, int arg1, java.lang.String arg2) {
        return false;
    }

    @Override
    public boolean writeNodeFileFromBt(int arg0, int arg1, java.lang.String arg2) {
        return false;
    }

    @Override
    public void writeNodeFileOneWay(int arg0, int arg1, java.lang.String arg2) {
    }
}
