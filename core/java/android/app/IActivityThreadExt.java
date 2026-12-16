package android.app;

@android.annotation.Hide
public interface IActivityThreadExt {
    default void applyConfigurationToAppResourcesLocked(android.app.ResourcesManager arg0, android.content.Context arg1, int arg2, android.content.res.Configuration arg3, boolean arg4) {
    }
    default void applyConfigurationToAppResourcesLocked(android.app.ResourcesManager arg0, android.content.Context arg1, android.content.res.Configuration arg2) {
    }
    default void applyDisplayChangeForNonActivityRoots(int arg0, int arg1, android.app.ActivityThread.ActivityClientRecord arg2, android.view.ViewRootImpl arg3) {
    }
    default void applySysLaunchOptFlags(int arg0) {
    }
    default void asyncReportDalvikMem() {
    }
    default void asyncReportFrames(long arg0) {
    }
    default void callGcDesupression(int arg0) {
    }
    default void callGcSupression(int arg0, int arg1) {
    }
    default void changeToSpecialModel(java.lang.String arg0) {
    }
    default boolean checkOplusExSystemService(boolean arg0, android.content.Intent arg1) {
        return false;
    }
    default boolean checkOplusExSystemService(boolean arg0, java.lang.String arg1) {
        return false;
    }
    default java.lang.String dumpBitmapTrackingInfo() {
        return null;
    }
    default void dumpMemAppendInfo(java.io.PrintWriter arg0, android.os.Debug.MemoryInfo arg1, java.lang.String[] arg2) {
    }
    default void dumpMessageQueue() {
    }
    default void dumpUsedClassToFd(android.os.ParcelFileDescriptor arg0, int arg1) {
    }
    default void enableActivityThreadLog(android.app.ActivityThread arg0) {
    }
    default void enableActivityThreadLog(boolean arg0, android.app.ActivityThread arg1) {
    }
    default void enableBitmapTracking() {
    }
    default void enableDoFrameOpt(boolean arg0) {
    }
    default void enableDynamicalLogIfNeed() {
    }
    default void enableProcessMainThreadLooperLog() {
    }
    default boolean enableSkipBgMemTrimOnFgApp() {
        return false;
    }
    default boolean enlargeHeapGrowthLimit(java.lang.String arg0) {
        return false;
    }
    default int excludeExtConfigDiff(int arg0) {
        return 0;
    }
    default void executeGcSupression(boolean arg0, int arg1, int arg2) {
    }
    default void extractBundleDataForPredictiveBack(android.content.pm.ApplicationInfo arg0, android.os.Bundle arg1) {
    }
    default void extractBundleDataForUniRender(android.content.pm.ApplicationInfo arg0, android.os.Bundle arg1) {
    }
    default void extractBundleDataIfNeeded(android.os.Bundle arg0) {
    }
    default void extractNavBarBgBundleDataIfNeeded(android.content.pm.ApplicationInfo arg0, android.os.Bundle arg1) {
    }
    default void genAdMatchingRule(android.os.Bundle arg0) {
    }
    default java.lang.Object getAdMatchingRule() {
        return null;
    }
    default com.oplus.dynamicframerate.OplusDynamicFrameRateConfig.PackageItem getAnimFrameControlConfig() {
        return null;
    }
    default com.oplus.dynamicframerate.OplusBackgroundVsyncConfig.ProcItem getBgVsyncLimitConfig() {
        return null;
    }
    default java.lang.ClassLoader getClassLoaderForDexPreload(android.content.pm.ApplicationInfo arg0, java.lang.String arg1, boolean arg2, java.lang.String arg3, java.lang.String arg4, java.lang.ClassLoader arg5, java.util.List arg6) {
        return null;
    }
    default android.content.res.Configuration getConfiguration() {
        return null;
    }
    default java.lang.String getCurrentActivityName() {
        return null;
    }
    default int getDisplayId() {
        return 0;
    }
    default com.oplus.dynamicframerate.OplusDynamicFRTCConfig getDynamicFRTCConfig() {
        return null;
    }
    default android.content.res.Configuration getFakeDisplayConfiguration() {
        return null;
    }
    default int getLabApplicationDisplayId(android.app.Application arg0, android.app.ActivityThread.ActivityClientRecord arg1, android.content.res.Configuration arg2, android.content.res.Configuration arg3) {
        return 0;
    }
    default int getModifyMaxBoundsOrientation() {
        return 0;
    }
    default android.app.ContentProviderHolder getOplusContentProvider(android.app.IApplicationThread arg0, java.lang.String arg1, java.lang.String arg2, int arg3, boolean arg4) {
        return null;
    }
    default int getPidCurProcState() {
        return 0;
    }
    default android.app.ResourcesManager getResourcesManager() {
        return null;
    }
    default java.util.Set getResumedActivities() {
        return null;
    }
    default android.os.Bundle getScrollOptConfig() {
        return null;
    }
    default boolean getShouldCallActivityConfigChangeState(boolean arg0) {
        return false;
    }
    default android.os.Bundle getTaskbarActivityConfig() {
        return null;
    }
    default android.os.Bundle getTextLayoutPkgConfig() {
        return null;
    }
    default int getUAHOsiFeatureVal() {
        return 0;
    }
    default void handleEarlyDexPreloadArgs(java.lang.String[] arg0) {
    }
    default void handleLaunchActivity() {
    }
    default void handlePauseActivity(java.lang.String arg0) {
    }
    default void handleRelaunchActivityConfig(android.app.ActivityThread.ActivityClientRecord arg0, android.app.ActivityThread arg1) {
    }
    default void handleResumeActivity(java.lang.String arg0) {
    }
    default boolean handleScenarioChangeInPocketStudioIfNeeded(android.app.Activity arg0, android.content.res.Configuration arg1) {
        return false;
    }
    default void handleStopActivity(java.lang.String arg0) {
    }
    default boolean hasImportMessage() {
        return false;
    }
    default void hookApplication(android.app.Application arg0) {
    }
    default void hookBindApplication(android.content.pm.ApplicationInfo arg0) {
    }
    default void hookConfigurationChangedActivity(android.content.pm.ActivityInfo arg0, android.content.res.Configuration arg1) {
    }
    default int hookCreateBaseContextForActivity(android.app.Application arg0, android.app.ActivityThread.ActivityClientRecord arg1, int arg2) {
        return 0;
    }
    default void hookDumpActivity(java.lang.String arg0, java.io.PrintWriter arg1, android.app.ActivityThread.ActivityClientRecord arg2) {
    }
    default void hookHandleBindApplication(android.app.ActivityThread.AppBindData arg0, android.content.Context arg1) {
    }
    default void hookPerformDestroyActivity(android.content.pm.ActivityInfo arg0, java.lang.String arg1) {
    }
    default void hookPerformLaunchActivity(android.content.pm.ActivityInfo arg0, android.content.res.Configuration arg1, android.app.Activity arg2) {
    }
    default void hookPerformResumeActivity(android.content.pm.ActivityInfo arg0, android.content.res.Configuration arg1, android.app.Activity arg2) {
    }
    default void hookResumeActivity(java.lang.String arg0, boolean arg1, int arg2) {
    }
    default void hookUpdateProcessState(int arg0, int arg1) {
    }
    default void initCompactApplicationInfo(android.content.pm.ApplicationInfo arg0) {
    }
    default void initDisplayCompat(android.content.pm.ApplicationInfo arg0, android.content.res.CompatibilityInfo arg1) {
    }
    default void initOplusTextLayoutHelper(java.lang.String arg0) {
    }
    default boolean isCommercialVersion() {
        return false;
    }
    default boolean isDispatchConfigurationChanged(android.content.res.Configuration arg0, android.content.res.Configuration arg1, android.app.Activity arg2) {
        return false;
    }
    default boolean isGlobalFontFallbackApp() {
        return false;
    }
    default boolean isInSplitTouchList() {
        return false;
    }
    default boolean isInZoomFullBarWhiteList() {
        return false;
    }
    default boolean isNeedModifyMaxBounds() {
        return false;
    }
    default boolean isOplusCertificatePackage() {
        return false;
    }
    default boolean isOplusProviderOptEnabled(boolean arg0) {
        return false;
    }
    default int isOptOutList() {
        return 0;
    }
    default boolean isPerfMonitorEnable() {
        return false;
    }
    default boolean isSecondDisplay(int arg0) {
        return false;
    }
    default boolean isSettingsPredictBackEnabled() {
        return false;
    }
    default boolean isStencilWhiteList() {
        return false;
    }
    default boolean isTopApp() {
        return false;
    }
    default boolean isWindowModeChanged(int arg0, int arg1, java.lang.String arg2) {
        return false;
    }
    default boolean isZoomSupportMultiWindow(android.app.Activity arg0, int arg1) {
        return false;
    }
    default void loggingTrimMemory(java.lang.String arg0) {
    }
    default boolean loggingWhenFolding(android.content.res.Configuration arg0) {
        return false;
    }
    default void maybeResetPendingTrimMemory(int arg0) {
    }
    default int needChangeDiff(int arg0, int arg1, int arg2) {
        return 0;
    }
    default void notifyOmqConfigChanged(android.os.Bundle arg0) {
    }
    default void onDisplayChanged(int arg0) {
    }
    default boolean onTransact(int arg0, android.os.Parcel arg1, android.os.Parcel arg2, int arg3) {
        return false;
    }
    default void oplusServiceDoneExecuting(android.os.IBinder arg0, int arg1, int arg2) {
    }
    default void performConfigurationChangedForActivity(android.app.Activity arg0, android.content.res.Configuration arg1) {
    }
    default void preCreateOplusViewBackgroundThread(int arg0) {
    }
    default void preCreateSurfaceSyncGroupTimerThread(int arg0) {
    }
    default int redirectToParentUserIdForMultiApp(java.lang.String arg0, int arg1) {
        return 0;
    }
    default void reportBindApplicationFinishedInActivityThread(android.app.Application arg0, android.content.pm.ApplicationInfo arg1) {
    }
    default void resetDisplayId() {
    }
    default void setBackgroundBlurRadius(android.view.SurfaceControl.Transaction arg0, android.view.SurfaceControl arg1, int arg2) {
        if (arg0 != null && arg1 != null && arg1.isValid()) {
            arg0.setBackgroundBlurRadius(arg1, Math.max(0, arg2));
        }
    }
    default void setConfigurationAndResourceManager(android.content.res.Configuration arg0, android.app.ResourcesManager arg1) {
    }
    default void setDynamicalLogConfig(java.util.List arg0) {
    }
    default void setDynamicalLogEnable(boolean arg0) {
    }
    default void setFeaturesCache(com.android.internal.os.ApplicationSharedMemory arg0) {
    }
    default void setImportMessage(boolean arg0) {
    }
    default void setIsSettingsPredictBackEnabled(boolean arg0) {
    }
    default void setLastReportedConfig(android.content.res.Configuration arg0) {
    }
    default void setLifecycleState(int arg0) {
    }
    default void setTopApp(boolean arg0) {
    }
    default void setupAltair() {
    }
    default boolean shouldConfigChangeByMultiSystem(boolean arg0, int arg1, int arg2, java.lang.String arg3) {
        return false;
    }
    default boolean shouldDoFrameInBG() {
        return false;
    }
    default boolean shouldInterceptConfig(android.app.ActivityThread.ActivityClientRecord arg0, android.app.Activity arg1, android.content.res.Configuration arg2) {
        return false;
    }
    default boolean shouldInterceptConfigForSplit(android.os.IBinder arg0, android.content.res.Configuration arg1, android.content.res.Configuration arg2, android.content.res.Configuration arg3, boolean arg4, java.lang.Boolean arg5) {
        return false;
    }
    default void shouldInterceptConfigRelaunch(int arg0, android.content.res.Configuration arg1) {
    }
    default boolean shouldInterceptScheduleTrimMemory(int arg0) {
        return false;
    }
    default boolean shouldReportExtraConfig(android.content.pm.ActivityInfo arg0, android.content.pm.IPackageManager arg1, android.content.res.Configuration arg2, android.content.res.Configuration arg3, android.content.res.Configuration arg4, boolean arg5) {
        return false;
    }
    default boolean shouldSendConfigration(android.content.res.Configuration arg0, android.content.res.Configuration arg1, android.os.IBinder arg2) {
        return false;
    }
    default boolean skipClientRelaunchActivity(android.app.ActivityThread.ActivityClientRecord arg0) {
        return false;
    }
    default boolean skipGrabAppSplashScreen(android.app.ActivityThread.ActivityClientRecord arg0) {
        return false;
    }
    default void updateCurProcState(int arg0) {
    }
    default void updateDisplayIfNeed(android.app.Application arg0, int arg1, android.content.res.Configuration arg2) {
    }
    default void updateSystemUIOrientation(android.app.ConfigurationController arg0, android.content.res.Configuration arg1, android.content.res.Configuration arg2) {
    }
}
