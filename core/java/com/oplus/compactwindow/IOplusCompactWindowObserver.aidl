package com.oplus.compactwindow;

/** @hide */
interface IOplusCompactWindowObserver {
    oneway void onCompactWindowStart(in com.oplus.compactwindow.OplusCompactWindowInfo arg0);
    void onCompactWindowExit(in com.oplus.compactwindow.OplusCompactWindowInfo arg0);
    void onCompactWindowDied(String arg0);
    void onCompactWindowInfoChanged(in com.oplus.compactwindow.OplusCompactWindowInfo arg0);
}
