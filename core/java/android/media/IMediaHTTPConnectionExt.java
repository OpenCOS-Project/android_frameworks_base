package android.media;

@android.annotation.Hide
public interface IMediaHTTPConnectionExt {
    int CONNECT_TIMEOUT_MS_OPLUS = 8000;
    int READ_TIMEOUT_MS_OPLUS = 8000;
    default boolean asyncSeekTo(long arg0) {
        return false;
    }
    default boolean isNeedSetTimeout() {
        return false;
    }
    default int readAt(long arg0, byte[] arg1, int arg2) {
        return 0;
    }
}
