package android.media;

@android.annotation.Hide
public interface IMediaCodecListExt {
    default boolean isNeedDisableAv1() {
        return false;
    }
    default boolean isNeedDisableVvcHwDecoder() {
        return false;
    }
}
