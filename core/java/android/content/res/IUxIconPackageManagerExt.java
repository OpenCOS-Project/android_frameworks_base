package android.content.res;

@android.annotation.Hide
public interface IUxIconPackageManagerExt extends android.common.IOplusCommonFeature {
    android.content.res.IUxIconPackageManagerExt DEFAULT = null;
    default void clearCachedIconForActivity(android.content.ComponentName arg0) {
    }
    default android.graphics.drawable.Drawable getCachedIconForThemeHelper(java.lang.String arg0, int arg1) {
        return null;
    }
    default android.content.res.IResourcesExt getOplusBaseResourcesForThemeHelper(android.content.pm.ApplicationInfo arg0) {
        return null;
    }
    default android.content.pm.PackageManager getPackageManager() {
        return null;
    }
    default java.lang.String getSourcePackageName() {
        return null;
    }
    default android.graphics.drawable.Drawable getUxIconDrawable(android.graphics.drawable.Drawable arg0, boolean arg1) {
        return null;
    }
    default android.graphics.drawable.Drawable getUxIconDrawable(java.lang.String arg0, android.graphics.drawable.Drawable arg1, boolean arg2) {
        return null;
    }
    default android.common.OplusFeatureList.OplusIndex index() {
        return null;
    }
    default android.graphics.drawable.Drawable loadItemIcon(android.content.pm.PackageItemInfo arg0, android.content.pm.ApplicationInfo arg1, boolean arg2) {
        return null;
    }
    default android.graphics.drawable.Drawable loadResolveIcon(android.content.pm.ResolveInfo arg0, android.content.pm.PackageManager arg1, java.lang.String arg2, int arg3, android.content.pm.ApplicationInfo arg4, boolean arg5) {
        return null;
    }
    default void putCachedIconForThemeHelper(java.lang.String arg0, int arg1, android.graphics.drawable.Drawable arg2) {
    }
}
