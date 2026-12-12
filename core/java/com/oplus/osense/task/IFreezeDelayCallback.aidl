package com.oplus.osense.task;

/** @hide */
oneway interface IFreezeDelayCallback {
    void delayInfo(int a, long b, int c);
    void cancelInfo(int a, int b);
    void pendingFreeze(int a, long b);
}
