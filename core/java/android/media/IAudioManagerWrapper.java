package android.media;

@android.annotation.Hide
public interface IAudioManagerWrapper {
    default android.media.IAudioManagerExt getExtImpl() {
        return null;
    }
    default android.os.Looper getHandlerLooper(android.os.Handler arg0) {
        return null;
    }
}
