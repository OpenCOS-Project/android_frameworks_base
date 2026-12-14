package android.app;

@android.annotation.Hide
public interface IApplicationPackageManagerExt extends android.content.pm.IPackageManagerExt {
    default boolean arePermissionsIndividuallyControlledOverrideTrue() {
        return false;
    }
    default void beforeGetInstalledPackagesOrApplications() {
    }
    default boolean changeUserIdForMultiApp(int arg0, java.lang.String arg1) {
        return false;
    }
    default void checkAndLogMultiApp(boolean arg0, android.content.Context arg1, java.lang.Object arg2, java.lang.String arg3) {
    }
    default void checkEMMApkRuntimePermission(android.content.ComponentName arg0) {
    }
    default android.graphics.drawable.Drawable getActivityIconCache(android.content.ComponentName arg0, android.content.pm.PackageManager arg1) {
        return null;
    }
    default java.util.Map getActivityIconsCache(android.content.pm.IPackageDeleteObserver arg0) {
        return null;
    }
    default android.graphics.Bitmap getAppIconBitmap(java.lang.String arg0) {
        return null;
    }
    default java.util.Map getAppIconsCache(boolean arg0) {
        return null;
    }
    default android.graphics.drawable.Drawable getApplicationIconCache(android.content.pm.ApplicationInfo arg0, android.content.pm.PackageManager arg1) {
        return null;
    }
    default android.graphics.drawable.Drawable getApplicationIconCache(java.lang.String arg0, android.content.pm.PackageManager arg1) {
        return null;
    }
    default android.graphics.drawable.Drawable getApplicationIconCacheAll(android.content.pm.ApplicationInfo arg0, android.content.pm.PackageManager arg1) {
        return null;
    }
    default android.graphics.drawable.Drawable getApplicationIconCacheOrignal(android.content.pm.ApplicationInfo arg0, android.content.pm.PackageManager arg1) {
        return null;
    }
    default android.graphics.drawable.Drawable getApplicationIconCacheOrignal(java.lang.String arg0, android.content.pm.PackageManager arg1) {
        return null;
    }
    default android.graphics.drawable.Drawable getDefaultActivityIcon(android.content.Context arg0) {
        return null;
    }
    default java.util.List getInstalledApplicationsAsUserExt(android.content.pm.PackageManager.ApplicationInfoFlags arg0, int arg1) {
        return null;
    }
    default java.util.List getInstalledPackagesAsUserExt(android.content.pm.PackageManager.PackageInfoFlags arg0, int arg1) {
        return null;
    }
    default int getMultiAppUserBadgeId(android.os.UserHandle arg0, boolean arg1) {
        return 0;
    }
    default android.graphics.drawable.Drawable getMultiAppUserBadgedIcon(android.os.UserHandle arg0) {
        return null;
    }
    default int getOplusFreezePackageState(java.lang.String arg0, int arg1) {
        return 0;
    }
    default java.util.List getOplusFreezedPackageList(int arg0) {
        return null;
    }
    default int getOplusPackageFreezeFlag(java.lang.String arg0, int arg1) {
        return 0;
    }
    default android.content.pm.FeatureInfo[] getOplusSystemAvailableFeatures() {
        return null;
    }
    default boolean inOplusFreezePackageList(java.lang.String arg0, int arg1) {
        return false;
    }
    default void init(android.app.ContextImpl arg0) {
    }
    default android.graphics.drawable.Drawable interceptGetDrawableInLoadUnbadgedItemIcon(android.content.pm.PackageManager arg0, android.content.pm.PackageItemInfo arg1, android.content.pm.ApplicationInfo arg2) {
        return null;
    }
    default boolean isClosedSuperFirewall() {
        return false;
    }
    default boolean isFullFunctionMode() {
        return false;
    }
    default boolean isMultiAppUserId(int arg0) {
        return false;
    }
    default boolean isOplusCacheAvailable() {
        return false;
    }
    default boolean isSecurePayApp(java.lang.String arg0) {
        return false;
    }
    default boolean isSystemDataApp(java.lang.String arg0) {
        return false;
    }
    default java.lang.Boolean maybeHasFeature(java.lang.String arg0, int arg1) {
        return null;
    }
    default void modifyResultInGetResourcesForApplication(android.content.res.Resources arg0, android.content.pm.ApplicationInfo arg1) {
    }
    default int oplusFreezePackage(java.lang.String arg0, int arg1, int arg2, int arg3) {
        return 0;
    }
    default int oplusUnFreezePackage(java.lang.String arg0, int arg1, int arg2, int arg3) {
        return 0;
    }
}
