package com.oplus.osense.task;

/** @hide */
oneway interface IBgRunningCallback {
    void requestRunningTaskInfo(int a, int b);
    void cancelRunningTaskInfo(int a, int b);
}
