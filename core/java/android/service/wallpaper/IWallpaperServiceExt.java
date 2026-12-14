package android.service.wallpaper;

@android.annotation.Hide
public interface IWallpaperServiceExt {
    java.lang.String COMMAND_PHYSICAL_DISPLAY_CHANGE = "switchPhysicalDisplay";
    default void addEngine(android.service.wallpaper.WallpaperService.Engine arg0) {
    }
    default void adjustMessageQueue(android.os.Handler arg0, android.os.Message arg1) {
    }
    default boolean blockReportResizeForWallpaper(android.window.ClientWindowFrames arg0, android.window.ClientWindowFrames arg1, android.util.MergedConfiguration arg2, android.util.MergedConfiguration arg3, int arg4, int arg5, boolean arg6, boolean arg7, android.view.SurfaceControl arg8, int arg9, int arg10) {
        return false;
    }
    default android.os.HandlerThread getWallPaperThread() {
        return null;
    }
    default boolean isFromSwitchingUser() {
        return false;
    }
    default boolean isSecondaryDisplay(android.view.Display arg0) {
        return false;
    }
    default void onBind(android.content.Intent arg0) {
    }
    default void onCreate() {
    }
    default void onDestroy() {
    }
    default void onDispatchAppVisibility(boolean arg0, boolean arg1) {
    }
    default void registerLogSwitchObserver(android.content.Context arg0) {
    }
    default void registerSetingsContentObserver(android.content.Context arg0) {
    }
    default void removeEngine(android.service.wallpaper.WallpaperService.Engine arg0) {
    }
    default void setWallpaperService(android.service.wallpaper.WallpaperService arg0) {
    }
    default void unregisterSettingsContentObserver(android.content.Context arg0) {
    }
}
