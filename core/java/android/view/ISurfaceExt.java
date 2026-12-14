package android.view;

@android.annotation.Hide
public interface ISurfaceExt {
    android.view.ISurfaceExt DEFAULT = null;
    default android.view.SurfaceControl getSurfaceControl() {
        return null;
    }
    default android.graphics.Canvas lockHardwareCanvas(android.view.SurfaceControl arg0) {
        return null;
    }
    default int nativeSetMaxDequeuedBufferCount(long arg0, int arg1) {
        return 0;
    }
    default int setMaxDequeuedBufferCount(int arg0) {
        return 0;
    }
    default void setSurfaceControl(android.view.SurfaceControl arg0) {
    }
}
