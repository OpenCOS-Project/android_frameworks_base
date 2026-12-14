package android.view;

@android.annotation.Hide
public interface IChoreographerSocExt {
    default void checkAndSetFrameInterval(long arg0) {
    }
    default long getFrameDelay(long arg0, long arg1) {
        return 0L;
    }
    default void hookDoCallbackPerfHint(int arg0, boolean arg1) {
    }
    default void hookDoCallbackPerfHint(int arg0, boolean arg1, int arg2) {
    }
    default void hookDoFramePerfHint(long arg0, boolean arg1) {
    }
    default void hookDoFramePerfHint(long arg0, boolean arg1, long arg2, long arg3) {
    }
    default void hookRequestVsyncHint() {
    }
    default boolean hookScheduleFrameLocked(boolean arg0, android.os.Handler arg1, long arg2) {
        return false;
    }
    default void setFrameInterval(long arg0) {
    }
    default void setIsDoFrameProcessing(boolean arg0) {
    }
    default void setIsVsyncScheduled(boolean arg0) {
    }
    default void setMotionEventInfo(int arg0, int arg1) {
    }
    default void setScheduleVsync(boolean arg0) {
    }
    default void setUITaskStatus(boolean arg0) {
    }
    default void setVsyncTime(long arg0) {
    }
}
