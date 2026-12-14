package android.service.wallpaper;

@android.annotation.Hide
public interface IEngineWrapper {
    default android.view.SurfaceControl getBBQSurfaceControl() {
        return null;
    }
    default android.os.Handler getHandler() {
        return null;
    }
    default android.os.IBinder getInputToken() {
        return null;
    }
    default boolean isAlwaysSeqId() {
        return false;
    }
}
