package com.oplus.dispatch;

@android.annotation.Hide
public interface IOCDHelper {
    default java.util.concurrent.Executor getAsyncTaskExecutor(java.util.concurrent.ThreadPoolExecutor arg0, int arg1, int arg2, long arg3, java.util.concurrent.TimeUnit arg4, java.util.concurrent.BlockingQueue arg5, java.util.concurrent.ThreadFactory arg6) {
        return null;
    }
    default java.util.concurrent.Executor getBackgroundExecutor() {
        return null;
    }
    default android.os.Handler getBackgroundHandler(boolean arg0) {
        return null;
    }
    default android.os.HandlerThread getMgrThread() {
        return null;
    }
    default boolean isCurrentMsgQueue(android.os.Handler arg0) {
        return false;
    }
    default boolean isOCDHandler(android.os.Handler arg0) {
        return false;
    }
    default boolean isOcdApp() {
        return false;
    }
    default boolean isSystemServer() {
        return false;
    }
    default void messageQueueQuit(java.lang.Object arg0, boolean arg1) {
    }
    default java.util.concurrent.ExecutorService newFixedThreadPool(int arg0, java.lang.String arg1, int arg2, boolean arg3) {
        return null;
    }
    default android.os.Handler newOCDHandler(java.lang.Object arg0) {
        return null;
    }
    default android.os.Handler newOCDHandler(java.lang.String arg0, int arg1, boolean arg2, boolean arg3) {
        return null;
    }
    default java.util.concurrent.ScheduledExecutorService newScheduledPool(int arg0, java.lang.String arg1, int arg2, boolean arg3) {
        return null;
    }
    default boolean newThreadAndStart(java.lang.Runnable arg0, java.lang.String arg1, int arg2, boolean arg3) {
        return false;
    }
    default android.os.Looper newVirtualLooper(android.os.Handler arg0, java.lang.Object arg1, java.lang.String arg2, int arg3, boolean arg4, boolean arg5, long arg6, long arg7, long arg8) {
        return null;
    }
}
