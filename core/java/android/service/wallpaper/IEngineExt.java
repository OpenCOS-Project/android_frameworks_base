package android.service.wallpaper;

@android.annotation.Hide
public interface IEngineExt {
    java.lang.String DEFAULT_SURFACE_NAME = "Wallpaper BBQ wrapper";
    default java.lang.String getBBQSurfaceControlName() {
        return null;
    }
    default boolean initLayoutForInvalidMaxBounds(android.graphics.Rect arg0, android.view.WindowManager.LayoutParams arg1, android.view.Display arg2, int arg3, int arg4) {
        return false;
    }
    default boolean isNightModeByConfig(android.util.MergedConfiguration arg0) {
        return false;
    }
    default boolean isWallpaperTouchEnable() {
        return false;
    }
    default boolean needReportFinishDrawing(android.os.Bundle arg0, int arg1) {
        return false;
    }
    default void onCommand(java.lang.String arg0, int arg1, int arg2, int arg3, android.os.Bundle arg4, boolean arg5) {
    }
    default boolean removeBbqSurfaceControl(android.os.Handler arg0, boolean arg1) {
        return false;
    }
    default boolean reportEngineShown(android.service.wallpaper.WallpaperService.IWallpaperEngineWrapper arg0, boolean arg1) {
        return false;
    }
    default void reportFinishDrawing() {
    }
    default void sendWallpaperCommandMsg(com.android.internal.os.HandlerCaller arg0, android.os.Message arg1, android.service.wallpaper.WallpaperService.WallpaperCommand arg2) {
    }
    default void setShouldZoomOutWallpaper(boolean arg0) {
    }
    default void setWallpaperService(android.service.wallpaper.WallpaperService arg0) {
    }
    default void setWallpaperThreadUx(boolean arg0, boolean arg1) {
    }
    default boolean shouldWaitForEngineShown() {
        return false;
    }
    default boolean supportLocalDarkMode() {
        return false;
    }
    default boolean supportPageColor() {
        return false;
    }
    default boolean supportThreadUx(boolean arg0, boolean arg1) {
        return false;
    }
    default int wrapConfigInfoIntoFlags(int arg0, int arg1, int arg2) {
        return 0;
    }
}
