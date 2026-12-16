package android.view;

@android.annotation.Hide
public interface ISurfaceViewWrapper {
    default android.view.SurfaceControl getBlastSurfaceControl() {
        return null;
    }
    default android.view.ISurfaceViewExt getExtImpl() {
        return Holder.INSTANCE;
    }
    default void onDrawFinished() {
    }
    default void performDrawFinished() {
    }

    final class Holder {
        static final android.view.ISurfaceViewExt INSTANCE =
                new android.view.ISurfaceViewExt() {};
    }
}
