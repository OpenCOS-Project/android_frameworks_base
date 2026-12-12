package com.oplus.miragewindow;

/** @hide */
interface IOplusMirageWindowSession {
    oneway void addCastScreenState(in com.oplus.miragewindow.OplusCastScreenState arg0);
    List getCastScreenStateList();
    void removeCastScreenState();
    boolean registerCastScreenStateObserver(in com.oplus.miragewindow.IOplusCastScreenStateObserver arg0);
    boolean unregisterCastScreenStateObserver(in com.oplus.miragewindow.IOplusCastScreenStateObserver arg0);
    void setMirageDisplayId(int arg0);
}
