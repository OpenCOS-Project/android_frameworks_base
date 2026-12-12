package com.oplus.miragewindow;

/** @hide */
interface IOplusMirageDisplayObserver {
    oneway void onMirageDisplayCastSuccess(in com.oplus.miragewindow.OplusMirageDisplayCastInfo arg0, int arg1);
    void onMirageDisplayCastFailed(int arg0);
    void onMirageDisplayExit(int arg0);
    void onMirageDisplayConfigChanged(in com.oplus.miragewindow.OplusMirageDisplayCastInfo arg0, int arg1);
    void onMirageDisplayTopActivityUidChanged(int arg0, int arg1);
    void onMirageDisplayToastEvent(int arg0, int arg1, in android.os.Bundle arg2);
}
