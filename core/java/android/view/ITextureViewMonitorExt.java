package android.view;

@android.annotation.Hide
public interface ITextureViewMonitorExt {
    default void onDetached() {
    }
    default void onDrawRecorded() {
    }
    default void onLifecycleChanged() {
    }
    default void onSurfaceCreated(android.graphics.SurfaceTexture arg0) {
    }
    default void onSurfaceReleased() {
    }
}
