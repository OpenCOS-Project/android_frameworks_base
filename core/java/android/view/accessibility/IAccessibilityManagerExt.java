package android.view.accessibility;

@android.annotation.Hide
public interface IAccessibilityManagerExt {
    default boolean directEnable(boolean arg0) {
        return false;
    }
    default boolean getDirectEnabledState() {
        return false;
    }
    default void setDirectEnabledState(int arg0) {
    }
}
