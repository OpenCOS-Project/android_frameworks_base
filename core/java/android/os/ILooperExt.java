package android.os;

import android.util.Printer;

@android.annotation.Hide
public interface ILooperExt {
    default void dumpMergedQueue() {
    }

    default void dumpMessage() {
    }

    default void hookGetThread() {
    }

    default boolean hookIsCurrentThread() {
        return false;
    }

    default boolean hookQuit(boolean safe) {
        return false;
    }

    default boolean hookSetMessageLogging(Printer printer) {
        return false;
    }

    default boolean hookSetSlowLogThresholdMs(long slowDispatchThresholdMs,
            long slowDeliveryThresholdMs) {
        return false;
    }

    default boolean hookSetTraceTag(long traceTag) {
        return false;
    }

    default void initLoop(String threadName) {
    }

    default boolean isOCDLooper() {
        return false;
    }

    default boolean isOmqTraceEnable() {
        return false;
    }

    default boolean isPerfMonitorEnable() {
        return false;
    }

    default void onLooperMsg(Message msg) {
    }

    default void showSlowLog(String msg) {
    }

    default void startLooperMessageMonitor(Message msg, int pid, boolean threadExist) {
    }

    default void stopLooperMessageMonitor(Message msg, int pid, boolean threadExist) {
    }

    default String toOCDLooperString() {
        return "";
    }

    default void traceBegin(Message msg) {
    }

    default void traceEnd() {
    }

    default void traceOmqDequeue(Message msg, String threadName, long tid) {
    }

    default void updatOplusMessage(long endTime) {
    }
}
