package android.window;

/** @hide */
interface IRemoteTransitionInputCallback {
    oneway void notifyInterceptKeyEvent(in android.view.KeyEvent arg0, boolean arg1);
    boolean notifyInterceptHomeKeyEvent(in android.view.KeyEvent arg0);
    void notifyInterceptHomeKeyEventV2(in android.view.KeyEvent arg0);
}
