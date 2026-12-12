package com.oplus.vrr;

/** @hide */
interface IOPlusInfoMonitorListener {
    oneway void onEvent(String event);
    boolean match(com.oplus.vrr.IOPlusInfoMonitorListener listener);
}
