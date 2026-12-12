package com.oplus.app;

/** @hide */
interface IOplusStartingWindowObserver {
    oneway void onAttach(in android.view.SurfaceControl arg0);
    void onDetach();
}
