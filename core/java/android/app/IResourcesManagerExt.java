package android.app;

@android.annotation.Hide
public interface IResourcesManagerExt {
    default void applyConfigurationToAppResourcesLocked(android.content.Context arg0, int arg1, android.content.res.Configuration arg2, java.util.ArrayList arg3) {
    }
    default void applyConfigurationToResources(android.content.res.Configuration arg0, int arg1) {
    }
    default void cacheSupplier(java.lang.String arg0, java.lang.Object arg1) {
    }
    default boolean canOverrideConfig(android.content.res.Configuration arg0, android.content.res.Configuration arg1) {
        return false;
    }
    default boolean canUseOverlayConfiguration(android.content.res.ResourcesKey arg0, android.content.res.Configuration arg1) {
        return false;
    }
    default void checkAppConfigChanged(android.content.Context arg0, android.content.res.Configuration arg1) {
    }
    default void dumpExtraInfo(android.util.IndentingPrintWriter arg0, java.util.ArrayList arg1, android.util.ArrayMap arg2) {
    }
    default void forceUpdateAppContextResource(android.app.Application arg0, android.content.res.Configuration arg1, android.content.res.CompatibilityInfo arg2) {
    }
    default android.content.res.ResourcesImpl getApplicationContextResImpl() {
        return null;
    }
    default java.lang.Object getCachedSupplier(java.lang.String arg0) {
        return null;
    }
    default android.util.DisplayMetrics hookGetDisplayMetrics(android.util.DisplayMetrics arg0) {
        return null;
    }
    default boolean isPackageInCompatMode() {
        return false;
    }
    default boolean loggingWhenFolding() {
        return false;
    }
    default boolean needUseFixedUIMode() {
        return false;
    }
    default void redirectAllResourcesToNewImplLocked(android.content.res.Resources arg0, android.content.res.ResourcesImpl arg1, boolean arg2) {
    }
    default void redirectResourcesToNewImplLocked(android.content.res.Resources arg0, android.content.res.ResourcesImpl arg1, boolean arg2) {
    }
    default void setCompactWindowDisplayAdjustment(android.content.res.ResourcesImpl arg0, android.content.res.Configuration arg1, android.content.res.Configuration arg2) {
    }
    default void updateAppBoundsForComapctWindowIfNeed(android.content.res.Configuration arg0, android.util.DisplayMetrics arg1, boolean arg2) {
    }
    default void updateCompactWindowConfigToApplicationResourcesImpl(android.content.res.Configuration arg0, android.content.res.ResourcesImpl arg1) {
    }
    default void updateCustomDarkModeForWechat(android.content.res.Configuration arg0, android.content.res.Configuration arg1, android.content.res.ResourcesImpl arg2, java.lang.String arg3) {
    }
    default void updateResourcesForActivity(java.lang.String arg0, android.os.IBinder arg1, android.content.res.Configuration arg2, int arg3) {
    }
}
