package com.android.internal.app;

@android.annotation.Hide
public interface IResolverHelperExt {
    default android.graphics.drawable.Drawable getAppInfoDrawable(android.content.Context arg0, android.content.Intent arg1, android.content.pm.ResolveInfo arg2, android.content.pm.PackageManager arg3) {
        return null;
    }
    default float getChooserPackageScore(android.content.Context arg0, android.app.usage.UsageStats arg1, android.content.Intent arg2) {
        return 0f;
    }
    default int getChooserPackageScore(android.content.Context arg0, java.lang.String arg1, android.content.Intent arg2) {
        return 0;
    }
    default int getIconScalePx(android.content.Context arg0) {
        return 0;
    }
    default java.lang.String getMultiAppAlias(java.lang.String arg0) {
        return null;
    }
    default boolean hasDevicepolicy(java.lang.String arg0) {
        return false;
    }
    default boolean hasOplusFeature(java.lang.String arg0) {
        return false;
    }
    default void sortResolverInfo(android.content.Context arg0, java.util.List arg1, android.content.Intent arg2, int arg3) {
    }
}
