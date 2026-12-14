package android.content.res;

@android.annotation.Hide
public interface IResourcesImplExt {
    default void checkUpdate(int arg0, boolean arg1) {
    }
    default void clearCache() {
    }
    default void collectResourcesDumpToBundle(android.os.Bundle arg0) {
    }
    default void dumpIntegers(android.util.IndentingPrintWriter arg0) {
    }
    default int getColorMasterColor(java.lang.String arg0) {
        return 0;
    }
    default android.view.DisplayAdjustments getCompactWindowAdjustments() {
        return null;
    }
    default android.util.DisplayMetrics getCompactWindowMetrics(android.content.res.ResourcesImpl arg0, android.util.DisplayMetrics arg1) {
        return null;
    }
    default android.content.res.Configuration getConfiguration() {
        return null;
    }
    default android.util.DisplayMetrics getDisplayMetrics() {
        return null;
    }
    default void getExValue(int arg0, android.util.TypedValue arg1, boolean arg2) {
    }
    default android.util.SparseArray getLoadArrary() {
        return null;
    }
    default java.lang.String getPackageName() {
        return null;
    }
    default int getResourceIdentifier(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, android.content.res.AssetManager arg3) {
        return 0;
    }
    default android.content.res.ResourcesImpl getResourcesImpl() {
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
    default boolean hasOverThemeResources() {
        return false;
    }
    default android.util.DisplayMetrics hookGetDisplayMetrics(android.util.DisplayMetrics arg0) {
        return null;
    }
    default void init(java.lang.String arg0) {
    }
    default void initThemeResource(java.lang.String arg0) {
    }
    default boolean isHasDrawables() {
        return false;
    }
    default android.graphics.drawable.Drawable loadIcon(android.content.res.Resources arg0, int arg1, java.lang.String arg2, boolean arg3) {
        return null;
    }
    default android.graphics.drawable.Drawable loadOverlayDrawable(android.content.res.Resources arg0, android.util.TypedValue arg1, int arg2) {
        return null;
    }
    default void markOnConfigChange(android.content.res.ResourcesImpl arg0, android.util.DisplayMetrics arg1, android.content.res.Configuration arg2) {
    }
    default java.io.InputStream openThemeRawResource(int arg0, android.util.TypedValue arg1) {
        return null;
    }
    default android.content.res.TypedArray replaceTypedArray(android.content.res.TypedArray arg0) {
        return null;
    }
    default void saveDrawableResId(android.graphics.drawable.Drawable arg0, int arg1) {
    }
    default void setIsAppConfig(boolean arg0) {
    }
    default void setIsThemeChanged(boolean arg0) {
    }
    default void updateCompactWindowAdjustments(android.content.res.Configuration arg0, android.content.res.Configuration arg1) {
    }
    default int updateExConfiguration(android.content.res.ResourcesImpl arg0, android.content.res.Configuration arg1) {
        return 0;
    }
}
