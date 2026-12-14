package android.media;

@android.annotation.Hide
public interface IMediaHTTPConnectionWrapper {
    default long getCurrentOffset() {
        return 0L;
    }
    default android.media.IMediaHTTPConnectionExt getExtImpl() {
        return null;
    }
    default java.io.InputStream getInputStream() {
        return null;
    }
    default void seekTo(long arg0) {
    }
    default void setCurrentOffset(long arg0) {
    }
}
