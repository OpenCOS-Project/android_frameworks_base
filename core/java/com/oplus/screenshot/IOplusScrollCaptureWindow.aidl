package com.oplus.screenshot;

/** @hide */
interface IOplusScrollCaptureWindow {
    oneway void requestScrollCaptureWindowInfo(in android.os.ParcelFileDescriptor arg0, in String[] arg1);
    void scrollCaptureBegin();
    void scrollCaptureEnd();
    void injectInputBegin();
    void injectInputEvent(in android.view.InputEvent arg0, int arg1);
    void injectInputEnd();
    void requestScrollCapture(in com.oplus.screenshot.IOplusScrollCaptureResponseListener arg0, in android.os.Bundle arg1);
}
