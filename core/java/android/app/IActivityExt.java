package android.app;

@android.annotation.Hide
public interface IActivityExt {
    default void attach(android.content.Context arg0, android.content.ComponentName arg1) {
    }
    default boolean checkInterceptKeyEvent(boolean arg0) {
        return false;
    }
    default void checkViewCacheThread() {
    }
    default void clearPredictiveBackConfig(android.app.Activity arg0) {
    }
    default void debugEventHandled(android.view.InputEvent arg0, java.lang.String arg1) {
    }
    default void dumpAllViewRootImpl(android.view.View arg0, java.lang.String arg1, java.io.PrintWriter arg2) {
    }
    default void dumpViewExtraInfo(java.lang.String arg0, java.io.PrintWriter arg1) {
    }
    default void enableRootViewBackAnim(boolean arg0, android.app.Activity arg1) {
    }
    default boolean finishActivityForNoTaskRoot(boolean arg0, android.app.Activity arg1) {
        return false;
    }
    default boolean finishFlexibleActivityOnTouchOutside(android.os.IBinder arg0) {
        return false;
    }
    default int getContainerType() {
        return 0;
    }
    default java.lang.String getFlexibleTaskViewLocationOffsetIgnoreView() {
        return null;
    }
    default int getFlexibleTaskViewLocationOffsetMode() {
        return 0;
    }
    default int getInsensibleFlag() {
        return 0;
    }
    default android.os.Bundle getPredictiveBackBundle() {
        return null;
    }
    default int getScenario() {
        return 0;
    }
    default void hookDispatchTouchEvent(android.view.MotionEvent arg0) {
    }
    default void hookForInputLogIsLevelVerbose(java.lang.String arg0) {
    }
    default void hookForInputLogOnTouchEvent(java.lang.String arg0, android.view.MotionEvent arg1) {
    }
    default void hookForInputLogV(java.lang.String arg0) {
    }
    default boolean hookIsOnBackInvokedCallbackEnabled() {
        return false;
    }
    default void hookOnEnterAnimationComplete() {
    }
    default void hookOnResume() {
    }
    default void initPredictiveBackConfig(android.app.Activity arg0) {
    }
    default void inputLogDebug(java.lang.String arg0) {
    }
    default void inputLogError(java.lang.String arg0) {
    }
    default boolean isAdjustInputMethod() {
        return false;
    }
    default boolean isAppDebuggable(boolean arg0) {
        return false;
    }
    default boolean isFlexibleTaskAndHasCaption() {
        return false;
    }
    default boolean isInFlexibleInputMonitorBlackList() {
        return false;
    }
    default boolean isInMultiWindowModeInPocketStudio() {
        return false;
    }
    default boolean isInputDebugLogOn() {
        return false;
    }
    default boolean isInputErrorLogOn() {
        return false;
    }
    default boolean isLoggable() {
        return false;
    }
    default boolean isMinimized() {
        return false;
    }
    default boolean isSupportFlexibleSubDisplay() {
        return false;
    }
    default boolean isSupportMiniPermissionDialog() {
        return false;
    }
    default boolean isSupportSplitScreenWindowingMode() {
        return false;
    }
    default boolean isZoomSupportMultiWindow(android.app.Activity arg0, int arg1) {
        return false;
    }
    default boolean keepCompatStatusInsets() {
        return false;
    }
    default void onAttach() {
    }
    default void onConfigurationChanged(android.content.res.Configuration arg0) {
    }
    default void onCreateForActivity(android.app.Activity arg0, android.os.Bundle arg1) {
    }
    default void onScenarioChanged(android.content.res.Configuration arg0) {
    }
    default void osenseSendFling(android.view.MotionEvent arg0, int arg1) {
    }
    default void setShouldCallBackInvoked(boolean arg0) {
    }
    default void setSkipViewSeamless() {
    }
    default void setTranslucent(boolean arg0) {
    }
    default boolean shouldHookOnBackInvokedCallbackEnabled() {
        return false;
    }
    default boolean shouldHookOnBackInvokedIfNeed() {
        return false;
    }
    default boolean shouldInterceptBackKeyForMultiSearch(android.os.IBinder arg0, android.view.KeyEvent arg1) {
        return false;
    }
    default void updateViewRootResident(android.view.ViewRootImpl arg0) {
    }
}
