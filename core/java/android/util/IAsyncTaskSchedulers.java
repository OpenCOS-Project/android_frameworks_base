package android.util;

@android.annotation.Hide
public interface IAsyncTaskSchedulers {
    default java.util.concurrent.ScheduledExecutorService computeScheduler() {
        return null;
    }
    default java.util.concurrent.ExecutorService ioScheduler() {
        return null;
    }
    default java.util.concurrent.ScheduledExecutorService singleScheduler() {
        return null;
    }
}
