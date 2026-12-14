package com.android.internal.os;

@android.annotation.Hide
public interface IProcessCpuTrackerExt {
    java.lang.String TAG = "IProcessCpuTrackerExt";
    default void buildWorkingProcs() {
    }
    default void collectAnbormalStats() {
    }
    default void collectSimpleTopThreeProcessesInfo(java.util.ArrayList arg0) {
    }
    default int getLoad1() {
        return 0;
    }
    default int getLoad15() {
        return 0;
    }
    default int getLoad5() {
        return 0;
    }
    default java.lang.String getMaxCpuProName() {
        return null;
    }
    default int getMaxCpuThousandths() {
        return 0;
    }
    default java.lang.String getRatioString(long arg0, long arg1) {
        return null;
    }
    default android.util.ArrayMap getSimpleTopProcessesSnapShot() {
        return null;
    }
    default void handleMessage(android.os.Message arg0) {
    }
    default void init(java.util.ArrayList arg0) {
    }
    default void initHandler(android.os.Handler arg0) {
    }
    default void initMaxCpuInfo() {
    }
    default void printCpuTrack(java.io.PrintWriter arg0) {
    }
    default void setContext(android.content.Context arg0) {
    }
    default void updateCurrentSampleWallTime(long arg0) {
    }
    default void updateLastSampleWallTime(long arg0) {
    }
    default void updateLoad(float arg0, float arg1, float arg2) {
    }
    default void updateMaxCpuInfo(com.android.internal.os.ProcessCpuTracker.Stats arg0, int arg1) {
    }
    default void updateProcStats(java.util.ArrayList arg0) {
    }
}
