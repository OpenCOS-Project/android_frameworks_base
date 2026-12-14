package android.content.res;

@android.annotation.Hide
public interface IResourcesExt {
    default android.content.res.Configuration getConfiguration() {
        return null;
    }
    default android.content.res.Resources getResources() {
        return null;
    }
    default android.content.res.Configuration getSystemConfiguration() {
        return null;
    }
    default boolean getThemeChanged() {
        return false;
    }
    default java.lang.CharSequence getThemeCharSequence(int arg0) {
        return null;
    }
    default void init(java.lang.String arg0) {
    }
    default android.graphics.drawable.Drawable loadIcon(int arg0) {
        return null;
    }
    default android.graphics.drawable.Drawable loadIcon(int arg0, java.lang.String arg1) {
        return null;
    }
    default android.graphics.drawable.Drawable loadIcon(int arg0, java.lang.String arg1, boolean arg2) {
        return null;
    }
    default android.graphics.drawable.Drawable loadIcon(int arg0, boolean arg1) {
        return null;
    }
    default void setIsThemeChanged(boolean arg0) {
    }
    default void setResourceImplExt(android.content.res.IResourcesImplExt arg0) {
    }
}
