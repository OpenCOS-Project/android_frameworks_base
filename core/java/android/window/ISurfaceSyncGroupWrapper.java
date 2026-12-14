package android.window;

@android.annotation.Hide
public interface ISurfaceSyncGroupWrapper {
    default android.os.Looper getLooper() {
        return null;
    }
    default void initHandlerThread() {
    }
}
