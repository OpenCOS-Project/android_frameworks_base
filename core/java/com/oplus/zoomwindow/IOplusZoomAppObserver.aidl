package com.oplus.zoomwindow;

/** @hide */
interface IOplusZoomAppObserver {
    oneway void notifyControlViewChange(in com.oplus.zoomwindow.OplusZoomWindowInfo arg0);
    void notifyShowCompatibilityToast(int arg0, int arg1, String arg2, String arg3, in android.os.Bundle arg4);
    void notifyDecorationChange(int arg0);
}
