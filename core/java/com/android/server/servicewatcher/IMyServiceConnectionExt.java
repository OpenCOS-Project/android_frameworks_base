package com.android.server.servicewatcher;

@android.annotation.Hide
public interface IMyServiceConnectionExt {
    default int getFlags(com.android.server.servicewatcher.ServiceWatcher.BoundServiceInfo arg0, java.lang.String arg1) {
        return 0;
    }
    default void signalConnectionWrapper() {
    }
    default void storeConnectionWrapper(android.content.ComponentName arg0, android.os.IBinder arg1, android.os.Looper arg2) {
    }
}
