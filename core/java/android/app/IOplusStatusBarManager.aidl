package android.app;

/** @hide */
interface IOplusStatusBarManager {
    oneway void registerOplusStatusBar(in android.app.IOplusStatusBar arg0);
    void registerOplusClickTopCallback(in android.app.IOplusClickTopCallback arg0);
    void notifyClickTop();
    void unregisterOplusClickTopCallback(in android.app.IOplusClickTopCallback arg0);
    boolean getTopIsFullscreen();
    void toggleSplitScreen(int arg0);
    boolean setStatusBarFunction(int arg0, String arg1);
    void topIsFullscreen(boolean arg0);
    void notifyMultiWindowFocusChanged(int arg0);
    boolean controlOneHandedMode(int arg0, String arg1);
    void collapsePanels();
    void disable(int arg0, IBinder arg1, String arg2, int arg3, String arg4);
    void hideAuthenticationDialog(long arg0);
}
