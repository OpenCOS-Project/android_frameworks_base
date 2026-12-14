package android.os;

@android.annotation.Hide
public interface IOplusJankMonitorExt {
    default void addRenderThreadMonitor(java.lang.String arg0, android.graphics.HardwareRenderer arg1) {
    }
    default boolean forceUpdateTrace(boolean arg0, java.lang.String arg1, java.lang.String arg2) {
        return false;
    }
    default boolean isColdLaunchType() {
        return false;
    }
    default void notifyActivityLaunched(java.lang.String arg0, java.lang.String arg1, boolean arg2, int arg3, int arg4, long arg5) {
    }
    default void removeRenderThreadMonitor(java.lang.String arg0, android.graphics.HardwareRenderer arg1) {
    }
    default void setLaunchStageTime(java.lang.String arg0, java.lang.String arg1, long arg2) {
    }
    default void startLaunchTrace(boolean arg0, java.lang.String arg1, int arg2, int arg3) {
    }
    default void stopLaunchTrace(java.lang.String arg0, java.lang.String arg1) {
    }
}
