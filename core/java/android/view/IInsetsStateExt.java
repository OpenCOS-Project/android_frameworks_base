package android.view;

@android.annotation.Hide
public interface IInsetsStateExt {
    int EXTRA_DISPLAY_CUTOUT_MODE_INVALID = -1;
    default int getExtraDisplayCutoutMode() {
        return 0;
    }
    default android.view.InsetsSource peekDefaultSource(int arg0) {
        return null;
    }
    default android.view.InsetsSource peekNavigationBarSource(int arg0, int arg1) {
        return null;
    }
    default android.view.InsetsSource peekVisibleInsetSource(int arg0) {
        return null;
    }
    default void readFromParcel(android.os.Parcel arg0) {
    }
    default void removeSourceByType(int arg0) {
    }
    default void setExtraDisplayCutoutMode(int arg0) {
    }
    default void setRTWindowInsetHelper(android.view.IRemoteTaskWindowInsetHelperExt arg0) {
    }
    default void updateInsetSource(android.view.InsetsSource arg0, int arg1, android.graphics.Rect arg2) {
    }
    default void writeToParcel(android.os.Parcel arg0) {
    }
}
