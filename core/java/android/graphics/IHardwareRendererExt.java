package android.graphics;

@android.annotation.Hide
public interface IHardwareRendererExt {
    default void onSurfaceSet(android.graphics.HardwareRenderer arg0, android.view.Surface arg1, boolean arg2) {
    }
    default void registerOnSurfaceSetCallback(android.graphics.IHardwareRendererExt.OnSurfaceSetCallback arg0) {
    }
    default void unregisterOnSurfaceSetCallback(android.graphics.IHardwareRendererExt.OnSurfaceSetCallback arg0) {
    }
    public interface OnSurfaceSetCallback {
        default void onSurfaceSet(android.view.Surface arg0) {
        }
    }
}
