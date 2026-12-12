package com.android.server.oplus;

public class OplusWindowManagerImpl extends android.view.IOplusWindowManager.Stub {
    @Override
    public void addBracketMirrorRootLeash(android.os.IBinder arg0, android.view.SurfaceControl arg1, android.view.SurfaceControl arg2) {
    }

    @Override
    public void addExcludeLayers(android.view.IWindow arg0, android.view.SurfaceControl arg1) {
    }

    @Override
    public int captureDisplay(com.oplus.screenshot.OplusScreenCapture.DisplayCaptureArgs arg0, android.window.ScreenCaptureInternal.ScreenCaptureListener arg1) {
        return 0;
    }

    @Override
    public int captureLayers(com.oplus.screenshot.OplusScreenCapture.LayerCaptureArgs arg0, android.window.ScreenCaptureInternal.ScreenCaptureListener arg1) {
        return 0;
    }

    @Override
    public void clearOplusLaunchViewInfoForWindow(android.view.IWindow arg0) {
    }

    @Override
    public android.view.InputChannel createChildConsumer(android.os.IBinder arg0, int arg1, android.graphics.Rect arg2) {
        return null;
    }

    @Override
    public void directFindCmd(com.oplus.direct.OplusDirectFindCmd arg0) {
    }

    @Override
    public void doExitKeyguardForNearbyUnlock(long arg0, byte[] arg1) {
    }

    @Override
    public java.util.List getAllVisibleWindowInfo() {
        return new java.util.ArrayList<>();
    }

    @Override
    public android.os.IBinder getApkUnlockWindow() {
        return null;
    }

    @Override
    public java.lang.String getCurrentFocus() {
        return null;
    }

    @Override
    public android.graphics.Region getCurrentImeTouchRegion() {
        return null;
    }

    @Override
    public int getDisplayIdForPackageName(java.lang.String arg0) {
        return 0;
    }

    @Override
    public android.graphics.Rect getFloatWindowRect(int arg0) {
        return new android.graphics.Rect();
    }

    @Override
    public int getFocusedWindowBackGestureRestriction() {
        return 0;
    }

    @Override
    public void getFocusedWindowFrame(android.graphics.Rect arg0) {
    }

    @Override
    public int getFocusedWindowIgnoreHomeMenuKey() {
        return 0;
    }

    @Override
    public void getFreeformStackBounds(android.graphics.Rect arg0) {
    }

    @Override
    public int getImeBgOplusFromAdaptation(java.lang.String arg0) {
        return 0;
    }

    @Override
    public int getLongshotSurfaceLayer() {
        return 0;
    }

    @Override
    public int getLongshotSurfaceLayerByType(int arg0) {
        return 0;
    }

    @Override
    public android.os.IBinder getLongshotWindowByType(int arg0) {
        return null;
    }

    @Override
    public android.view.SurfaceControl getLongshotWindowByTypeForR(int arg0) {
        return null;
    }

    @Override
    public int getNavBarOplusFromAdaptation(java.lang.String arg0, java.lang.String arg1) {
        return 0;
    }

    @Override
    public android.view.DisplayCutout.ParcelableWrapper getRawDisplayCutout() {
        return null;
    }

    @Override
    public com.oplus.app.OplusScreenShotResult getScreenshot(com.oplus.app.OplusScreenShotOptions arg0) {
        return null;
    }

    @Override
    public java.util.List getSplitAreaRegion() {
        return new java.util.ArrayList<>();
    }

    @Override
    public com.oplus.app.OplusAppearanceRegion[] getStatusBarAppearanceRegions(int arg0) {
        return new com.oplus.app.OplusAppearanceRegion[0];
    }

    @Override
    public int getStatusBarOplusFromAdaptation(java.lang.String arg0, java.lang.String arg1) {
        return 0;
    }

    @Override
    public android.view.SurfaceControl getSurfaceControlByToken(android.os.IBinder arg0, android.view.SurfaceControl arg1) {
        return null;
    }

    @Override
    public int getTypedWindowLayer(int arg0) {
        return 0;
    }

