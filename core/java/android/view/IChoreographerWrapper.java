package android.view;

@android.annotation.Hide
public interface IChoreographerWrapper {
    default void addCallbackLockedForCallbackQueue(java.lang.Object arg0, long arg1, java.lang.Object arg2, java.lang.Object arg3) {
    }
    default int getCallbackLastConst() {
        return 0;
    }
    default java.lang.Object getCallbackQueues() {
        return null;
    }
    default android.view.IChoreographerExt getExtImpl() {
        return null;
    }
    default long getFrameIntervalNanos() {
        return 0L;
    }
    default boolean getFrameScheduled() {
        return false;
    }
    default android.os.Handler getHandler() {
        return null;
    }
    default java.lang.Object getLock() {
        return null;
    }
    default int getMsgDoFrameConst() {
        return 0;
    }
    default int getMsgDoScheduleVsyncConst() {
        return 0;
    }
    default android.view.IChoreographerSocExt getSocExt() {
        return null;
    }
    default void scheduleFrameLocked(long arg0) {
    }
    default void scheduleVsyncLocked() {
    }
    default void setFrameIntervalNanos(long arg0) {
    }
}
