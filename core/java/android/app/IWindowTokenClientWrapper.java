package android.app;

@android.annotation.Hide
public interface IWindowTokenClientWrapper {
    default boolean isContextWeakRefRelease() {
        return false;
    }
}