    @Override
    public java.util.List getVisibleWindowInfo(int arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public java.util.List getWallpaperWindowInfo() {
        return new java.util.ArrayList<>();
    }

    @Override
    public void getWindowVisibleDisplayFrame(android.view.IWindowSession arg0, android.view.IWindow arg1, android.graphics.Rect arg2) {
    }

    @Override
    public boolean isActivityNeedPalette(java.lang.String arg0, java.lang.String arg1) {
        return false;
    }

    @Override
    public boolean isAllowBackGestureIgnoringBarVisibility() {
        return false;
    }

    @Override
    public boolean isEdgePanelExpand() {
        return false;
    }

    @Override
    public boolean isFloatAssistExpand() {
        return false;
    }

    @Override
    public boolean isFullScreen() {
        return false;
    }

    @Override
    public boolean isInFreeformMode() {
        return false;
    }

    @Override
    public boolean isInputShow() {
        return false;
    }

    @Override
    public boolean isKeyguardShowingAndNotOccluded() {
        return false;
    }

    @Override
    public boolean isLockOnShow() {
        return false;
    }

    @Override
    public boolean isLockWndShow() {
        return false;
    }

    @Override
    public boolean isNavigationBarVisible() {
        return false;
    }

    @Override
    public boolean isRotatingLw() {
        return false;
    }

    @Override
    public boolean isRotationLocked(int arg0) {
        return false;
    }

    @Override
    public boolean isSIMUnlockRunning() {
        return false;
    }

    @Override
    public boolean isShortcutsPanelShow() {
        return false;
    }

    @Override
    public boolean isStatusBarVisible() {
        return false;
    }

    @Override
    public boolean isVolumeShow() {
        return false;
    }

    @Override
    public boolean isWindowShownForUid(int arg0) {
        return false;
    }

    @Override
    public void keyguardSetApkLockScreenShowing(boolean arg0) {
    }

    @Override
    public void keyguardShowSecureApkLock(boolean arg0) {
    }

    @Override
    public boolean lockRotationForRequested(boolean arg0, java.lang.String arg1, int arg2) {
        return false;
    }

    @Override
    public void longshotInjectInput(android.view.InputEvent arg0, int arg1) {
    }

    @Override
    public void longshotInjectInputBegin() {
    }

    @Override
    public void longshotInjectInputEnd() {
    }

    @Override
    public void longshotNotifyConnected(boolean arg0) {
    }

    @Override
    public java.util.List notifyScreenshotListeners(int arg0) {
        return new java.util.ArrayList<>();
    }

    @Override
    public boolean oplusIsRotationLocked() {
        return false;
    }

    @Override
    public void oplusSetRotationLock(boolean arg0) {
    }

    @Override
    public void registerOnUiModeConfigurationChangeFinishListener(com.oplus.darkmode.IOplusDarkModeListener arg0) {
    }

    @Override
    public void registerOplusFoldSwitchStateObserver(com.oplus.foldswitch.IOplusFoldSwitchStateObserver arg0) {
    }

    @Override
    public void registerOplusTouchAppObserver(com.oplus.app.IOplusTouchAppObserver arg0) {
    }

    @Override
    public void registerOplusWindowStateObserver(android.view.IOplusWindowStateObserver arg0) {
    }

    @Override
    public void registerRemoteAnimationsForWindow(android.view.IWindow arg0, android.view.RemoteAnimationDefinition arg1) {
    }

    @Override
    public void registerSurfaceControlCallBack(android.os.IBinder arg0, android.window.ISurfaceControlCallBack arg1) {
    }

    @Override
    public boolean registerSystemBarAttributesListener(com.oplus.app.IOplusSystemBarAttributesListener arg0) {
        return false;
    }

    @Override
    public void registerWallpaperObserver(com.oplus.wallpaper.IOplusWallpaperObserver arg0, int arg1) {
    }

    @Override
    public void removeBracketMirrorRootLeash(android.os.IBinder arg0) {
    }

    @Override
    public void removeExcludeLayers(android.view.IWindow arg0, android.view.SurfaceControl arg1) {
    }

    @Override
    public void removeWindowShownOnKeyguard() {
    }

    @Override
    public void requestDismissKeyguard() {
    }

    @Override
    public void requestKeyguard(java.lang.String arg0) {
    }

    @Override
    public void requestScrollCapture(int arg0, android.os.IBinder arg1, int arg2, com.oplus.screenshot.IOplusScrollCaptureResponseListener arg3, android.os.Bundle arg4) {
    }

    @Override
    public void requestScrollCaptureWindow(int arg0, android.os.Bundle arg1, com.oplus.screenshot.IOplusScrollCaptureWindowCallback arg2) {
    }

    @Override
    public java.util.List requestVisibleWindows() {
        return new java.util.ArrayList<>();
    }

    @Override
    public void setAppAnimatingState(boolean arg0, java.lang.String arg1) {
    }

    @Override
    public void setBootAnimationRotationLock(boolean arg0) {
    }

    @Override
    public void setChildConsumerEnable(android.os.IBinder arg0, int arg1, boolean arg2) {
    }

    @Override
    public void setForcedDisplayDensityForUser(int arg0, int arg1, int arg2) {
    }

    @Override
    public boolean setInsetAnimationTid(int arg0, int arg1, boolean arg2) {
        return false;
    }

    @Override
    public void setInterceptKeyEventEnabled(boolean arg0, int arg1, android.window.IRemoteTransitionInputCallback arg2) {
    }

    @Override
    public boolean setJoyStickConfig(int arg0, java.lang.String arg1) {
        return false;
    }

    @Override
    public boolean setJoyStickStatus(int arg0) {
        return false;
    }

    @Override
    public boolean setJoyStickSwitch(int arg0) {
        return false;
    }

    @Override
    public void setLauncherInputChannelEnable(int arg0, boolean arg1) {
    }

    @Override
    public void setMagnification(android.os.Bundle arg0) {
    }

    @Override
    public void setMagnificationSpecEx(android.view.MagnificationSpec arg0) {
    }

    @Override
    public void setOplusLaunchViewInfoForWindow(android.view.IWindow arg0, com.oplus.animation.LaunchViewInfo arg1) {
    }

    @Override
    public boolean setPreferredDisplayMode(int arg0) {
        return false;
    }

    @Override
    public void setRotationLock(boolean arg0, int arg1) {
    }

    @Override
    public void showTransientNavbar(int arg0) {
    }

    @Override
    public void startGestureAnmation(android.view.IOplusGestureAnimationRunner arg0, android.os.Bundle arg1) {
    }

    @Override
    public void startOplusDragWindow(java.lang.String arg0, int arg1, int arg2, android.os.Bundle arg3) {
    }

    @Override
    public boolean transferTouch(android.os.IBinder arg0, int arg1) {
        return false;
    }

    @Override
    public void transferTouchFocus(android.os.IBinder arg0, android.os.IBinder arg1) {
    }

    @Override
    public void unRegisterOplusTouchAppObserver(com.oplus.app.IOplusTouchAppObserver arg0) {
    }

    @Override
    public void unregisterOnUiModeConfigurationChangeFinishListener(com.oplus.darkmode.IOplusDarkModeListener arg0) {
    }

    @Override
    public void unregisterOplusFoldSwitchStateObserver(com.oplus.foldswitch.IOplusFoldSwitchStateObserver arg0) {
    }

    @Override
    public void unregisterOplusWindowStateObserver(android.view.IOplusWindowStateObserver arg0) {
    }

    @Override
    public void unregisterRemoteAnimationsForWindow(android.view.IWindow arg0) {
    }

    @Override
    public boolean unregisterSystemBarAttributesListener(com.oplus.app.IOplusSystemBarAttributesListener arg0) {
        return false;
    }

    @Override
    public void unregisterWallpaperObserver(com.oplus.wallpaper.IOplusWallpaperObserver arg0, int arg1) {
    }

    @Override
    public boolean updateInvalidRegion(java.lang.String arg0, java.util.List arg1, boolean arg2, boolean arg3, android.os.Bundle arg4) {
        return false;
    }
}
