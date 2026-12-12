package com.oplus.zoomwindow;

/** @hide */
interface IOplusZoomStateListener {
    oneway void onZoomWindowShow(in com.oplus.zoomwindow.OplusZoomWindowInfo arg0);
    void onZoomStateChanged(in com.oplus.zoomwindow.OplusZoomWindowInfo arg0);
    void onZoomWindowHide(in com.oplus.zoomwindow.OplusZoomWindowInfo arg0);
}
