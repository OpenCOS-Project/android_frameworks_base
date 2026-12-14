package android.util;

@android.annotation.Hide
public interface IIconDrawableFactoryExt {
    default android.graphics.drawable.Drawable hookGetBadgedIcon(android.graphics.drawable.Drawable arg0, int arg1) {
        return null;
    }
    default boolean isMultiAppUserId(int arg0) {
        return false;
    }
    default boolean isOemIcons() {
        return false;
    }
}
