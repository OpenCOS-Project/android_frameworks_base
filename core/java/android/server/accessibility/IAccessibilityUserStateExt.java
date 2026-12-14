package android.server.accessibility;

@android.annotation.Hide
public interface IAccessibilityUserStateExt {
    int COLOR_STATE_DIRECT_ENABLED = 128;
    default boolean getAccessibilityUserState(java.util.Set arg0) {
        return false;
    }
}
