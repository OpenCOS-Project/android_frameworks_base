package com.oplus.putt;

/** @hide */
interface IPuttObserver {
    oneway void onPuttEnter(in com.oplus.putt.OplusPuttEnterInfo arg0);
    void onPuttExit(in com.oplus.putt.OplusPuttExitInfo arg0);
    void onPuttReplace(in com.oplus.putt.OplusPuttEnterInfo arg0, int arg1);
}
