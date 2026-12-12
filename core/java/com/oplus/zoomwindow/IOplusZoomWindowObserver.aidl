package com.oplus.zoomwindow;

/** @hide */
interface IOplusZoomWindowObserver {
    oneway void onZoomWindowShow(in com.oplus.zoomwindow.OplusZoomWindowInfo arg0);
    void onZoomWindowHide(in com.oplus.zoomwindow.OplusZoomWindowInfo arg0);
    void onZoomWindowDied(String arg0);
    void onInputMethodChanged(boolean arg0);
}
