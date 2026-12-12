package com.oplus.miragewindow;

/** @hide */
interface IOplusMirageWindowObserver {
    oneway void onMirageWindowShow(in com.oplus.miragewindow.OplusMirageWindowInfo arg0);
    void onMirageWindowExit(in com.oplus.miragewindow.OplusMirageWindowInfo arg0);
    void onMirageWindowDied(String arg0);
    void onMirageWindConfigChanged(in com.oplus.miragewindow.OplusMirageWindowInfo arg0);
    void onMirageDisplayTopActivityUidChanged(int arg0);
}
