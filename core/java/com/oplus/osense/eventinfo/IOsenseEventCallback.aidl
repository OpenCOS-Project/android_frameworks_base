package com.oplus.osense.eventinfo;

/** @hide */
oneway interface IOsenseEventCallback {
    void onEventSceneChanged(in com.oplus.osense.eventinfo.OsenseEventResult result);
    void onTerminateStateChanged(int a, int b, boolean c);
    void onRequestTerminate(int a, String b);
    void onProcessTerminate(String packageName);
}
