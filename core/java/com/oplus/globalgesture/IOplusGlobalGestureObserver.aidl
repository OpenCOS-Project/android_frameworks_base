package com.oplus.globalgesture;

import Bundle;

/** @hide */
oneway interface IOplusGlobalGestureObserver {
    void onGestureDetected(int gesture, in Bundle data);
}
