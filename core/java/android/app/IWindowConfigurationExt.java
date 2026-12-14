package android.app;

@android.annotation.Hide
public interface IWindowConfigurationExt {
    int WINDOWING_MODE_BRACKET = 115;
    int WINDOWING_MODE_COMPACTWINDOW = 120;
    int WINDOWING_MODE_ZOOM = 100;
    default java.lang.String compactWindowingModeToString() {
        return null;
    }
    default int getWindowingComactMode() {
        return 0;
    }
    default boolean isWindowingBracketMode(int arg0) {
        return false;
    }
    default boolean isWindowingComactMode(int arg0) {
        return false;
    }
    default boolean isWindowingZoomMode(int arg0) {
        return false;
    }
}
