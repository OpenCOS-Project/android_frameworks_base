package android.content.pm;

@android.annotation.Hide
public interface ILauncherActivityInfoExt {
    default android.graphics.drawable.Drawable getBadgedIcon(int arg0, android.content.pm.PackageManager arg1, android.os.UserHandle arg2, android.content.pm.ActivityInfo arg3) {
        return null;
    }
    default boolean isOplusIcons() {
        return false;
    }
}
