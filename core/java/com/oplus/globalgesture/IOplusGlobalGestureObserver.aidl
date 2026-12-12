package com.oplus.globalgesture;

import android.os.Bundle;

/** @hide */
oneway interface IOplusGlobalGestureObserver {
    void onGestureDetected(int gesture, in Bundle data);
}
