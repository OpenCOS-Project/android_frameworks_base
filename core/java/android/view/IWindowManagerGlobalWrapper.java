package android.view;

@android.annotation.Hide
public interface IWindowManagerGlobalWrapper {
    default boolean trimMemoryIfAllowed(int arg0) {
        return false;
    }
}
