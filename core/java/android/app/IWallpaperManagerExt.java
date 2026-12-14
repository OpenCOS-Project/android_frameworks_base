package android.app;

@android.annotation.Hide
public interface IWallpaperManagerExt {
    float DARK_MODE_WINDOW_ALPHA = 0f;
    int FLAG_FAST_SET = 65536;
    float NORMAL_MODE_WINDOW_ALPHA = 0f;
    default boolean checkCustomizeWallpaperDir() {
        return false;
    }
    default int clearFullWallpaperFlag(int arg0) {
        return 0;
    }
    default android.graphics.Bitmap getBlurWallpaperBitmap(android.content.Context arg0, android.graphics.Bitmap arg1, int arg2) {
        return null;
    }
    default android.graphics.Bitmap getBlurWallpaperBitmap(android.content.Context arg0, android.os.ParcelFileDescriptor arg1, int arg2) {
        return null;
    }
    default android.graphics.Bitmap getCachedBlurWallpaper() {
        return null;
    }
    default android.graphics.Bitmap getCurrentWallpaperForFlipDevice(android.content.Context arg0, int arg1, int arg2, boolean arg3, android.app.WallpaperManager.ColorManagementProxy arg4, android.app.IWallpaperManagerCallback arg5) {
        return null;
    }
    default float getDarkModeWallpaperWindowAlpha(android.content.Context arg0, float arg1, android.service.wallpaper.WallpaperService.Engine arg2, boolean arg3) {
        return 0f;
    }
    default android.content.ComponentName getDefaultWallpaperComponent(android.content.Context arg0) {
        return null;
    }
    default java.lang.String getModuleWallpaperFileName(android.content.Context arg0, int arg1) {
        return null;
    }
    default int getWallpaperType(int arg0) {
        return 0;
    }
    default boolean hasFeatureConnectedDisplay(android.content.Context arg0) {
        return false;
    }
    default void init(android.content.Context arg0, android.app.IWallpaperManager arg1) {
    }
    default boolean isFullWallpaper(int arg0) {
        return false;
    }
    default boolean isNotAvailableWhichWithSinglePhysicalDisplayFlag(int arg0) {
        return false;
    }
    default boolean isSupportWCG2(android.content.Context arg0) {
        return false;
    }
    default java.io.InputStream openDefaultWallpaper(android.content.Context arg0, int arg1) {
        return null;
    }
}
