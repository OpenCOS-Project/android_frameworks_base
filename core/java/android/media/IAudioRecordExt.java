package android.media;

@android.annotation.Hide
public interface IAudioRecordExt {
    default void checkSignatureAllowCapture(android.content.Context arg0) {
    }
    default boolean permInterceptInStartRecording() {
        return false;
    }
    default boolean permInterceptInStartRecordingWithEvent() {
        return false;
    }
}
