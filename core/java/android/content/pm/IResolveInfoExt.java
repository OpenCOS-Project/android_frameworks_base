package android.content.pm;

@android.annotation.Hide
public interface IResolveInfoExt {
    default android.graphics.drawable.Drawable getDrawableByComponentInfoInLoadIcon(android.content.pm.PackageManager arg0, android.content.pm.ResolveInfo arg1, java.lang.String arg2, int arg3, android.content.pm.ApplicationInfo arg4) {
        return null;
    }
    default android.graphics.drawable.Drawable getDrawableByResolvePackageNameInLoadIcon(android.content.pm.PackageManager arg0, android.content.pm.ResolveInfo arg1, java.lang.String arg2, int arg3) {
        return null;
    }
    default boolean isMultiAppUserId(int arg0) {
        return false;
    }
}
