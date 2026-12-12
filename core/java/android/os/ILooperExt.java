package android.os;

import android.util.Printer;

@android.annotation.Hide
public interface ILooperExt {
    void dumpMergedQueue();
    void dumpMessage();
    void hookGetThread();
    boolean hookIsCurrentThread();
    boolean hookQuit(boolean safe);
    boolean hookSetMessageLogging(Printer printer);
    boolean hookSetSlowLogThresholdMs(long slowDispatchThresholdMs, long slowDeliveryThresholdMs);
    boolean hookSetTraceTag(long traceTag);
    void initLoop(String threadName);
    boolean isOCDLooper();
    boolean isOmqTraceEnable();
    boolean isPerfMonitorEnable();
    void onLooperMsg(Message msg);
    void showSlowLog(String msg);
    void startLooperMessageMonitor(Message msg, int pid, boolean threadExist);
    void stopLooperMessageMonitor(Message msg, int pid, boolean threadExist);
    String toOCDLooperString();
    void traceBegin(Message msg);
    void traceEnd();
    void traceOmqDequeue(Message msg, String threadName, long tid);
    void updatOplusMessage(long endTime);
}
