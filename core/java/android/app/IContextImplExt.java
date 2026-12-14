package android.app;

@android.annotation.Hide
public interface IContextImplExt {
    public interface IStaticExt {
        default void checkExternalStorageStateMounted(java.lang.String arg0) {
        }
        default boolean checkUnregisterReceiver(android.content.Context arg0) {
            return false;
        }
        default void fixupDirIfNeed(java.io.File arg0, android.os.storage.StorageManager arg1) {
        }
        default android.view.Display getDisplayNoVerify(android.content.Context arg0) {
            return null;
        }
        default void hookSetResources(android.content.res.Resources arg0, java.lang.String arg1) {
        }
        default boolean hookStartServiceCommon(android.content.Context arg0, android.content.Intent arg1) {
            return false;
        }
        default void onBindService() {
        }
        default void onContentProvider() {
        }
        default void onRegisterReceiver() {
        }
        default int redirectToParentUserIdForMultiApp(java.lang.String arg0, int arg1) {
            return 0;
        }
    }
}
