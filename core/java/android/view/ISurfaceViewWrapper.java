package android.view;

@android.annotation.Hide
public interface ISurfaceViewWrapper {
    default android.view.SurfaceControl getBlastSurfaceControl() {
        return null;
    }
    default android.view.ISurfaceViewExt getExtImpl() {
        return null;
    }
    default void onDrawFinished() {
    }
    default void performDrawFinished() {
    }
}
