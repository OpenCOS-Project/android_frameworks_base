package android.app;

@android.annotation.Hide
public interface ILoadedApkExt {
    default boolean checkUnregisterReceiver(android.content.Context arg0) {
        return false;
    }
    default void preMakePaths(android.content.pm.ApplicationInfo arg0, java.util.List arg1) {
    }
    public interface IStaticExt {
        default void activityThreadHandlerOnServiceDispatcherConnected(android.os.Handler arg0, android.content.ComponentName arg1, java.lang.Runnable arg2) {
        }
        default void addPathInMakePaths(android.app.ActivityThread arg0, android.content.pm.ApplicationInfo arg1, java.util.List arg2) {
        }
        default void afterOnReceiveInArgsRunnable(android.app.LoadedApk.ReceiverDispatcher.Args arg0, boolean arg1, android.content.Intent arg2, boolean arg3) {
        }
        default boolean beforeOnReceiveInArgsRunnable(android.app.LoadedApk.ReceiverDispatcher.Args arg0, boolean arg1, android.content.Intent arg2) {
            return false;
        }
        default void inExceptionOnReceiveInArgsRunnable(android.app.LoadedApk.ReceiverDispatcher.Args arg0, android.content.Intent arg1, boolean arg2) {
        }
        default java.lang.String innerReceiverToString(android.app.LoadedApk.ReceiverDispatcher arg0) {
            return null;
        }
        default void modifyResourcesInGetResources(android.content.res.IResourcesImplExt arg0, java.lang.String arg1) {
        }
        default void onPerformReceiveWithIntentNonNull(android.app.LoadedApk.ReceiverDispatcher.Args arg0, boolean arg1, android.content.Intent arg2) {
        }
        default void oplusFinishReceiver(android.os.IBinder arg0, int arg1, int arg2) {
        }
    }
}
