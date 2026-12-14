package android.app;

@android.annotation.Hide
public interface IApplicationPackageManagerWrapper {
    default void addPackageMonitorCallbacks(android.os.IRemoteCallback arg0) {
    }
    default android.graphics.drawable.Drawable getCachedIcon(java.lang.Object arg0) {
        return null;
    }
    default void initOplusCache() {
    }
    default java.lang.Boolean maybeHasFeature(java.lang.String arg0, int arg1) {
        return null;
    }
    default java.lang.Object newResourceName(java.lang.String arg0, int arg1) {
        return null;
    }
    default void putCachedIcon(java.lang.Object arg0, android.graphics.drawable.Drawable arg1) {
    }
}
