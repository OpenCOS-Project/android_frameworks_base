package android.media;

@android.annotation.Hide
public interface IMediaPlayerExt {
    default boolean isInterceptOnCompletion() {
        return false;
    }
}
