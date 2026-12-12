package com.oplus.vrr;

/** @hide */
oneway interface IOPlusMEMCCallback {
    void onNovaStateChanged(int state, in int[] data);
}
