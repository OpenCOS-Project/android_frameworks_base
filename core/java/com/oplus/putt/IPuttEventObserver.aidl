package com.oplus.putt;

/** @hide */
interface IPuttEventObserver {
    oneway void onPuttEnter(in com.oplus.putt.OplusPuttEnterInfo arg0);
    void onPuttExit(in com.oplus.putt.OplusPuttExitInfo arg0);
    void onPuttReplace(in com.oplus.putt.OplusPuttEnterInfo arg0, int arg1);
    void onPuttEvent(int arg0, in android.os.Bundle arg1);
}
