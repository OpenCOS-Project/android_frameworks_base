package android.view;

@android.annotation.Hide
public interface IWindowLayoutExt {
    default int adjustDisplayCutoutMode(android.view.WindowManager.LayoutParams arg0, android.view.InsetsState arg1) {
        return 0;
    }
    default void adjustDisplayCutoutSafeExceptMaybeBars(android.view.WindowManager.LayoutParams arg0, android.graphics.Rect arg1, android.graphics.Rect arg2) {
    }
    default void adjustWindowFrame(android.view.WindowManager.LayoutParams arg0, android.graphics.Rect arg1, int arg2, android.graphics.Rect arg3, android.graphics.Rect arg4) {
    }
    default boolean ignoreDisplayCutoutEffect(android.view.WindowManager.LayoutParams arg0, int arg1) {
        return false;
    }
    default boolean inZoomWindowMode(int arg0) {
        return false;
    }
    default boolean isCutoutModeShow(int arg0) {
        return false;
    }
    default void setInsetsHeightForCropping(int arg0, int arg1, int arg2, int arg3, int arg4) {
    }
    default void setOtherParametersForCropping(float arg0, float arg1, int arg2, android.graphics.Rect arg3, android.content.Context arg4) {
    }
}
