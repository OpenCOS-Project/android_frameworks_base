package android.app;

/** @hide */
interface IOplusStatusBar {
    oneway void topIsFullscreen(boolean arg0);
    void notifyMultiWindowFocusChanged(int arg0);
    void toggleSplitScreen(int arg0);
    void setStatusBarFunction(int arg0, String arg1);
    void updateNavBarVisibility(int arg0);
    void updateNavBarVisibilityWithPkg(int arg0, String arg1);
    void notifyInputMethodKeyboardPosition(boolean arg0);
    void controlOneHandedMode(int arg0, String arg1);
    void updateAllowGestureIgnoreVisibility(boolean arg0);
    void updateBlockedUsbDialogAbility(boolean arg0);
    void onSystemBarOFlagChanged(int arg0);
    void onSystemUiOFlagChanged(int arg0);
}
