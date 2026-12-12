package com.oplus.globalgesture;

/** @hide */
oneway interface IOplusGlobalGestureObserver {
    void onGestureDetected(int gesture, in android.os.Bundle data);
}
