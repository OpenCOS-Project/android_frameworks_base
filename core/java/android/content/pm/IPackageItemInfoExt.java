package android.content.pm;

@android.annotation.Hide
public interface IPackageItemInfoExt {
    default android.graphics.drawable.Drawable loadIcon(android.content.pm.PackageItemInfo arg0, android.content.pm.PackageManager arg1, android.content.pm.ApplicationInfo arg2) {
        return null;
    }
}
