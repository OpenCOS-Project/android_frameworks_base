package android.view;

@android.annotation.Hide
public interface IRemoteTaskWindowInsetHelperExt {
    default boolean isDisplayChanged() {
        return false;
    }
    default void updateDisplayId(int arg0) {
    }
    default android.view.InsetsSource updateInsetSourceIfNeeded(android.view.InsetsSource arg0, int arg1, android.graphics.Rect arg2) {
        return null;
    }
}
